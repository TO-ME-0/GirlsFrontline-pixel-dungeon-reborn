/*
 * Pixel Dungeon
 * Copyright (C) 2012-2015 Oleg Dolya
 *
 * Shattered Pixel Dungeon
 * Copyright (C) 2014-2022 Evan Debenham
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>
 */

package com.shatteredpixel.shatteredpixeldungeon.items.scrolls.exotic;


import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.HeroClass;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Talent;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.herotalent.HK416Talent;
import com.shatteredpixel.shatteredpixeldungeon.effects.Speck;
import com.shatteredpixel.shatteredpixeldungeon.effects.Transmuting;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.InventoryScroll;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.scenes.PixelScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.shatteredpixel.shatteredpixeldungeon.ui.RenderedTextBlock;
import com.shatteredpixel.shatteredpixeldungeon.ui.TalentButton;
import com.shatteredpixel.shatteredpixeldungeon.ui.TalentsPane;
import com.shatteredpixel.shatteredpixeldungeon.ui.Window;
import com.shatteredpixel.shatteredpixeldungeon.windows.IconTitle;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndOptions;
import com.watabou.noosa.audio.Sample;
import com.watabou.utils.Random;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Set;

public class ScrollOfMetamorphosis extends ExoticScroll {
	
	{
		icon = ItemSpriteSheet.Icons.SCROLL_METAMORPH;
	}
    @Override
    public boolean isCost(){
        return true;
    }

	protected static boolean identifiedByUse = false;
	
	@Override
	public void doRead() {
		if (!isKnown()) {
			identify();
            curItem = detach( Dungeon.hero().belongings.backpack );
			identifiedByUse = true;
		} else {
			identifiedByUse = false;
		}
		GameScene.show(new WndMetamorphChoose());
	}

	public static void onMetamorph( Talent oldTalent, Talent newTalent ){
		((ScrollOfMetamorphosis) curItem).readAnimation();
		Sample.INSTANCE.play( Assets.Sounds.READ );
		curUser.sprite.emitter().start(Speck.factory(Speck.CHANGE), 0.2f, 10);
		Transmuting.show(curUser, oldTalent, newTalent);
	}

	private void confirmCancelation( Window chooseWindow ) {
		GameScene.show( new WndOptions(new ItemSprite(this),
				Messages.titleCase(name()),
				Messages.get(InventoryScroll.class, "warning"),
				Messages.get(InventoryScroll.class, "yes"),
				Messages.get(InventoryScroll.class, "no") ) {
			@Override
			protected void onSelect( int index ) {
				switch (index) {
					case 0:
						curUser.spendAndNext( TIME_TO_READ );
						identifiedByUse = false;
						chooseWindow.hide();
						break;
					case 1:
						//do nothing
						break;
				}
			}
			public void onBackPressed() {}
		} );
	}

	public static class WndMetamorphChoose extends Window {

		public static WndMetamorphChoose INSTANCE;

		TalentsPane pane;

		public WndMetamorphChoose(){
			super();

			INSTANCE = this;

			float top = 0;

			IconTitle title = new IconTitle( curItem );
			title.color( TITLE_COLOR );
			title.setRect(0, 0, 120, 0);
			add(title);

			top = title.bottom() + 2;

			RenderedTextBlock text = PixelScene.renderTextBlock(Messages.get(ScrollOfMetamorphosis.class, "choose_desc"), 6);
			text.maxWidth(120);
			text.setPos(0, top);
			add(text);

			top = text.bottom() + 2;

			ArrayList<LinkedHashMap<Talent, Integer>> talents = new ArrayList<>();
			Talent.initClassTalents(Dungeon.hero().heroClass, talents, Dungeon.hero().metamorphedTalents, Dungeon.hero().addTalents);

			for (LinkedHashMap<Talent, Integer> tier : talents){
				for (Talent talent : tier.keySet()){
					tier.put(talent, Dungeon.hero().pointsInTalent(talent));
				}
			}

			pane = new TalentsPane(TalentButton.Mode.METAMORPH_CHOOSE, talents);
			add(pane);
			pane.setRect(0, top, 120, pane.content().height());
			resize((int)pane.width(), (int)Math.min(144, top + pane.content().height()));
			pane.setRect(0, top, 120, this.height - top);
			pane.scrollTo(0, pane.content().height() - pane.height());
		}

