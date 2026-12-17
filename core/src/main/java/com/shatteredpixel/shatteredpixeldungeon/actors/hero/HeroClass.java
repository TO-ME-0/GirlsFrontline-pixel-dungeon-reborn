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

package com.shatteredpixel.shatteredpixeldungeon.actors.hero;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.Badges;
import com.shatteredpixel.shatteredpixeldungeon.Challenges;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.QuickSlot;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.DandelionOwner.CardSelectorBuff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Hunger;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.abilities.ArmorAbility;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.abilities.Education;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.abilities.huntress.NaturesPower;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.abilities.huntress.SpectralBlades;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.abilities.huntress.SpiritHawk;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.abilities.mage.ElementalBlast;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.abilities.mage.WarpBeacon;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.abilities.mage.WildMagic;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.abilities.rogue.DeathMark;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.abilities.rogue.ShadowClone;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.abilities.rogue.SmokeBomb;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.abilities.type561.Type56FourOne;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.abilities.type561.Type56FourThree;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.abilities.type561.Type56FourTwo;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.abilities.warrior.Endure;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.abilities.warrior.HeroicLeap;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.abilities.warrior.Shockwave;
import com.shatteredpixel.shatteredpixeldungeon.custom.testmode.AttributeViewer;
import com.shatteredpixel.shatteredpixeldungeon.custom.testmode.BackpackCleaner;
import com.shatteredpixel.shatteredpixeldungeon.custom.testmode.CustomWeapon;
import com.shatteredpixel.shatteredpixeldungeon.custom.testmode.ImmortalShieldAffecter;
import com.shatteredpixel.shatteredpixeldungeon.custom.testmode.LevelTeleporter;
import com.shatteredpixel.shatteredpixeldungeon.custom.testmode.MobPlacer;
import com.shatteredpixel.shatteredpixeldungeon.custom.testmode.TestBag;
import com.shatteredpixel.shatteredpixeldungeon.custom.testmode.TimeReverser;
import com.shatteredpixel.shatteredpixeldungeon.custom.testmode.TrapPlacer;
import com.shatteredpixel.shatteredpixeldungeon.custom.testmode.WandOfReflectDisintegration;
import com.shatteredpixel.shatteredpixeldungeon.custom.testmode.MapEditor;
import com.shatteredpixel.shatteredpixeldungeon.custom.testmode.generator.LazyTest;
import com.shatteredpixel.shatteredpixeldungeon.custom.testmode.generator.TestArmor;
import com.shatteredpixel.shatteredpixeldungeon.custom.testmode.generator.TestArtifact;
import com.shatteredpixel.shatteredpixeldungeon.custom.testmode.generator.TestMelee;
import com.shatteredpixel.shatteredpixeldungeon.custom.testmode.generator.TestMissile;
import com.shatteredpixel.shatteredpixeldungeon.custom.testmode.generator.TestPotion;
import com.shatteredpixel.shatteredpixeldungeon.custom.testmode.generator.TestRing;
import com.shatteredpixel.shatteredpixeldungeon.custom.testmode.generator.debugBook;
import com.shatteredpixel.shatteredpixeldungeon.SPDSettings;
import com.shatteredpixel.shatteredpixeldungeon.items.BrokenSeal;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.Waterskin;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.B1Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.ClothArmor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.X1Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.CloakOfShadows;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.RedBook;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.RedBookOld;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.MedicalKit;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.Gun561;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.Gun561Old;
import com.shatteredpixel.shatteredpixeldungeon.items.bags.FoodPouch;
import com.shatteredpixel.shatteredpixeldungeon.items.bags.MagicalHolster;
import com.shatteredpixel.shatteredpixeldungeon.items.bags.PotionBandolier;
import com.shatteredpixel.shatteredpixeldungeon.items.bags.ScrollHolder;
import com.shatteredpixel.shatteredpixeldungeon.items.bags.VelvetPouch;
import com.shatteredpixel.shatteredpixeldungeon.items.bombs.TestBomb;
import com.shatteredpixel.shatteredpixeldungeon.items.food.Food;
import com.shatteredpixel.shatteredpixeldungeon.items.food.SaltyZongzi;
import com.shatteredpixel.shatteredpixeldungeon.items.food.SmallRation;
import com.shatteredpixel.shatteredpixeldungeon.items.food.SugarZongzi;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfExperience;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfHaste;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfHealing;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfInvisibility;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfLiquidFlame;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfMindVision;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfStrength;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.exotic.PotionOfDivineInspiration;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfIdentify;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfLullaby;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfMagicMapping;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfRage;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfRecharging;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfRemoveCurse;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfTerror;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfTransmutation;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfUpgrade;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.M79;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfMagicMissile;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.SpiritBow;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.M4A1;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.MagesStaff;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.SA.Welrod;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.SMG.M9;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.SMG.Ump45;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.LR.GSH18;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.special.M320;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.UG.Cannon;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.ThrowingKnife;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.ThrowingStone;
import com.shatteredpixel.shatteredpixeldungeon.journal.Catalog;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndStartGame;
import com.watabou.noosa.Game;
import com.watabou.utils.DeviceCompat;

