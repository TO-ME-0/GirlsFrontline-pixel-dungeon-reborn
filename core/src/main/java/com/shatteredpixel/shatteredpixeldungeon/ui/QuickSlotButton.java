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

package com.shatteredpixel.shatteredpixeldungeon.ui;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.QuickSlot;
import com.shatteredpixel.shatteredpixeldungeon.SPDAction;
import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.LostInventory;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.scenes.PixelScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.CharSprite;
import com.shatteredpixel.shatteredpixeldungeon.utils.BArray;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndBag;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndKeyBindings;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndOptions;
import com.watabou.input.GameAction;
import com.watabou.noosa.Image;
import com.watabou.utils.PathFinder;

import java.util.ArrayList;

public class QuickSlotButton extends Button {
	
	private static QuickSlotButton[] instance = new QuickSlotButton[QuickSlot.SIZE];
	private int slotNum;

	private ItemSlot slot;
	
	private static Image crossB;
	private static Image crossM;
	
	private static boolean targeting = false;
	public static Char lastTarget = null;
	
	public QuickSlotButton( int slotNum ) {
		super();
		this.slotNum = slotNum;
		item( select( slotNum ) );
		
		instance[slotNum] = this;
	}
	
	@Override
	public void destroy() {
		super.destroy();
		
		reset();
	}

	public static void reset() {
		instance = new QuickSlotButton[QuickSlot.SIZE];

		lastTarget = null;
	}
	
	@Override
	protected void createChildren() {
		super.createChildren();
		
		slot = new ItemSlot() {
			@Override
			protected void onClick() {
				if (!Dungeon.hero().isAlive() || !Dungeon.hero().ready){
					return;
				}
				Item clicked = select(slotNum);
				//瞄准态下，只有“当前槽位绑定动作是瞄准动作”才继续自动瞄准
				boolean aim = targeting && clicked != null
						&& clicked.usesTargeting(resolveAction(slotNum, clicked));
				if (aim) {
					int cell = autoAim(lastTarget, clicked);

					if (cell != -1){
						GameScene.handleCell(cell);
					} else {
						//couldn't auto-aim, just target the position and hope for the best.
						GameScene.handleCell( lastTarget.pos );
					}
				} else {
					if (targeting) cancel(); //非瞄准动作：退出旧瞄准态
					Item item = clicked;
					if (item != null && Dungeon.hero().belongings.contains(item) && !GameScene.cancel()) {
						//按槽位绑定的动作执行；未绑定动作时跟随默认动作
						String action = resolveAction(slotNum, item);
						if (!isActionAvailable(item, action)) {
							GLog.w(Messages.get(QuickSlotButton.class, "action_unavailable"));
							return;
						}
						GameScene.centerNextWndOnInvPane();
						item.execute(Dungeon.hero(), action);
						if (item.usesTargeting(action)) {
							useTargeting();
						}
					}
				}
			}

			@Override
			protected void onRightClick() {
				QuickSlotButton.this.onLongClick();
			}

			@Override
			public GameAction keyAction() {
				return QuickSlotButton.this.keyAction();
			}
			@Override
			protected boolean onLongClick() {
				return QuickSlotButton.this.onLongClick();
			}
			@Override
			protected void onPointerDown() {
				sprite.lightness( 0.7f );
				if (customIcon != null) customIcon.lightness( 0.7f );
			}
			@Override
			protected void onPointerUp() {
				sprite.resetColor();
				if (customIcon != null) customIcon.resetColor();
			}

			@Override
			protected String hoverText() {
				if (item == null){
					return Messages.titleCase(Messages.get(WndKeyBindings.class, "quickslot_" + (slotNum+1)));
				}
				String action = Dungeon.quickslot.getAction(slotNum);
				if (action != null) {
					return Messages.titleCase(item.name() + " - " + item.actionName(action, Dungeon.hero()));
				}
				return super.hoverText();
			}
		};
		slot.showExtraInfo( false );
		add( slot );
		
		crossB = Icons.TARGET.get();
		crossB.visible = false;
		add( crossB );
		
		crossM = new Image();
		crossM.copy( crossB );
	}
	
	@Override
	protected void layout() {
		super.layout();
		
		slot.fill( this );
		
		crossB.x = x + (width - crossB.width) / 2;
		crossB.y = y + (height - crossB.height) / 2;
		PixelScene.align(crossB);
	}

	@Override
	public void update() {
		super.update();
		if (targeting && lastTarget != null && lastTarget.sprite != null){
			crossM.point(lastTarget.sprite.center(crossM));
		}
	}

	@Override
	public GameAction keyAction() {
		switch (slotNum){
			case 0:
				return SPDAction.QUICKSLOT_1;
			case 1:
				return SPDAction.QUICKSLOT_2;
			case 2:
				return SPDAction.QUICKSLOT_3;
			case 3:
				return SPDAction.QUICKSLOT_4;
			case 4:
				return SPDAction.QUICKSLOT_5;
			case 5:
				return SPDAction.QUICKSLOT_6;
			default:
				return super.keyAction();
		}
	}

	@Override
	protected String hoverText() {
		if (slot.item == null){
			return Messages.titleCase(Messages.get(WndKeyBindings.class, "quickslot_" + (slotNum+1)));
		}
		//已绑定具体动作时，在名称后附带动作译名（跟随默认动作则不显示）
		String action = Dungeon.quickslot.getAction(slotNum);
		if (action != null) {
			return Messages.titleCase(slot.item.name() + " - " + slot.item.actionName(action, Dungeon.hero()));
		}
		return super.hoverText();
	}
	
	@Override
	protected void onClick() {
		if (Dungeon.hero().ready && !GameScene.cancel()) {
			GameScene.selectItem(itemSelector);
		}
	}
	