		@Override
		public void hide() {
			super.hide();
			INSTANCE = null;
		}

		@Override
		public void onBackPressed() {

			if (identifiedByUse){
				((ScrollOfMetamorphosis)curItem).confirmCancelation(this);
			} else {
				super.onBackPressed();
			}
		}

		@Override
		public void offset(int xOffset, int yOffset) {
			super.offset(xOffset, yOffset);
			pane.setPos(pane.left(), pane.top()); //triggers layout
		}
	}

	public static class WndMetamorphReplace extends Window {

		//talents that can only be used by one hero class
		//TODO could some of these be made more generic?
		public static final HashMap<Talent, HeroClass> restrictedTalents = new HashMap<>();
		static {
            // 从蜕变池子移除以下天赋
			restrictedTalents.put(Talent.Type56_14, HeroClass.TYPE561);
		}

        public static final ArrayList<ArrayList<Talent>> against = new ArrayList<>();
        static {
            //旧回流、新回流、绝境迫能
            against.add(new ArrayList<>(Arrays.asList(Talent.EMPOWERING_SCROLLS, Talent.EMPOWERING_SCROLLS_V2, Talent.DESPERATE_POWER)));
            //旧戒指强化、新戒指强化
            against.add(new ArrayList<>(Arrays.asList(Talent.ENHANCED_RINGS, Talent.ENHANCED_RINGS_V2)));
			//56-1的一层榴弹减cd与三层榴弹减cd
            against.add(new ArrayList<>(Arrays.asList(Talent.FAST_RELOAD, Talent.Type56Three_Bomb)));
			//行窃预知及其变种
			against.add(new ArrayList<>(Arrays.asList(Talent.ROGUES_FORESIGHT, Talent.ROGUES_FORESIGHT_V2, Talent.ROGUES_FORESIGHT_V3)));
			against.add(new ArrayList<>(Arrays.asList(Talent.Type56Two_Damage, Talent.SEARCH_ARMY)));
        }
		public static WndMetamorphReplace INSTANCE;

		public Talent replacing;
		public int tier;
		LinkedHashMap<Talent, Integer> replaceOptions;
		private TalentsPane list;

		//for window restoring
		public WndMetamorphReplace(){
			super();

			if (INSTANCE != null){
				replacing = INSTANCE.replacing;
				tier = INSTANCE.tier;
				replaceOptions = INSTANCE.replaceOptions;
				INSTANCE = this;
				setup(replacing, tier, replaceOptions);
			} else {
				hide();
			}
		}