import java.util.ArrayList;
import java.util.HashMap;

public enum HeroClass {

	WARRIOR,
	MAGE,
	ROGUE,
	HUNTRESS,
	TYPE561,
	TYPE561_OLD,
	GSH18,
	HK416,
	Dandelion,
	PUBLIC_1,
    NONE;
	public boolean show = true;
	public boolean show() {
		switch (this) {
			case NONE: case PUBLIC_1:
				return false;
			case TYPE561_OLD:
				return !TYPE561.show;
			default:
				return show;
		}
	}
	public boolean descIsSameAs(HeroClass heroClass) {
		if (this == NONE || heroClass == NONE || this == heroClass)
			return true;
		if (this == TYPE561 && heroClass == TYPE561_OLD
				|| this == TYPE561_OLD && heroClass == TYPE561)
			return true;
		return false;
	}
    public static final HashMap<String, String> rename = new HashMap<>();
    static {

    }

	public ArrayList<HeroSubClass> subClasses() {
		ArrayList<HeroSubClass> person = new ArrayList<>();
		switch (this) {
			case WARRIOR:
				person.add(HeroSubClass.BERSERKER);
				person.add(HeroSubClass.GLADIATOR);
				break;
			case MAGE:
				person.add(HeroSubClass.BATTLEMAGE);
				person.add(HeroSubClass.WARLOCK);
				break;
			case ROGUE:
				person.add(HeroSubClass.ASSASSIN);
				person.add(HeroSubClass.FREERUNNER);
				break;
			case HUNTRESS:
				person.add(HeroSubClass.SNIPER);
				person.add(HeroSubClass.WARDEN);
				person.add(HeroSubClass.SUPER_AI);
				break;
			case TYPE561:
				person.add(HeroSubClass.EMP_BOMB);
				person.add(HeroSubClass.GUN_MASTER);
				break;
			case TYPE561_OLD:
				person.add(HeroSubClass.PULSETROOPER);
				person.add(HeroSubClass.MODERN_REBORNER);
				break;
			case GSH18:
				person.add(HeroSubClass.FUTURE_STAR);
				person.add(HeroSubClass.MOBILE_MEDICALTABLE);
				break;
			case HK416:
				person.add(HeroSubClass.PARASITIC_GRENADE);
				person.add(HeroSubClass.AGENT);
				break;
			default:
				person.add(HeroSubClass.NONE);
				break;
			case Dandelion:
				break;
		}
		return person;
	}
	public ArrayList<ArmorAbility> armorAbilities(){
		ArrayList<ArmorAbility> person = new ArrayList<>();
		switch (this) {
			case WARRIOR: default:
				person.add(new HeroicLeap());
				person.add(new Shockwave());
				person.add(new Endure());
				break;
			case MAGE:
				person.add(new ElementalBlast());
				person.add(new WildMagic());
				person.add(new WarpBeacon());
				break;
			case ROGUE:
				person.add(new SmokeBomb());
				person.add(new DeathMark());
				person.add(new ShadowClone());
				break;
			case HUNTRESS:
				person.add(new SpectralBlades());
				person.add(new NaturesPower());
				person.add(new SpiritHawk());
				break;
			case TYPE561:
			case TYPE561_OLD:
				person.add(new Type56FourOne());
				person.add(new Type56FourTwo());
				person.add(new Type56FourThree());
				break;
			case GSH18:
				person.add(new HeroicLeap());
				person.add(new Shockwave());
				person.add(new Endure());
				break;
			case HK416:
				person.add(new HeroicLeap());
				person.add(new Shockwave());
				person.add(new Endure());
				break;
			case Dandelion:
				break;
		}
		person.add(new Education());
		return person;
	}
	public void initHero( Hero hero ) {

		hero.heroClass = this;
		Talent.initClassTalents(hero);

		//X系列外骨骼/B系列防弹插板解锁后，可选择替换角色初始布甲（两者互斥）。
		//战士的破碎纹章由 initWarrior 统一挂到当前护甲上，因此替换后同样会带纹章。
		Item i;
		if (SPDSettings.exoArmorUnlocked() && SPDSettings.exoT1Spawn()) {
			i = new X1Armor();
		} else if (SPDSettings.bulletproofUnlocked() && SPDSettings.bulletproofT1Spawn()) {
			i = new B1Armor();
		} else {
			i = new ClothArmor();
		}
		i = i.identify();
		if (!Challenges.isItemBlocked(i)) hero.belongings.armor = (Armor)i;

		i = new Food();
		if (!Challenges.isItemBlocked(i)) i.collect();

		new VelvetPouch().collect();
		Dungeon.LimitedDrops.VELVET_POUCH.drop();
		
		new FoodPouch().collect();
		
		Waterskin waterskin = new Waterskin();
		waterskin.collect();

        LevelTeleporter LevelTP = new LevelTeleporter();
        TestBomb testBomb       = new TestBomb();
		if (Dungeon.isGameMode(WndStartGame.GameMode.IDENTIFY)){
			new PotionOfStrength().identify();
			new ScrollOfUpgrade().identify();
		}
		if (DeviceCompat.isDebug() || Dungeon.isChallenged(Challenges.TEST_MODE)){
			CustomWeapon customWeapon = new CustomWeapon();
			customWeapon.adjustStatus();
			customWeapon.identify().collect();
			testBomb.quantity(100).collect();
			new TestBag().collect();
            new debugBook().collect();
            
            new ImmortalShieldAffecter().collect();
            
			new TrapPlacer().collect();
			
			new MobPlacer().collect();
			
			new Cannon().identify().collect();
			
			new TimeReverser().collect();
			
			new BackpackCleaner().collect();
			
			LevelTP.collect();
			
			new LazyTest().collect();
            new MapEditor().collect();
            
			new TestArmor().collect();
			new TestArtifact().collect();
			new TestMelee().collect();
			new TestMissile().collect();
			new TestRing().collect();
			new TestPotion().collect();
			new AttributeViewer().collect();
			
			new ScrollHolder().collect();
			Dungeon.LimitedDrops.SCROLL_HOLDER.drop();
			
			new PotionBandolier().collect();
			Dungeon.LimitedDrops.POTION_BANDOLIER.drop();
			
			new MagicalHolster().collect();
			Dungeon.LimitedDrops.MAGICAL_HOLSTER.drop();
			
			waterskin.fill();
			
			new WandOfReflectDisintegration().identify().collect();
		}

		new ScrollOfIdentify().identify();

        Hunger.minLevel = 0;
		switch (this) {
			case WARRIOR:
				initWarrior( hero );
				break;

			case MAGE:
				initMage( hero );
				break;

			case ROGUE:
				initRogue( hero );
				break;

			case HUNTRESS:
				initHuntress( hero );
				break;

			case TYPE561:
				initType561( hero );
				break;
			case TYPE561_OLD:
				initType561_OLD( hero );
				break;

			case GSH18:
				initGSH18( hero );
				break;

			case HK416:
				initHK416( hero );
				break;

			case Dandelion:
				initDandelion( hero );
				break;
        }

        if (Game.isDebug)
            initDebugItem(hero);
		for (int s = 0; s < QuickSlot.SIZE; s++){
			if (Dungeon.quickslot.getItem(s) == null){
				Dungeon.quickslot.setSlot(s, waterskin);
				break;
			}
		}
        if (DeviceCompat.isDebug() || Dungeon.isChallenged(Challenges.TEST_MODE)){
            Dungeon.quickslot.setSlot(0, LevelTP);
            Dungeon.quickslot.setSlot(1, testBomb);
        }
		if (Dungeon.isChallenged(Challenges.NO_FOOD)){
			new SmallRation().collect();
		}

	}

