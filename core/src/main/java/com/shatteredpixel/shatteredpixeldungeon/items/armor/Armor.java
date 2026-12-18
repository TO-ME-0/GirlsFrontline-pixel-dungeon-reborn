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

package com.shatteredpixel.shatteredpixeldungeon.items.armor;


import com.shatteredpixel.shatteredpixeldungeon.Badges;
import com.shatteredpixel.shatteredpixeldungeon.Challenges;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.EquipmentBuff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.LockedFloor;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.MagicImmune;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Momentum;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Talent;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.herotalent.GSH18Talent;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.herotalent.WarriorTalent;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.herotalent.Type561Talent;
import com.shatteredpixel.shatteredpixeldungeon.effects.Speck;
import com.shatteredpixel.shatteredpixeldungeon.items.BrokenSeal;
import com.shatteredpixel.shatteredpixeldungeon.items.EquipableItem;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.ParchmentScrap;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.ShardOfOblivion;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.curses.AntiEntropy;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.curses.Bulk;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.curses.Corrosion;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.curses.Displacement;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.curses.Metabolism;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.curses.Multiplicity;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.curses.Overgrowth;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.curses.Stench;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.glyphs.Affection;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.glyphs.AntiMagic;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.glyphs.Brimstone;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.glyphs.Camouflage;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.glyphs.Entanglement;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.glyphs.Flow;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.glyphs.Obfuscation;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.glyphs.Potential;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.glyphs.Repulsion;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.glyphs.Stone;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.glyphs.Swiftness;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.glyphs.Thorns;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.glyphs.Viscosity;
import com.shatteredpixel.shatteredpixeldungeon.items.bags.Bag;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfKing;
import com.shatteredpixel.shatteredpixeldungeon.journal.Catalog;
import com.shatteredpixel.shatteredpixeldungeon.levels.Terrain;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.HeroSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndBag;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndStartGame;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndUseItem;
import com.watabou.noosa.particles.Emitter;
import com.watabou.utils.Bundlable;
import com.watabou.utils.Bundle;
import com.watabou.utils.PathFinder;
import com.shatteredpixel.shatteredpixeldungeon.utils.Rng;
import com.watabou.utils.Random;
import com.watabou.utils.Reflection;

import java.util.ArrayList;
import java.util.Arrays;

public class Armor extends EquipableItem {

	//用于计算护甲对飘字图标的闪避贡献
	public static boolean testingNoArmDefSkill = false;

	protected static final String AC_DETACH       = "DETACH";
	protected static final String AC_INSIDE       = "INSIDE";
	protected static final String AC_VIEW_INSIDE  = "VIEW_INSIDE";
	
	public enum Augment {
		EVASION (2 , -1),
		DEFENSE (-2, 1),
		NONE	(0   ,  0);
		
		private final int evasionFactor;
		private final int defenceFactor;
		
		Augment(int eva, int df){
			evasionFactor = eva;
			defenceFactor = df;
		}
		
		public int evasionFactor(int level){
			return (2 + level) * evasionFactor;
		}
		
		public int defenseFactor(int level){
			return (2 + level) * defenceFactor;
		}
	}
	
	public Augment augment = Augment.NONE;
	
	public Glyph glyph;
	//铭文硬化：铁匠硬化服务，升级时按 +6 起的概率仅失去硬化而保留铭文（照搬 3.3.8）
	public boolean glyphHardened = false;
	public boolean curseInfusionBonus = false;
	public boolean masteryPotionBonus = false;
	
	protected BrokenSeal seal;
	public Armor outside = null;
	public Armor inside = null;
	public int tier;
    public boolean UpdatedTierToLevel = false;
    public float broken;
    public int duration;
	private static final int USES_TO_ID = 10;
	private float usesLeftToID = USES_TO_ID;
	private float availableUsesToID = USES_TO_ID/2f;
	
	public Armor( int tier ) {
		this.tier = tier;
	}
	public Armor() {
		this.tier = 0;
	}

    public Item clone(Item item){
        Armor armor = (Armor) item;
        broken = armor.broken;
        duration = armor.duration;
        super.clone(armor);
        inscribe(armor.glyph);
        augment = armor.augment;
        masteryPotionBonus = armor.masteryPotionBonus;
        curseInfusionBonus = armor.curseInfusionBonus;
        glyphHardened = armor.glyphHardened;
        return this;
    }

    public void bindInside( Armor insideArmor ){
        //与已合并的一致，则不做改变
        if (inside == insideArmor)
            return;
        //旧外骨骼无法取下（如被诅咒）时终止本次复合，新外骨骼退回背包
        if (inside != null){
			if (!inside.doUnequip(Dungeon.hero(), true)) {
				if (insideArmor != null)
					if (!insideArmor.collect(Dungeon.hero().belongings.backpack))
						Dungeon.level.drop(insideArmor, Dungeon.hero().pos);
				return;
			}
        }
        if (insideArmor == null)
            return;
        inside = insideArmor;
        insideArmor.outside = this;
        //复合上去的外骨骼带诅咒而基底无诅咒时，诅咒转移到基底（红底转移）
        if (insideArmor.cursed && !this.cursed){
            this.cursed = true;
            insideArmor.cursed = false;
            GLog.n( Messages.get(Armor.class, "cursed_moving") );
            //诅咒破坏基底的正面附魔
            if (hasGoodGlyph()) {
                glyph = null;
                GLog.n( Messages.get(Armor.class, "broken") );
            }
        }
        if (Dungeon.hero() != null && Dungeon.hero().belongings.armor() == this)
            insideArmor.activate(Dungeon.hero());
    }