		public WndMetamorphReplace(Talent replacing, int tier){
			super();

            if (!ScrollOfMetamorphosis.identifiedByUse && ScrollOfMetamorphosis.curItem instanceof ScrollOfMetamorphosis) {
                ScrollOfMetamorphosis.curItem.detach(ScrollOfMetamorphosis.curUser.belongings.backpack);
            }

            ScrollOfMetamorphosis.identifiedByUse = false;

			INSTANCE = this;

			this.replacing = replacing;
			this.tier = tier;

			LinkedHashMap<Talent, Integer> options = new LinkedHashMap<>();

			Talent newTalent;
            for (HeroClass cls : HeroClass.values())
				if ((newTalent = newTalent(cls, replacing, tier, options.keySet())) != null)
					options.put(newTalent, Dungeon.hero().pointsInTalent(replacing));

			replaceOptions = options;
			setup(replacing, tier, options);
		}
		public static boolean hasAgainstTalent( Hero hero, Talent talent ){
			for (ArrayList<Talent> array : against)
				//新蜕变的天赋属于互斥天赋
				if (array.contains(talent)) {
					//查找玩家身上可能存在的与新天赋互斥的天赋
					Talent againstOne = null;
					for (Talent t : array) {
						if (hero.hasTalentB(t)) {
							againstOne = t;
							break;
						}
					}
					//新天赋与旧天赋组存在互斥关系对
					if (againstOne != null && againstOne != talent)
						return true;
				}
			return false;
		}
		public static boolean isIgnoreTalent( HeroClass cls, Talent talent ){
			return restrictedTalents.containsKey(talent) && restrictedTalents.get(talent) != cls;
		}
		private Talent newTalent(HeroClass cls, Talent replacing, int tier, Set<Talent> options){
			ArrayList<LinkedHashMap<Talent, Integer>> clsTalents = new ArrayList<>();
			while (cls == HeroClass.NONE)
				cls = Random.element(HeroClass.values());
			Talent.initClassTalents(cls, clsTalents);
			Set<Talent> clsTalentsAtTier = clsTalents.get(tier - 1).keySet();
			for (Talent talent : clsTalentsAtTier.toArray(new Talent[0])) {
				//在池子中移除准备蜕变的天赋，以免污染池子降低概率
				//在池子中移除已有的天赋，以免出现重复天赋
				if (talent == replacing || Dungeon.hero().hasTalentB(talent))
					clsTalentsAtTier.remove(talent);
				else {
					//移除无法使用且未做蜕变适应的天赋
					if (isIgnoreTalent(cls, talent))
						clsTalentsAtTier.remove(talent);

					//丹德莱临时隔离：不抽取HK416天赋（开关见 HK416Talent）
					if (HK416Talent.isTemporarilyExcludedFromDandelion(Dungeon.hero().heroClass, talent))
						clsTalentsAtTier.remove(talent);

					//移除互斥天赋
					if (hasAgainstTalent(curUser, talent))
						clsTalentsAtTier.remove(talent);

					//移除已经随机出来的天赋
					for (Talent t : options)
						clsTalentsAtTier.remove(t);
				}
			}

			if (clsTalentsAtTier.isEmpty())
				return null;
			else
				return Random.element(clsTalentsAtTier);
		}
		private void setup(Talent replacing, int tier, LinkedHashMap<Talent, Integer> replaceOptions){
			if (replaceOptions.isEmpty()){
				hide();
				if (ScrollOfMetamorphosis.curItem instanceof ScrollOfMetamorphosis)
					if (!curItem.collect())
						Dungeon.level.drop(curItem, Dungeon.hero().pos);
				return;
			}

			float top = 0;

			IconTitle title = new IconTitle( curItem );
			title.color( TITLE_COLOR );
			title.setRect(0, 0, 120, 0);
			add(title);

			top = title.bottom() + 2;

			RenderedTextBlock text = PixelScene.renderTextBlock(Messages.get(ScrollOfMetamorphosis.class, "replace_desc"), 6);
			text.maxWidth(120);
			text.setPos(0, top);
			add(text);

			top = text.bottom() + 2;

			list = new TalentsPane(replaceOptions, tier, TalentButton.Mode.METAMORPH_REPLACE, true);
			add(list);
			list.setRect(0, top, 120, list.content().height());
			resize(120, (int)Math.min(144, top + list.content().height()));
			list.setRect(0, top, 120, this.height - top);
			list.scrollTo(0, 0);
		}

		@Override
		public void offset(int xOffset, int yOffset) {
			super.offset(xOffset, yOffset);
			if (list != null) {
				list.setPos(list.left(), list.top()); //triggers layout, refresh content camera
			}
		}

		@Override
		public void hide() {
			super.hide();
			if (INSTANCE == this) {
				INSTANCE = null;
			}
		}

		@Override
		public void onBackPressed() {
			((ScrollOfMetamorphosis)curItem).confirmCancelation(this);
		}
	}
}