	public Badges.Badge masteryBadge() {
		switch (this) {
			case WARRIOR:
				return Badges.Badge.MASTERY_WARRIOR;
			case MAGE:
				return Badges.Badge.MASTERY_MAGE;
			case ROGUE:
				return Badges.Badge.MASTERY_ROGUE;
			case HUNTRESS:
				return Badges.Badge.MASTERY_HUNTRESS;
			case TYPE561:
			case TYPE561_OLD:
				return Badges.Badge.MASTERY_TYPE561;
			case GSH18:
				return Badges.Badge.MASTERY_GSH18;
			case HK416:
				return Badges.Badge.MASTERY_HK416;
			case Dandelion:
				return Badges.Badge.MASTERY_DANDELION;
		}
		return null;
	}
    private static void initDebugItem(Hero hero){
    }
	private static void initWarrior( Hero hero ) {
		(hero.belongings.weapon = new Ump45()).identify();
		new PotionOfHealing().identify().collect();
		new PotionOfStrength().identify().collect();
		new ScrollOfRage().identify();
		if (hero.belongings.armor != null){
			hero.belongings.armor.affixSeal(new BrokenSeal());
			Catalog.setSeen(BrokenSeal.class); //as it's not added to the inventory
		}

		ThrowingStone stone = new ThrowingStone();
		stone.identify().quantity(3).collect();
		Dungeon.quickslot.setSlot(0, stone);
	}