    @Override
    public void update(){
        super.update();
        if (Dungeon.isGameMode(WndStartGame.GameMode.IDENTIFY)){
            if (!UpdatedTierToLevel){
                boolean hasGlyph = glyph != null;
                boolean curse = cursed;
                UpdatedTierToLevel = true;
                int workingTier = tier - 1;
                if (workingTier > 0) {
                    upgrade(hasGlyph);
                    workingTier--;
                }
                while (workingTier > 0){
                    if (workingTier >= Random.Int(3)+1 )
                        upgrade(hasGlyph);
                    workingTier -= 3;
                }
                cursed = curse;
            }
            tier = 10;
            while (STRReq() > Dungeon.hero().STR())
                tier--;
        }
    }
	private static final String USES_LEFT_TO_ID = "uses_left_to_id";
	private static final String AVAILABLE_USES  = "available_uses";
	private static final String GLYPH			= "glyph";
	private static final String GLYPH_HARDENED	= "glyph_hardened";
	private static final String CURSE_INFUSION_BONUS = "curse_infusion_bonus";
	private static final String MASTERY_POTION_BONUS = "mastery_potion_bonus";
	private static final String SEAL            = "seal";
	private static final String AUGMENT			= "augment";
    private static final String BROKEN          = "broken";
    private static final String DURATION        = "duration";
    private static final String TierThisRun		= "TierThisRun";
    private static final String FirstUpdateTier	= "FirstUpdateTier";
    private static final String INSIDE_ARMOR     = "inside_armor";

	@Override
	public void storeInBundle( Bundle bundle ) {
		super.storeInBundle( bundle );
		bundle.put( USES_LEFT_TO_ID, usesLeftToID );
		bundle.put( AVAILABLE_USES, availableUsesToID );
		bundle.put( GLYPH, glyph );
		bundle.put( GLYPH_HARDENED, glyphHardened );
		bundle.put( CURSE_INFUSION_BONUS, curseInfusionBonus );
		bundle.put( MASTERY_POTION_BONUS, masteryPotionBonus );
		bundle.put( SEAL, seal);
		bundle.put( AUGMENT, augment);
        bundle.put( BROKEN, broken);
        bundle.put( DURATION, duration);
        bundle.put( FirstUpdateTier, UpdatedTierToLevel);
        bundle.put( TierThisRun, tier);
        if (inside != null)
            bundle.put( INSIDE_ARMOR, inside );
	}

	@Override
	public void restoreFromBundle( Bundle bundle ) {
		super.restoreFromBundle(bundle);
		usesLeftToID = bundle.getInt( USES_LEFT_TO_ID );
		availableUsesToID = bundle.getInt( AVAILABLE_USES );
		inscribe((Glyph) bundle.get(GLYPH));
		glyphHardened = bundle.getBoolean(GLYPH_HARDENED);
		curseInfusionBonus = bundle.getBoolean( CURSE_INFUSION_BONUS );
		masteryPotionBonus = bundle.getBoolean( MASTERY_POTION_BONUS );
		seal = (BrokenSeal)bundle.get(SEAL);
		
		augment = bundle.getEnum(AUGMENT, Augment.class);
        broken = bundle.getFloat(BROKEN);
        duration = bundle.getInt(DURATION);
        UpdatedTierToLevel = bundle.getBoolean( FirstUpdateTier );
        if (bundle.contains( TierThisRun ))
            tier = bundle.getInt( TierThisRun );
        if (bundle.contains( INSIDE_ARMOR )){
            Armor insideArmor = (Armor) bundle.get( INSIDE_ARMOR );
            bindInside(insideArmor);
        }
	}

	@Override
	public void reset() {
		super.reset();
		usesLeftToID = USES_TO_ID;
		availableUsesToID = USES_TO_ID/2f;
		//armor can be kept in bones between runs, the seal cannot.
		seal = null;
        outside = null;
        inside = null;
	}

	//迁移 3.3.8：鉴定进度已达标（可在遗忘碎片下令被动鉴定就绪）
	public void setIDReady(){
		usesLeftToID = -1;
	}

	public boolean readyToIdentify(){
		return !isIdentified() && usesLeftToID <= 0;
	}

	@Override
	public void resetBone() {
		//reset() above nulls inside, so capture the nested armor first and
		//normalize it too, then re-link without bindInside's gameplay side effects
		Armor nested = inside;
		super.resetBone();
		if (nested != null) {
			nested.resetBone();
			inside = nested;
			nested.outside = this;
		}
	}

	@Override
	public ArrayList<String> actions(Hero hero) {
		ArrayList<String> actions = super.actions(hero);
		if (seal != null) actions.add(AC_DETACH);
		if (outside == null) {
			if (!cursed && cursedKnown && hero.hasTalent(Talent.HOLD_FAST))
				actions.add(AC_INSIDE);
		}
		else {
			actions.remove(AC_EQUIP);
			if (!actions.contains(AC_UNEQUIP))
				actions.add(AC_UNEQUIP);
			if (!outside.unEquipable(hero)) {
				actions.remove(AC_DROP);
				actions.remove(AC_UNEQUIP);
				actions.remove(AC_THROW);
			}
		}
		if (inside != null) actions.add(AC_VIEW_INSIDE);
		return actions;
	}