	@Override
	protected boolean onLongClick() {
		if (Dungeon.hero().ready && !GameScene.cancel()) {
			GameScene.selectItem(itemSelector);
		}
		return true;
	}

	private WndBag.ItemSelector itemSelector = new WndBag.ItemSelector() {

		@Override
		public String textPrompt() {
			return Messages.get(QuickSlotButton.class, "select_item");
		}

		@Override
		public boolean itemSelectable(Item item) {
			return item.defaultAction != null || item.defaultAction() != null || Dungeon.quickslot.contains(item);
		}

		@Override
		public void onSelect(Item item) {
			if (item != null) {
				if (Dungeon.quickslot.contains(item)) {
					//已入栏：让玩家从可用动作里挑一个绑定到本槽位
					chooseAction(item);
				} else {
					//首次入栏：绑定当时的默认动作
					Dungeon.quickslot.setSlot(slotNum, item, item.defaultAction());
					refresh();
				}
			}
		}
	};

	//已入栏物品再次被选中时，弹出动作选择
	private void chooseAction(final Item item) {
		final Hero hero = Dungeon.hero();
		final ArrayList<String> ids = new ArrayList<>();
		final ArrayList<String> labels = new ArrayList<>();

		String def = item.defaultAction();
		if (def != null) {
			ids.add(def);
			labels.add(item.actionName(def, hero));
		}
		for (String a : item.actions(hero)) {
			if (a == null || ids.contains(a)) continue;
			ids.add(a);
			labels.add(item.actionName(a, hero));
		}

		if (ids.isEmpty()) return;
		if (ids.size() == 1) {
			Dungeon.quickslot.setSlot(slotNum, item, ids.get(0));
			refresh();
			return;
		}

		GameScene.show(new WndOptions(Messages.get(QuickSlotButton.class, "select_action"),
				item.name(), false, labels.toArray(new String[0])) {
			@Override
			protected void onSelect(int index) {
				Dungeon.quickslot.setSlot(slotNum, item, ids.get(index));
				refresh();
			}
		});
	}

	//槽位绑定的动作；未绑定（null）时跟随物品当前默认动作
	private static String resolveAction(int slotNum, Item item) {
		String action = Dungeon.quickslot.getAction(slotNum);
		return action != null ? action : item.defaultAction();
	}

	//绑定的动作当前是否可用
	private static boolean isActionAvailable(Item item, String action) {
		if (action == null) return false;
		if (action.equals(item.defaultAction())) return true;
		return item.actions(Dungeon.hero()).contains(action);
	}

	private static Item select(int slotNum){
		return Dungeon.quickslot.getItem( slotNum );
	}
	
	public void item( Item item ) {
		slot.item( item );
		enableSlot();
	}
	public void enable( boolean value ) {
		active = value;
		if (value) {
			enableSlot();
		} else {
			slot.enable( false );
		}
	}
	
	private void enableSlot() {
		//TODO check if item persists!
		slot.enable(Dungeon.quickslot.isNonePlaceholder( slotNum )
				&& (Dungeon.hero().buff(LostInventory.class) == null || Dungeon.quickslot.getItem(slotNum).keptThoughLostInvent));
	}

	public void slotMargins( int left, int top, int right, int bottom){
		slot.setMargins(left, top, right, bottom);
	}

	public static void useTargeting(int idx){
		instance[idx].useTargeting();
	}

	private void useTargeting() {

		if (lastTarget != null &&
				Actor.chars().contains( lastTarget ) &&
				lastTarget.isAlive() &&
				lastTarget.alignment != Char.Alignment.ALLY &&
				Dungeon.level.heroFOV[lastTarget.pos]) {

			targeting = true;
			CharSprite sprite = lastTarget.sprite;

			if (sprite.parent != null) {
				sprite.parent.addToFront(crossM);
				crossM.point(sprite.center(crossM));
			}

			crossB.point(slot.sprite.center(crossB));
			crossB.visible = true;

		} else {

			lastTarget = null;
			targeting = false;

		}

	}

	public static int autoAim(Char target){
		//will use generic projectile logic if no item is specified
		return autoAim(target, new Item());
	}

	//FIXME: this is currently very expensive, should either optimize ballistica or this, or both
	public static int autoAim(Char target, Item item){

		//first try to directly target
		if (item.targetingPos(Dungeon.hero(), target.pos) == target.pos) {
			return target.pos;
		}

		//Otherwise pick nearby tiles to try and 'angle' the shot, auto-aim basically.
		PathFinder.buildDistanceMap( target.pos, BArray.not( new boolean[Dungeon.level.length()], null ), 2 );
		for (int i = 0; i < PathFinder.distance().length; i++) {
			if (PathFinder.distance()[i] < Integer.MAX_VALUE
					&& item.targetingPos(Dungeon.hero(), i) == target.pos)
				return i;
		}

		//couldn't find a cell, give up.
		return -1;
	}
	public static void refresh() {
		for (int i = 0; i < instance.length; i++) {
			if (instance[i] != null) {
				instance[i].item(select(i));
				instance[i].enable(instance[i].active);
			}
		}
        if (Toolbar.SWAP_INSTANCE != null){
            Toolbar.SWAP_INSTANCE.updateVisuals();
        }
	}
	
	public static void target( Char target ) {
		if (target != null && target.alignment != Char.Alignment.ALLY) {
			lastTarget = target;
			
			TargetHealthIndicator.instance.target( target );
			InventoryPane.lastTarget = target;
		}
	}
	
	public static void cancel() {
		if (targeting) {
			crossB.visible = false;
			crossM.remove();
			targeting = false;
		}
	}
}