	private static void initMage( Hero hero ) {
		MagesStaff staff;
		staff = new MagesStaff(new WandOfMagicMissile());
		(hero.belongings.weapon = staff).identify();
		hero.belongings.weapon.activate(hero);
		Dungeon.quickslot.setSlot(0, staff);

		new ScrollOfRecharging().identify().collect();
		new PotionOfLiquidFlame().identify();
		new ScrollOfUpgrade().identify();
	}

	private static void initRogue( Hero hero ) {
		(hero.belongings.weapon = new Welrod()).identify();

		CloakOfShadows cloak = new CloakOfShadows();
		(hero.belongings.artifact = cloak).identify();
		hero.belongings.artifact.activate( hero );

		ThrowingKnife knives = new ThrowingKnife();
		knives.identify().quantity(3).collect();

		Dungeon.quickslot.setSlot(0, cloak);
		Dungeon.quickslot.setSlot(1, knives);

		new PotionOfInvisibility().identify().collect();
		new ScrollOfMagicMapping().identify();
	}

	private static void initHuntress( Hero hero ) {
		(hero.belongings.weapon = new M9()).identify();
		
		SpiritBow bow = new SpiritBow();
		bow.identify().collect();
		Dungeon.quickslot.setSlot(0, bow);
		
		new PotionOfMindVision().identify();
		new ScrollOfLullaby().identify();
	}

	private static void initType561( Hero hero ) {
		Hunger.minLevel = -150;
		Gun561 gun561 = new Gun561();
		(hero.belongings.weapon = gun561).identify();
		hero.belongings.weapon.activate(hero);

		RedBook redBook = new RedBook();
		(hero.belongings.artifact=redBook).identify();
		hero.belongings.artifact.activate(hero);

		Dungeon.quickslot.setSlot(0,redBook);
		Dungeon.quickslot.setSlot(1,gun561);

		new ScrollOfTerror().identify().collect();
		new PotionOfMindVision().identify();
		new SaltyZongzi().collect();
		new SugarZongzi().collect();
	}

	private static void initType561_OLD(Hero hero) {
		Gun561Old gun561 = new Gun561Old();
		(hero.belongings.weapon = gun561).identify();
		hero.belongings.weapon.activate(hero);

		RedBookOld redBook = new RedBookOld();
		(hero.belongings.artifact = redBook).identify();
		hero.belongings.artifact.activate(hero);

		Dungeon.quickslot.setSlot(0, redBook);
		Dungeon.quickslot.setSlot(1, gun561);

		new SaltyZongzi().collect();
		new PotionOfMindVision().identify();
	}