    @Override
    public boolean collect(Bag container) {
        if(super.collect(container)){
            if (Dungeon.hero() != null && Dungeon.hero().isAlive() && isIdentified() && glyph != null)
                Catalog.setSeen(glyph.getClass());
            return true;
        } else
            return false;
    }
    @Override
    public Item identify(boolean byHero) {
        if (glyph != null && byHero && Dungeon.hero() != null && Dungeon.hero().isAlive()){
            Catalog.setSeen(glyph.getClass());
        }
        return super.identify(byHero);
    }
	@Override
	public void execute(Hero hero, String action) {

		super.execute(hero, action);

		if (action.equals(AC_DETACH) && seal != null){
			BrokenSeal.WarriorShield sealBuff = hero.buff(BrokenSeal.WarriorShield.class);
			if (sealBuff != null) sealBuff.setArmor(null);

			BrokenSeal detaching = seal;
			seal = null;

			if (detaching.level() > 0){
				degrade();
			}
			if (detaching.getGlyph() != null){
				boolean glyphCommonOrUncommon = Arrays.asList(Glyph.common).contains(detaching.getGlyph().getClass())
						|| Arrays.asList(Glyph.uncommon).contains(detaching.getGlyph().getClass());
				// 战士（UMP45）符文转移：刻印是否随列痕保留（实现见 WarriorTalent）
				if (WarriorTalent.sealKeepsGlyphOnDetach(hero, glyphCommonOrUncommon)){
					inscribe(null);
				} else {
					//没有天赋时直接令袖章刻印清除
					detaching.setGlyph(null);
				}
			}
			GLog.i( Messages.get(Armor.class, "detach_seal") );
			hero.sprite.operate(hero.pos);
			if (!detaching.collect()){
				Dungeon.level.drop(detaching, hero.pos);
			}
		}
		else if (action.equals(AC_INSIDE)) {
			//复合外骨骼：选择一件阶数低于当前护甲的外骨骼复合到自身内部
			GameScene.selectItem(new WndBag.ItemSelector() {
				@Override
				public String textPrompt() {
					return Messages.get(Armor.class, "inside_prompt");
				}
				@Override
				public boolean itemSelectable(Item item) {
					if (!(item instanceof Armor))
						return false;
					Armor a = (Armor) item;
					if (a.tier() >= tier())
						return false;
					if (a.inside != null)
						return false;
					if (!a.cursedKnown)
						return false;
					return !a.isEquipped(hero) || a.unEquipable(hero);
				}
				@Override
				public void onSelect(Item item) {
					if (item instanceof Armor) {
						Armor a = (Armor) item;
						if (item.isEquipped(hero))
							a.doUnequip(hero, false);
						else
							a.detachAll(hero.belongings.backpack);
						bindInside(a);
					}
				}
			});
		}
		else if (action.equals(AC_VIEW_INSIDE))
			//查看已复合的外骨骼
			GameScene.show(new WndUseItem(null, inside));
	}
	@Override
	public boolean canUse( Hero hero ) {
		return super.canUse(hero) || outside != null;
	}

    protected mixArmor mixArmorTracker;
    @Override
    public void Tracker(Char owner){
        super.Tracker(owner);
        if (owner instanceof Hero){
            Hero hero = (Hero) owner;
            singleTracker(hero);
        }
        if (inside != null)
            inside.Tracker(owner);
    }
    private void singleTracker(Char owner){
        if (mixArmorTracker == null) {
            mixArmorTracker = new mixArmor();
            mixArmorTracker.attachTo(owner);
        }
    }
    @Override
    public void stopTrack(){
        super.stopTrack();
        if (mixArmorTracker != null) {
            mixArmorTracker.detach();
        }
        if (inside != null)
            inside.stopTrack();
    }
	@Override
	public boolean doPickUp( Hero hero, int pos ) {
		if (super.doPickUp(hero, pos)) {
			if (!hero.hasTalent(Talent.HOLD_FAST)) {
				if (inside != null) {
					Dungeon.level.drop(inside, pos);
					inside.outside = null;
					inside = null;
				}
			}
			return true;
		}
		return false;
	}
	@Override
	public boolean doEquip( Hero hero ) {
        Tracker(hero);
		detach( hero.belongings.backpack );

		if (hero.belongings.armor == null || hero.belongings.armor.doUnequip( hero, true, false )) {

			hero.belongings.armor = this;
			if (!hero.hasTalent(Talent.HOLD_FAST))
				if (inside != null) {
					inside.outside = null;
					inside.collect();
					inside = null;
				}

			cursedKnown = true;
			if (cursed) {
				equipCursed( hero );
				GLog.n( Messages.get(Armor.class, "equip_cursed") );
			}

			((HeroSprite)hero.sprite).updateArmor();
			activate( hero );

			Talent.onItemEquipped( hero, this );
			hero.spendAndNext( time2equip() );

			return true;

		} else {

			collect( hero.belongings.backpack );
			return false;

		}
	}

    public int tier() {
        return 1;
    }

    @Override
    public boolean unEquipable(Hero hero){
        // 医生直觉 +1级允许取下被诅咒的防具（实现见 GSH18Talent）
        return (outside == null || outside.unEquipable(hero)) && super.unEquipable(hero) || GSH18Talent.canUnequipArmor(hero);
    }
	@Override
	public void activate(Char ch) {
		if (seal != null) {
            Buff.affect(ch, BrokenSeal.WarriorShield.class).setArmor(this);
        }
		if (inside != null)
			inside.activate(ch);
        Tracker(ch);
	}

	public void affixSeal(BrokenSeal seal){
		this.seal = seal;
		if (seal.level() > 0){
			//doesn't trigger upgrading logic such as affecting curses/glyphs
			int newLevel = trueLevel()+1;
			level(newLevel);
			Badges.validateItemLevelAquired(this);
		}
		if (seal.getGlyph() != null){
			inscribe(seal.getGlyph());
		}
		if (isEquipped(Dungeon.hero())){
			Buff.affect(Dungeon.hero(), BrokenSeal.WarriorShield.class).setArmor(this);
		}
	}

	public BrokenSeal checkSeal(){
		return seal;
	}

	//拆卸印章但不返还印章物品：金库任务中带出的护甲与镜子绑定，印章自动消失（EscapeCrystal 调用）
	//刻印处理与手动拆卸一致：有符文转移天赋时刻印回到印章（护甲失去），否则护甲保留刻印、印章清空
	public BrokenSeal detachSeal(){
		if (seal == null) return null;

		Hero hero = Dungeon.hero();
		if (hero != null && isEquipped(hero)) {
			BrokenSeal.WarriorShield sealBuff = hero.buff(BrokenSeal.WarriorShield.class);
			if (sealBuff != null) sealBuff.setArmor(null);
		}

		BrokenSeal detaching = seal;
		seal = null;

		if (detaching.level() > 0){
			degrade();
		}
		if (detaching.getGlyph() != null){
			boolean glyphCommonOrUncommon = Arrays.asList(Glyph.common).contains(detaching.getGlyph().getClass())
					|| Arrays.asList(Glyph.uncommon).contains(detaching.getGlyph().getClass());
			if (hero != null && WarriorTalent.sealKeepsGlyphOnDetach(hero, glyphCommonOrUncommon)){
				inscribe(null);
			} else {
				detaching.setGlyph(null);
			}
		}
		return detaching;
	}

	@Override
	public boolean doUnequip( Hero hero, boolean collect, boolean single ) {
		if (outside != null) {
			if (outside.unEquipable(hero)) {
				outside.inside = null;
				outside = null;
				if (!doPickUp(hero))
					Dungeon.level.drop(this, hero.pos);

				BrokenSeal.WarriorShield sealBuff = hero.buff(BrokenSeal.WarriorShield.class);
				if (sealBuff != null && sealBuff.armor == this)
					sealBuff.setArmor( null );
				return true;
			}
		}
		else if (super.doUnequip( hero, collect, single )) {

			//仅当卸下的是穿着中的基底护甲时才清空装备位（复合外骨骼的取下由 bindInside 处理）
			if (hero.belongings.armor == this) {
				hero.belongings.armor = null;
				((HeroSprite)hero.sprite).updateArmor();
			}
			BrokenSeal.WarriorShield sealBuff = hero.buff(BrokenSeal.WarriorShield.class);
			if (sealBuff != null && sealBuff.armor == this) {
				sealBuff.setArmor( null );
			}

			return true;

		}
			return false;
	}
	
	@Override
	public boolean isEquipped( Hero hero ) {
		return hero.belongings.armor() == this || outside != null && outside.inside == this && outside.isEquipped(hero)
                || ownerBuff instanceof EquipmentBuff && ownerBuff.target == hero;
	}

	public final int DRMax(){
		return DRMax(buffedLvl());
	}

	//闪避额外判定次数：默认没有额外判定，具体护甲可覆写（见 XArmor、PlateArmor）
	public int extraEvasionRolls(){
		return 0;
	}

	//在 Char.hit() 中调用：额外进行若干次闪避判定，取对防守方最有利的结果
	//所有修正系数均为正数乘区，先取最大值再乘系数与逐次乘系数等价
	public static float extraEvasionRolls( Char defender, float defRoll, float defStat ){
		if (defender instanceof Hero){
			Armor armor = ((Hero) defender).belongings.armor();
			if (armor != null){
				int extra = armor.extraEvasionRolls();
				for (int i = 0; i < extra; i++){
					defRoll = Math.max( defRoll, Random.Float( defStat ) );
				}
			}
		}
		return defRoll;
	}

	public int DRMax(int lvl){
		if (Dungeon.isChallenged(Challenges.NO_ARMOR)){
			return 1 + tier + lvl + augment.defenseFactor(lvl);
		}

		int max = tier * (2 + lvl) + augment.defenseFactor(lvl);
		if (lvl > max){
			return ((lvl - max)+1)/2;
		} else {
			return max;
		}
	}

	public final int DRMin(){
		return DRMin(buffedLvl());
	}

	public int DRMin(int lvl){
		if (Dungeon.isChallenged(Challenges.NO_ARMOR)){
			return 0;
		}

		int max = DRMax(lvl);
		if (lvl >= max){
			return (lvl - max);
		} else {
			return lvl;
		}
	}
	public int drRoll( Char owner ) {
		int dr = 0;
		int armDr = Random.NormalIntRange(DRMin(), DRMax());
		if (owner instanceof Hero) {
			Hero hero = (Hero) owner;
			if (hero.STR() < STRReq())
				armDr -= 2 * (STRReq() - hero.STR());
		}
		if (outside != null)
			armDr = Math.min(armDr, WarriorTalent.secondArmorCap());
		if (armDr > 0) dr += armDr;
		if (inside != null) dr += inside.drRoll(owner);
		return dr;
	}
    public float evasionFactor( Char owner, float evasion){

		if (testingNoArmDefSkill) return evasion;

		if (glyph instanceof Stone && owner.buff(MagicImmune.class) == null && !((Stone)glyph).testingEvasion()){
			return 0;
		}
		
		if (owner instanceof Hero && outside == null){
			int aEnc = STRReq() - ((Hero) owner).STR();
			if (aEnc > 0) evasion /= Math.pow(1.5, aEnc);
			
			Momentum momentum = owner.buff(Momentum.class);
			if (momentum != null)
				evasion += momentum.evasionBonus(((Hero) owner).lvl, Math.max(0, -aEnc));
		}
		float add = augment.evasionFactor(buffedLvl());
        if ( outside != null )
            // 战士（UMP45）坚守：副护甲闪避上限（实现见 WarriorTalent）
            add = Math.min( WarriorTalent.secondArmorCap(), add);
		evasion += add;
		if (inside != null)
			evasion = inside.evasionFactor(owner, evasion);
		return evasion;
	}
	