	private static void initGSH18( Hero hero ) {
		// 使用GSH18作为初始武器
		(hero.belongings.weapon = new GSH18()).identify();
		new PotionOfHealing().identify().collect();

		// 开局获得疫苗磁盘
		new ScrollOfRemoveCurse().identify().collect();
		Dungeon.quickslot.setSlot(0, hero.belongings.getItem(ScrollOfRemoveCurse.class));

		// GSH-18 专属神器：便携医疗包
		MedicalKit medicalKit = new MedicalKit();
		(hero.belongings.artifact = medicalKit).identify();
		hero.belongings.artifact.activate(hero);
	}

	private static void initHK416( Hero hero ) {
		// 初始武器 HK MP7（M9 类的显示名即 H&K MP7）
		(hero.belongings.weapon = new M9()).identify();

		// 专属特殊装备：M320 下挂榴弹发射器
		M320 m320 = new M320();
		m320.identify().collect();
		Dungeon.quickslot.setSlot(0, m320);

		// 初始携带 M79
		M79 m79 = new M79();
		m79.identify().collect();
		Dungeon.quickslot.setSlot(1, m79);

		new PotionOfHaste().identify().collect();
		new ScrollOfUpgrade().identify();
	}
	private static void initDandelion( Hero hero ){
		hero.subClass = HeroSubClass.EMPTY;
		M4A1 m = new M4A1();
		(hero.belongings.weapon = m).identify();
		Buff.affect(hero, CardSelectorBuff.class);
		Dungeon.quickslot.setSlot(0, m);
		new PotionOfExperience().identify();
		new ScrollOfTransmutation().identify();
		for (int i = 0; i < 5; i++){
			PotionOfDivineInspiration.addTalent(hero, 0, true);
			PotionOfDivineInspiration.addTalent(hero, 1, true);
			PotionOfDivineInspiration.addTalent(hero, 2, true);
		}
	}
	public String title() {
		return Messages.get(HeroClass.class, name());
	}

	public String desc(){
		return Messages.get(HeroClass.class, name()+"_desc");
	}

	public String spritesheet() {
		switch (this) {
			case WARRIOR: default:
				return Assets.Sprites.WARRIOR;
			case MAGE:
				return Assets.Sprites.MAGE;
			case ROGUE:
				return Assets.Sprites.ROGUE;
			case HUNTRESS:
				return Assets.Sprites.FALCON;
				//return Assets.Sprites.HUNTRESS;
			case TYPE561:
			case TYPE561_OLD:
				return Assets.Sprites.TYPE561;
			case GSH18:
				return Assets.Sprites.GSH18;
			case HK416:
				return Assets.Sprites.HK416;
			case Dandelion:
				return Assets.Sprites.DANDELION;
		}
	}