	public float speedFactor( Char owner, float speed ){
		
		if (owner instanceof Hero) {
			int aEnc = STRReq() - ((Hero) owner).STR();
			int baseNeed = baseSTRReq() - ((Hero) owner).STR();
			if (aEnc > 0)
                speed /= Math.pow(1.2, aEnc);
            int str = Math.max(0, baseSTRReq() - ((Hero) owner).STR());
            String cause = "";
            if (owner.wholeTime())
                cause = "以完整回合盘初步判断护甲等级。";
            else if (baseNeed > 0 && aEnc <= 0)
                cause = "以没有超力惩罚初步判断护甲等级。";
            if (baseNeed > 0 && (owner.wholeTime() || aEnc <=0))
                guessLevel(STRNeed(str - Math.max(0, aEnc)), cause);
		}else {
            if (hasGlyph(Swiftness.class, owner)) {
                boolean enemyNear = false;
                PathFinder.buildDistanceMap(owner.pos, Dungeon.level.passable, 2);
                for (Char ch : Actor.chars()) {
                    if (PathFinder.distance()[ch.pos] != Integer.MAX_VALUE && owner.alignment != ch.alignment) {
                        enemyNear = true;
                        break;
                    }
                }
                if (!enemyNear) {
                    speed *= (1.2f + 0.04f * buffedLvl());
                }
            } else if (hasGlyph(Flow.class, owner) && Dungeon.level.water[owner.pos]) {
                speed *= (2f + 0.25f * buffedLvl());
            }

            if (hasGlyph(Bulk.class, owner) &&
                    (Dungeon.level.map[owner.pos] == Terrain.DOOR
                            || Dungeon.level.map[owner.pos] == Terrain.OPEN_DOOR)) {
                speed /= 3f;
            }
        }
		
		return speed;
		
	}

    public float stealthFactor( Char owner, float stealth ){

        if (hasGlyph(Obfuscation.class, owner))
            stealth += 1 + GlyphLevel(Obfuscation.class)/3f;

        return stealth;
    }
	@Override
	public int level() {
		int level = super.level();
		if (curseInfusionBonus) level += 1 + level/6;
		return level;
	}
	
	//other things can equip these, for now we assume only the hero can be affected by leveling debuffs
	@Override
	public int buffedLvl(int lvl) {
        int level = super.buffedLvl(lvl);
		if (isEquipped( Dungeon.hero() )) {
            // 56-1式天赋：火线补给/饭饱为钢/饱腹护甲（实现见 Type561Talent）
            level = Type561Talent.armorLevelBonus(Dungeon.hero(), level);
            //down at 200, 200+300, 200+300+400, ...
            level -= (int) ((Math.sqrt(200*broken + 22500) - 150)/100);
            level += RingOfKing.updateMultiplier(Dungeon.hero());
		}
		return level;
	}
	
	@Override
	public Item upgrade() {
		return upgrade( false );
	}
	
	public Item upgrade( boolean inscribe ) {

        broken = 0;
		if (inscribe){
			if (glyph == null){
				inscribe( Glyph.random() );
			}
		} else if (glyph != null) {
			//硬化后：从 +6 起按 10/20/40/80/100% 概率失去硬化（铭文保留）
			if (glyphHardened) {
				if (level() >= 6 && Random.Float(10) < Math.pow(2, level()-6)){
					glyphHardened = false;
				}
			} else if (hasCurseGlyph()){
				if (Random.Int(3) == 0) inscribe(null);
			} else{

                //the chance from +4/5, and then +6 can be set to 0% with metamorphed runic transference
                // 非战士蜕变符文转移的刻印丢失强化等级加成（实现见 WarriorTalent）
                int lossChanceStart = 4 + WarriorTalent.runicLossChanceBonus(Dungeon.hero());

                if (level() >= lossChanceStart && Random.Float(10) < Math.pow(2, level()-4)) {
                    inscribe(null);
                }
			}
		}
		
		cursed = false;

		if (seal != null && seal.level() == 0)
			seal.upgrade();

		return super.upgrade();
	}
	
	public int proc( Char attacker, Char defender, int damage ) {
		if (overLoad == OverLoad.OVERLOADING)
            overLoadLeft -= 4;
		if (defender.buff(MagicImmune.class) == null) {
			//最外层刻印始终生效
			if (glyph != null)
				damage = glyph.proc( this, attacker, defender, damage );
			//最内层带有刻印的外骨骼，其刻印同样生效（中间层忽略）
			Armor theLast = theLastHasGlyph();
			if (theLast != null && theLast.glyph != null)
				damage = theLast.glyph.proc( theLast, attacker, defender, damage );
		}
		
		if (!levelKnown && defender == Dungeon.hero()) {
			float uses = Math.min( availableUsesToID, Talent.itemIDSpeedFactor(Dungeon.hero(), this) );
			availableUsesToID -= uses;
			usesLeftToID -= uses;
			if (usesLeftToID <= 0) {
				if (ShardOfOblivion.passiveIDDisabled()){
					if (usesLeftToID > -1){
						GLog.p(Messages.get(ShardOfOblivion.class, "identify_ready"), name());
					}
					setIDReady();
				} else {
					identify();
					GLog.p( Messages.get(Armor.class, "identify") );
					Badges.validateItemLevelAquired( this );
				}
			}
		}
		
		return damage;
	}
	
	@Override
	public void onHeroGainExp(float levelPercent, Hero hero) {
		if (inside != null)
			inside.onHeroGainExp(levelPercent, hero);
		levelPercent *= Talent.itemIDSpeedFactor(hero, this);
		if (!levelKnown && isEquipped(hero) && availableUsesToID <= USES_TO_ID/2f) {
			//gains enough uses to ID over 0.5 levels
			availableUsesToID = Math.min(USES_TO_ID/2f, availableUsesToID + levelPercent * USES_TO_ID);
		}
	}
	
	@Override
	public String name() {
        if (glyph == null)
            return super.name();
        if (cursedKnown || !glyph.curse() || Dungeon.isGameMode(WndStartGame.GameMode.IDENTIFY))
            return glyph.name( super.name() );
		return super.name();
	}
	
	@Override
	public String info() {
		String info = super.info();
		
		if (levelKnown) {
			info += "\n\n" + Messages.get(Armor.class, "curr_absorb", DRMin(), DRMax(), STRReq(true));
			
			if (Dungeon.hero() != null && STRReq(true) > Dungeon.hero().STR()) {
				info += " " + Messages.get(Armor.class, "too_heavy");
			}
		} else {
            int lvl = TextGuessingBuffedLevel();
			info += "\n\n" + Messages.get(Armor.class, "avg_absorb", DRMin(lvl), DRMax(lvl), STRReq(false));

			if (Dungeon.hero() != null && STRReq(false) > Dungeon.hero().STR()) {
				info += " " + Messages.get(Armor.class, "probably_too_heavy");
			}
		}

		switch (augment) {
			case EVASION:
				info += " " + Messages.get(Armor.class, "evasion");
				break;
			case DEFENSE:
				info += " " + Messages.get(Armor.class, "defense");
				break;
			case NONE:
		}
		
		if (glyph != null  && (cursedKnown || !glyph.curse())) {
			info += "\n\n" +  Messages.get(Armor.class, "inscribed", glyph.name());
			if (glyphHardened) info += " " + Messages.get(Armor.class, "glyph_hardened");
			info += " " + glyph.desc();
		} else if (glyphHardened){
			info += "\n\n" + Messages.get(Armor.class, "hardened_no_glyph");
		}
		
		if (cursed && isEquipped( Dungeon.hero() )) {
			info += "\n\n" + Messages.get(Armor.class, "cursed_worn");
		} else if (cursedKnown && cursed) {
			info += "\n\n" + Messages.get(Armor.class, "cursed");
		} else if (seal != null) {
			info += "\n\n" + Messages.get(Armor.class, "seal_attached", seal.maxShield(tier, level()));
			info += "\n\n" + Messages.get(Armor.class, "seal_transmute_hint");
		} else if (!isIdentified() && cursedKnown){
			info += "\n\n" + Messages.get(Armor.class, "not_cursed");
		}
        if (broken>0) {
            info += "\n\n" + Messages.get(Armor.class, "broken_times", broken);
        }

        if (overLoad != OverLoad.NONE)
            info += "\n\n" + Messages.get(Item.class, overLoad.name(), overLoadLeft);
		return info;
	}

	@Override
	public Emitter emitter() {
		if (seal == null) return super.emitter();
		Emitter emitter = new Emitter();
		emitter.pos(ItemSpriteSheet.film.width(image)/2f + 2f, ItemSpriteSheet.film.height(image)/3f);
		emitter.fillTarget = false;
		emitter.pour(Speck.factory( Speck.RED_LIGHT ), 0.6f);
		return emitter;
	}

	@Override
	public Item random() {
		//+0: 75% (3/4)
		//+1: 20% (4/20)
		//+2: 5%  (1/20)
		int n = 0;
		if (Random.Int(4) == 0) {
			n++;
			if (Random.Int(5) == 0) {
				n++;
			}
		}
		level(n);

		//we use a separate RNG here so that variance due to things like parchment scrap
		//does not affect levelgen
		try (Rng.Scope s = Rng.nextSubstream()) {

			//30% chance to be cursed
			//15% chance to be inscribed
			//羊皮纸碎片饰品：改变诅咒/铭文出现概率（实现见 ParchmentScrap）
			float effectRoll = Random.Float();
			if (effectRoll < 0.3f * ParchmentScrap.curseChanceMultiplier()) {
				inscribe(Glyph.randomCurse());
				cursed = true;
			} else if (effectRoll >= 1f - (0.15f * ParchmentScrap.enchantChanceMultiplier())){
				inscribe();
			}

		}

		return this;
	}

	public int STRReq(){
        return STRReq(true);
	}

    private int baseSTRReq(){
        int req = STRReq(0);
        if (masteryPotionBonus){
            req -= 2;
        }
        return req;
    }

    public int STRReq(boolean onUse){
        int lvl ;
        if (isIdentified() || onUse)
            lvl = level();
        else
            lvl = TextGuessingLevel();
        int req = STRReq(lvl);
        if (Dungeon.hero() != null && isEquipped(Dungeon.hero()))
            req += RingOfKing.updateMultiplier(Dungeon.hero());
        if (masteryPotionBonus){
            req -= 2;
        }
        return req;
    }