	/**
	 * 角色在 avatars.png 立绘大图中的槽位坐标（行、列），每行 4 个立绘。
	 * 集中在此处显式声明，避免依赖 ordinal() 导致枚举顺序变化时贴图错位。
	 * @return int[]{row, col}
	 */
	public int[] avatarFrame() {
		switch (this) {
			case WARRIOR: default:			return new int[]{0, 0};
			case MAGE:						return new int[]{0, 1};
			case ROGUE:						return new int[]{0, 2};
			case HK416:						return new int[]{0, 3}; //占位：暂用原隼槽位的头像
			case TYPE561: case TYPE561_OLD:	return new int[]{1, 0};
			case GSH18:						return new int[]{1, 1};
			case HUNTRESS:					return new int[]{1, 2}; //隼的立绘位于丹德莱前一格
			case Dandelion:					return new int[]{1, 3};
		}
	}

	
	public String[] perks() {
		switch (this) {
			case WARRIOR:
			default:
				return new String[]{
						Messages.get(HeroClass.class, "warrior_perk1"),
						Messages.get(HeroClass.class, "warrior_perk2"),
						Messages.get(HeroClass.class, "warrior_perk3"),
						Messages.get(HeroClass.class, "warrior_perk4"),
						Messages.get(HeroClass.class, "warrior_perk5"),
				};
			case MAGE:
				return new String[]{
						Messages.get(HeroClass.class, "mage_perk1"),
						Messages.get(HeroClass.class, "mage_perk2"),
						Messages.get(HeroClass.class, "mage_perk3"),
						Messages.get(HeroClass.class, "mage_perk4"),
						Messages.get(HeroClass.class, "mage_perk5"),
				};
			case ROGUE:
				return new String[]{
						Messages.get(HeroClass.class, "rogue_perk1"),
						Messages.get(HeroClass.class, "rogue_perk2"),
						Messages.get(HeroClass.class, "rogue_perk3"),
						Messages.get(HeroClass.class, "rogue_perk4"),
						Messages.get(HeroClass.class, "rogue_perk5"),
				};
			case HUNTRESS:
				return new String[]{
						Messages.get(HeroClass.class, "huntress_perk1"),
						Messages.get(HeroClass.class, "huntress_perk2"),
						Messages.get(HeroClass.class, "huntress_perk3"),
						Messages.get(HeroClass.class, "huntress_perk4"),
						Messages.get(HeroClass.class, "huntress_perk5"),
				};
			case TYPE561:
			case TYPE561_OLD:
				return new String[]{
						Messages.get(HeroClass.class, "type561_perk1"),
						Messages.get(HeroClass.class, "type561_perk2"),
						Messages.get(HeroClass.class, "type561_perk3"),
						Messages.get(HeroClass.class, "type561_perk4"),
						Messages.get(HeroClass.class, "type561_perk5"),
				};
			case GSH18:
				return new String[]{
						Messages.get(HeroClass.class, "warrior_perk1"),
						Messages.get(HeroClass.class, "warrior_perk2"),
						Messages.get(HeroClass.class, "warrior_perk3"),
						Messages.get(HeroClass.class, "warrior_perk4"),
						"初始获得两瓶治疗药水", // 天赋效果
				};
			case HK416:
				return new String[]{
						Messages.get(HeroClass.class, "hk416_perk1"),
						Messages.get(HeroClass.class, "hk416_perk2"),
						Messages.get(HeroClass.class, "hk416_perk3"),
						Messages.get(HeroClass.class, "hk416_perk4"),
						Messages.get(HeroClass.class, "hk416_perk5"),
				};
			case Dandelion:
				return new String[]{
						Messages.get(HeroClass.class, "warrior_perk1"),
						Messages.get(HeroClass.class, "warrior_perk2"),
						Messages.get(HeroClass.class, "warrior_perk3"),
						Messages.get(HeroClass.class, "warrior_perk4"),
						Messages.get(HeroClass.class, "warrior_perk5"),
				};
		}
	}
	
	public boolean isUnlocked(){
		//always unlock on debug builds
		if (DeviceCompat.isDebug()) return true;
		
		switch (this){
			case WARRIOR: default:
				return true;
			case MAGE:
				return Badges.isUnlocked(Badges.Badge.UNLOCK_MAGE);
			case ROGUE:
				return Badges.isUnlocked(Badges.Badge.UNLOCK_ROGUE);
			case HUNTRESS:
				return Badges.isUnlocked(Badges.Badge.UNLOCK_HUNTRESS);
			case TYPE561:
			case TYPE561_OLD:
				return Badges.isUnlocked(Badges.Badge.UNLOCK_TYPE561);
			case GSH18:
				return Badges.isUnlocked(Badges.Badge.UNLOCK_GSH18);
			case HK416:
				//单局内使用任意一种手雷解锁
				return Badges.isUnlocked(Badges.Badge.UNLOCK_HK416);
			case Dandelion:
				//返程（完美结局）解锁
				return Badges.isUnlocked(Badges.Badge.HAPPY_END);
		}
	}
	
	public String unlockMsg() {
		switch (this){
			case WARRIOR: default:
				return "";
			case MAGE:
				return Messages.get(HeroClass.class, "mage_unlock");
			case ROGUE:
				return Messages.get(HeroClass.class, "rogue_unlock");
			case HUNTRESS:
				return Messages.get(HeroClass.class, "huntress_unlock");
			case TYPE561:
			case TYPE561_OLD:
				return Messages.get(HeroClass.class, "type561_unlock");
			case GSH18:
				return Messages.get(HeroClass.class, "gsh18_unlock");
			case HK416:
				return Messages.get(HeroClass.class, "hk416_unlock");
			case Dandelion:
				return Messages.get(HeroClass.class, "dandelion_unlock");
		}
	}
}