	public int STRReq(int lvl){
		return STRReq(tier, lvl);
	}

	protected static int STRReq(int tier, int lvl){
		lvl = Math.max(0, lvl);

		//strength req decreases at +1,+3,+6,+10,etc.
		return (8 + tier * 2) - (int)(Math.sqrt(8 * lvl + 1) - 1)/2;
	}

    public int STRNeed(int extraSTR){
        return extraSTR * (extraSTR + 1) / 2;
    }

	@Override
	public int value() {
		if (seal != null) return 0;

		int price = 20 * tier;
		if (hasGoodGlyph()) {
			price *= 1.5;
		}
		if (cursedKnown && (cursed || hasCurseGlyph())) {
			price /= 2;
		}
		if (levelKnown && level() > 0) {
			price *= (level() + 1);
		}
		if (price < 1) {
			price = 1;
		}
		return price;
	}

	public Armor inscribe( Glyph glyph ) {
		if (glyph == null || !glyph.curse()) curseInfusionBonus = false;
		this.glyph = glyph;
		updateQuickslot();
		//the hero needs runic transference to actually transfer, but we still attach the glyph here
		// in case they take that talent in the future
		if (seal != null){
			seal.setGlyph(glyph);
		}
        if (glyph != null && isIdentified() && Dungeon.hero() != null
                && Dungeon.hero().isAlive() && Dungeon.hero().belongings.contains(this)){
            Catalog.setSeen(glyph.getClass());
        }
		return this;
	}

	public Armor inscribe() {

		Class<? extends Glyph> oldGlyphClass = glyph != null ? glyph.getClass() : null;
		Glyph gl = Glyph.random( oldGlyphClass );

		return inscribe( gl );
	}

	public boolean hasGlyph(Class<?extends Glyph> type, Char owner) {
		if (owner.buff(MagicImmune.class) != null)
			return false;
		//最外层外骨骼自身的刻印始终生效
		if (outside == null && glyph != null && glyph.getClass() == type)
			return true;
		//最内层带有刻印的外骨骼刻印生效，中间层忽略
		Armor theLast = theLastHasGlyph();
		if (theLast != null)
			return theLast.glyph != null && theLast.glyph.getClass() == type;
		//没有更深的复合层时，本层自身即“最内层”
		return glyph != null && glyph.getClass() == type;
	}
	private Armor theLastHasGlyph() {
		Armor inside = this.inside;
		Armor hasGlyph = null;
		while (inside != null) {
			if (inside.glyph != null)
				hasGlyph = inside;
			inside = inside.inside;
		}
		return hasGlyph;
	}
	//统计自身与复合外骨骼的同种刻印等级，同种刻印复合时额外+1
	public int GlyphLevel(Class<?extends Glyph> type){
		int lvl = 0;
		if (glyph != null && glyph.getClass() == type){
			lvl += buffedLvl();
		}
		Armor theLast = theLastHasGlyph();
		if (theLast != null && theLast.glyph != null && theLast.glyph.getClass() == type){
			lvl += theLast.buffedLvl();
			if (glyph != null && glyph.getClass() == theLast.glyph.getClass())
				lvl++;
		}
		return lvl;
	}

	public void guessArmorByGlyph(Class<?extends Glyph> type){
		guessArmorByGlyph(type, type == Camouflage.class);
	}

	private void guessArmorByGlyph(Class<?extends Glyph> type, boolean grass){
		Armor theLast = theLastHasGlyph();
		if (glyph != null && glyph.getClass() == type
				&& buffedLvl() == GlyphLevel(type)) {
			int lvl = level();
			if (grass) {
				if (lvl % 2 == 1)
					lvl--;
				guessLevel(lvl, "外骨骼触发迷彩刻印，以隐身回合数判断。");
			}
			else
				guessLevel(lvl, "外骨骼刻印影响回合盘，以完整回合盘触发，精准判断。");
		}
		else if (theLast != null && theLast.glyph != null && theLast.glyph.getClass() == type
				&& theLast.buffedLvl() == GlyphLevel(type)) {
			int lvl = theLast.level();
			if (grass) {
				if (lvl % 2 == 1)
					lvl--;
				theLast.guessLevel(lvl, "外骨骼触发迷彩刻印，以隐身回合数判断。");
			}
			else
				theLast.guessLevel(lvl, "外骨骼刻印影响回合盘，以完整回合盘触发，精准判断。");
		}
		else if (theLast != null && theLast.glyph != null && theLast.glyph.getClass() == type
				&& glyph != null && glyph.getClass() == type) {
			if (levelKnown) {
				int lvl = theLast.level();
				if (grass) {
					if (GlyphLevel(type) % 2 == 1)
						lvl--;
					theLast.guessLevel(lvl, "复合外骨骼触发迷彩刻印，以隐身回合数判断。");
				}
				else
					theLast.guessLevel(lvl, "复合外骨骼刻印影响回合盘，以完整回合盘触发，精准判断。");
			}
			else if (theLast.levelKnown) {
				int lvl = level();
				if (grass) {
					if (GlyphLevel(type) % 2 == 1)
						lvl--;
					guessLevel(lvl, "复合外骨骼触发迷彩刻印，以隐身回合数判断。");
				}
				else
					guessLevel(lvl, "复合外骨骼刻印影响回合盘，以完整回合盘触发，精准判断。");
			}
		}
	}

	//these are not used to process specific glyph effects, so magic immune doesn't affect them
	public boolean hasGoodGlyph(){
		return glyph != null && !glyph.curse();
	}

	public boolean hasCurseGlyph(){
		return glyph != null && glyph.curse();
	}
	
	@Override
	public ItemSprite.Glowing glowing() {
		return glyph != null && (cursedKnown || !glyph.curse()) ? glyph.glowing() : null;
	}
	
	public static abstract class Glyph implements Bundlable {
		
		public static final Class<?>[] common = new Class<?>[]{
				Obfuscation.class, Swiftness.class, Viscosity.class, Potential.class };
		
		public static final Class<?>[] uncommon = new Class<?>[]{
				Brimstone.class, Stone.class, Entanglement.class,
				Repulsion.class, Camouflage.class, Flow.class };
		
		public static final Class<?>[] rare = new Class<?>[]{
				Affection.class, AntiMagic.class, Thorns.class };
		
		private static final float[] typeChances = new float[]{
				50, //12.5% each
				40, //6.67% each
				10  //3.33% each
		};

		public static final Class<?>[] curses = new Class<?>[]{
				AntiEntropy.class, Corrosion.class, Displacement.class, Metabolism.class,
				Multiplicity.class, Stench.class, Overgrowth.class, Bulk.class
		};
		
		public abstract int proc( Armor armor, Char attacker, Char defender, int damage );
		
		public String name() {
			if (!curse())
				return name( Messages.get(this, "glyph") );
			else
				return name( Messages.get(Item.class, "curse"));
		}
		
		public String name( String armorName ) {
			return Messages.get(this, "name", armorName);
		}

		public String desc() {
			return Messages.get(this, "desc");
		}

		public boolean curse() {
			return false;
		}
		
		@Override
		public void restoreFromBundle( Bundle bundle ) {
		}

		@Override
		public void storeInBundle( Bundle bundle ) {
		}
		
		public abstract ItemSprite.Glowing glowing();

		@SafeVarargs
        public static Glyph random(Class<? extends Glyph> ... toIgnore ) {
			switch(Random.chances(typeChances)){
				case 0: default:
					return randomCommon( toIgnore );
				case 1:
					return randomUncommon( toIgnore );
				case 2:
					return randomRare( toIgnore );
			}
		}

		@SafeVarargs
        public static Glyph randomCommon(Class<? extends Glyph> ... toIgnore ){
			ArrayList<Class<?>> glyphs = new ArrayList<>(Arrays.asList(common));
			glyphs.removeAll(Arrays.asList(toIgnore));
			if (glyphs.isEmpty()) {
				return random();
			} else {
				return (Glyph) Reflection.newInstance(Random.element(glyphs));
			}
		}

		@SafeVarargs
        public static Glyph randomUncommon(Class<? extends Glyph> ... toIgnore ){
			ArrayList<Class<?>> glyphs = new ArrayList<>(Arrays.asList(uncommon));
			glyphs.removeAll(Arrays.asList(toIgnore));
			if (glyphs.isEmpty()) {
				return random();
			} else {
				return (Glyph) Reflection.newInstance(Random.element(glyphs));
			}
		}

		@SafeVarargs
        public static Glyph randomRare(Class<? extends Glyph> ... toIgnore ){
			ArrayList<Class<?>> glyphs = new ArrayList<>(Arrays.asList(rare));
			glyphs.removeAll(Arrays.asList(toIgnore));
			if (glyphs.isEmpty()) {
				return random();
			} else {
				return (Glyph) Reflection.newInstance(Random.element(glyphs));
			}
		}

		@SafeVarargs
        public static Glyph randomCurse(Class<? extends Glyph> ... toIgnore ){
			ArrayList<Class<?>> glyphs = new ArrayList<>(Arrays.asList(curses));
			glyphs.removeAll(Arrays.asList(toIgnore));
			if (glyphs.isEmpty()) {
				return random();
			} else {
				return (Glyph) Reflection.newInstance(Random.element(glyphs));
			}
		}
		
	}
    public class mixArmor extends Buff {

        {
            revivePersists = true;
        }

        private static final float equipRecover  = 1F;
        private static final float unEquipRecover  = 2F;
        private static final float outsideBroken   = 1F;
        private static final float insideBroken   = 0.5F;

        @Override
        public boolean attachTo( Char target ) {
            super.attachTo( target );

            if (broken > 0 && duration > 0 && CooldownTracker.updateTime > duration){
                int num = CooldownTracker.updateTime;
                broken -= unEquipRecover*(num - duration);
                broken = Math.max(0, broken);
                duration = CooldownTracker.updateTime;
            }
            return true;
        }
        @Override
        public void detach() {
            super.detach();
            mixArmorTracker = null;
        }

        @Override
        public String toString() {
            return armor().toString();
        }
        @Override
        public String desc(){
             return armor().broken + "\n" + armor().duration + "\n" + CooldownTracker.updateTime;
        }
        @Override
        public boolean act() {
            spend(TICK);
            duration = CooldownTracker.updateTime;
			
			LockedFloor lock = target.buff(LockedFloor.class);
			if(lock != null && !lock.regenOn())
				return true;

            if (target.isEquip(armor())){
                if (inside != null)
                    broken += outsideBroken;
                else if (outside != null)
                    broken += insideBroken;
                else
                    broken -= equipRecover;
            }
            else
                broken -= unEquipRecover;
            if (broken <= 0){
                broken = 0;
                if (target.isEquip(armor()))
                    detach();
            }
            return true;
        }

        public Armor armor(){
            return Armor.this;
        }
    }
}
