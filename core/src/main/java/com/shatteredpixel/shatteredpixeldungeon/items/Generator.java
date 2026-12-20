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

package com.shatteredpixel.shatteredpixeldungeon.items;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.Dungeons;
import com.shatteredpixel.shatteredpixeldungeon.GirlsFrontlinePixelDungeon;
import com.shatteredpixel.shatteredpixeldungeon.SPDSettings;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.B2Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.B3Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.B4Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.ClothArmor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.HuntressArmor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.LeatherArmor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.MageArmor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.MailArmor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.PlateArmor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.RogueArmor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.ScaleArmor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.Type561Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.WarriorArmor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.X2Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.X3Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.X4Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.AlchemistsToolkit;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.Artifact;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.CapeOfThorns;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.ChaliceOfBlood;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.CloakOfShadows;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.DriedRose;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.EtherealChains;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.HornOfPlenty;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.LloydsBeacon;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.MasterThievesArmband;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.SandalsOfNature;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.TalismanOfForesight;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.TimekeepersHourglass;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.UnstableSpellbook;
import com.shatteredpixel.shatteredpixeldungeon.items.bombs.Bomb;
import com.shatteredpixel.shatteredpixeldungeon.items.food.Berry;
import com.shatteredpixel.shatteredpixeldungeon.items.food.Blandfruit;
import com.shatteredpixel.shatteredpixeldungeon.items.food.ChargrilledMeat;
import com.shatteredpixel.shatteredpixeldungeon.items.food.Food;
import com.shatteredpixel.shatteredpixeldungeon.items.food.FrozenCarpaccio;
import com.shatteredpixel.shatteredpixeldungeon.items.food.Maccol;
import com.shatteredpixel.shatteredpixeldungeon.items.food.MeatPie;
import com.shatteredpixel.shatteredpixeldungeon.items.food.MysteryMeat;
import com.shatteredpixel.shatteredpixeldungeon.items.food.Pasty;
import com.shatteredpixel.shatteredpixeldungeon.items.food.Choco;
import com.shatteredpixel.shatteredpixeldungeon.items.food.SaltyZongzi;
import com.shatteredpixel.shatteredpixeldungeon.items.food.SmallRation;
import com.shatteredpixel.shatteredpixeldungeon.items.food.StewedMeat;
import com.shatteredpixel.shatteredpixeldungeon.items.food.SugarZongzi;
import com.shatteredpixel.shatteredpixeldungeon.items.food.WholeCake;
import com.shatteredpixel.shatteredpixeldungeon.items.food.XMasSugar;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.Potion;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfExperience;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfFrost;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfHaste;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfHealing;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfInvisibility;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfLevitation;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfLiquidFlame;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfMindVision;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfParalyticGas;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfPurity;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfStrength;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfToxicGas;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.brews.Brew;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.elixirs.Elixir;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.exotic.ExoticPotion;
import com.shatteredpixel.shatteredpixeldungeon.items.quest.Pickaxe;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.Ring;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfAccuracy;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfEnergy;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfEvasion;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfForce;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfFuror;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfHaste;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfKing;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfMight;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfSharpshooting;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfTenacity;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfWealth;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.Scroll;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfIdentify;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfLullaby;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfMagicMapping;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfMirrorImage;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfRage;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfRecharging;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfRemoveCurse;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfRetribution;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfTeleportation;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfTerror;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfTransmutation;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfUpgrade;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.exotic.ExoticScroll;
import com.shatteredpixel.shatteredpixeldungeon.items.spells.Spell;
import com.shatteredpixel.shatteredpixeldungeon.items.stones.Runestone;
import com.shatteredpixel.shatteredpixeldungeon.items.stones.StoneOfAggression;
import com.shatteredpixel.shatteredpixeldungeon.items.stones.StoneOfAugmentation;
import com.shatteredpixel.shatteredpixeldungeon.items.stones.StoneOfBlast;
import com.shatteredpixel.shatteredpixeldungeon.items.stones.StoneOfBlink;
import com.shatteredpixel.shatteredpixeldungeon.items.stones.StoneOfClairvoyance;
import com.shatteredpixel.shatteredpixeldungeon.items.stones.StoneOfDeepSleep;
import com.shatteredpixel.shatteredpixeldungeon.items.stones.StoneOfDisarming;
import com.shatteredpixel.shatteredpixeldungeon.items.stones.StoneOfEnchantment;
import com.shatteredpixel.shatteredpixeldungeon.items.stones.StoneOfFear;
import com.shatteredpixel.shatteredpixeldungeon.items.stones.StoneOfFlock;
import com.shatteredpixel.shatteredpixeldungeon.items.stones.StoneOfIntuition;
import com.shatteredpixel.shatteredpixeldungeon.items.stones.StoneOfShock;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.TrinketCatalyst;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.Wand;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfBlastWave;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfCorrosion;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfCorruption;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfDisintegration;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfFireblast;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfFrost;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfLightning;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfLivingEarth;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfMagicMissile;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfPrismaticLight;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfRegrowth;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfTransfusion;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.ChaoticCenser;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.CrackedSpyglass;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.DimensionalSundial;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.ExoticCrystals;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.EyeOfNewt;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.FerretTuft;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.MimicTooth;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.MossyClump;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.ParchmentScrap;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.PetrifiedSeed;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.RatSkull;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.SaltCube;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.ShardOfOblivion;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.ThirteenLeafClover;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.TrapMechanism;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.VialOfBlood;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.Trinket;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.WondrousResin;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfWarding;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.AR.G36;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.AR.Hk416;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.BP.Mos;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.BP.SaigaPlate;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.DMR.AK47;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.DMR.Kar98;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.DMR.M16;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.DMR.M99;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.DMR.Sass;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.DMR.AN94;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.LR.Ump40;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.M4A1;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.MagesStaff;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.Cypros;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.Gun561;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.Gun562;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.HB.Kriss;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.LR.M1911;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.LR.GSH18;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.LR.Wa;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.Launcher.Gepard;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.Launcher.SRS;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.MG.Dp;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.MG.Mg42;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.MG.Negev;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.MeleeWeapon;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.SA.GROZA;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.SA.GUA91;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.SA.NagantRevolver;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.SA.Welrod;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.SG.ColtDefenderMK1;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.SG.FostechOrigin12;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.SG.Ks23;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.SG.Spas12;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.SG.Spas15;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.SG.Usas12;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.SG.Win97;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.SMG.M1a1;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.SMG.M9;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.SMG.P90;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.SMG.SAIGA;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.SMG.Ump45;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.SR.AWP;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.SR.M1903;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.SR.Ntw20;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.SR.MOSINNAGANT;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.SakuraBlade;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.Thunder;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.UG.C96;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.UG.Lar;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.UG.SR3;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.Bolas;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.Clipper;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.FishingSpear;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.ForceCube;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.HeavyBoomerang;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.Javelin;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.Kunai;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.MissileWeapon;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.Shuriken;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.ThrowingClub;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.ThrowingHammer;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.ThrowingKnife;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.ThrowingSpear;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.ThrowingStone;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.Tomahawk;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.Trident;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.darts.Dart;
import com.shatteredpixel.shatteredpixeldungeon.plants.Blindweed;
import com.shatteredpixel.shatteredpixeldungeon.plants.Dreamfoil;
import com.shatteredpixel.shatteredpixeldungeon.plants.Earthroot;
import com.shatteredpixel.shatteredpixeldungeon.plants.Fadeleaf;
import com.shatteredpixel.shatteredpixeldungeon.plants.Firebloom;
import com.shatteredpixel.shatteredpixeldungeon.plants.Icecap;
import com.shatteredpixel.shatteredpixeldungeon.plants.Plant;
import com.shatteredpixel.shatteredpixeldungeon.plants.Rotberry;
import com.shatteredpixel.shatteredpixeldungeon.plants.Sorrowmoss;
import com.shatteredpixel.shatteredpixeldungeon.plants.Starflower;
import com.shatteredpixel.shatteredpixeldungeon.plants.Stormvine;
import com.shatteredpixel.shatteredpixeldungeon.plants.Sungrass;
import com.shatteredpixel.shatteredpixeldungeon.plants.Swiftthistle;
import com.shatteredpixel.shatteredpixeldungeon.utils.Rng;
import com.watabou.utils.Bundle;
import com.watabou.utils.GameMath;
import com.watabou.utils.Random;
import com.watabou.utils.Reflection;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;

public class Generator {

	public enum Category {
		WEAPON	( 2, 2, MeleeWeapon.class),
		WEP_T1	( 0, 0, MeleeWeapon.class),
		WEP_T2	( 0, 0, MeleeWeapon.class),
		WEP_T3	( 0, 0, MeleeWeapon.class),
		WEP_T4	( 0, 0, MeleeWeapon.class),
		WEP_T5	( 0, 0, MeleeWeapon.class),

		//TODO W6
		WEP_T6	( 0, 0, MeleeWeapon.class),
		
		ARMOR	( 2, 1, Armor.class ),
		
		MISSILE ( 1, 2, MissileWeapon.class ),
		MIS_T1  ( 0, 0, MissileWeapon.class ),
		MIS_T2  ( 0, 0, MissileWeapon.class ),
		MIS_T3  ( 0, 0, MissileWeapon.class ),
		MIS_T4  ( 0, 0, MissileWeapon.class ),
		MIS_T5  ( 0, 0, MissileWeapon.class ),
		
		WAND	( 1, 1, Wand.class ),
		RING	( 1, 0, Ring.class ),
		ARTIFACT( 0, 1, Artifact.class),
		
		FOOD	( 0, 0, Food.class ),
		
		POTION	( 8, 8, Potion.class ),
		SEED	( 1, 1, Plant.Seed.class ),
		
		SCROLL	( 8, 8, Scroll.class ),
		STONE   ( 1, 1, Runestone.class),
		
		GOLD	( 10, 10,   Gold.class ),

		TRINKET ( 0, 0, Trinket.class );
		
		public Class<?>[] classes;

		//some item types use a deck-based system, where the probs decrement as items are picked
		// until they are all 0, and then they reset. Those generator classes should define
		// defaultProbs. If defaultProbs is null then a deck system isn't used.
		//Artifacts in particular don't reset, no duplicates!
		//probs 字段本身仅作为初始模板（static 块填充后不再修改），
		//每局实际使用的概率数组通过 probs()/setProbs() 路由到当前线程上下文
		public float[] probs;
		public float[] defaultProbs = null;

		//some item types have two decks and swap between them
		// this enforces more consistency while still allowing for better precision
		public float[] defaultProbs2 = null;
		//but in such cases we still need a reference to the full deck in case of non-deck generation
		public float[] defaultProbsTotal = null;

		public float[] probs(){
			return Generator.cur().catProbs[ordinal()];
		}

		public void setProbs(float[] p){
			Generator.cur().catProbs[ordinal()] = p;
		}

		//双牌堆类别本局是否使用第 2 套概率，同样按每局上下文路由
		public boolean using2ndProbs(){
			return Generator.cur().catUsing2ndProbs[ordinal()];
		}

		public void setUsing2ndProbs(boolean b){
			Generator.cur().catUsing2ndProbs[ordinal()] = b;
		}

		//牌堆系统（deck system）：每个使用牌堆的类别持有一个固定种子与已掉落次数，
		//使掉落结果与发生时机无关（无论是关卡生成还是随机掉落）。
		//与 probs 一样按每局上下文路由，避免查种线程污染主世界状态
		public long seed(){
			return Generator.cur().catSeeds[ordinal()];
		}

		public void setSeed(long s){
			Generator.cur().catSeeds[ordinal()] = s;
		}

		public int dropped(){
			return Generator.cur().catDropped[ordinal()];
		}

		public void setDropped(int d){
			Generator.cur().catDropped[ordinal()] = d;
		}

		//game has two decks of 35 items for overall category probs
		//one deck has a ring and extra armor, the other has an artifact and extra thrown weapon
		public float firstProb;
		public float secondProb;
		public Class<? extends Item> superClass;
		
		private Category( float firstProb, float secondProb, Class<? extends Item> superClass ) {
			this.firstProb = firstProb;
			this.secondProb = secondProb;
			this.superClass = superClass;
		}
		//some generator categories can have ordering within that category as well
		// note that sub category ordering doesn't need to always include items that belong
		// to that categories superclass, e.g. bombs are ordered within thrown weapons
		private static HashMap<Class, ArrayList<Class>> subOrderings = new HashMap<>();
		static {
			subOrderings.put(Trinket.class, new ArrayList<>(Arrays.asList(Trinket.class, TrinketCatalyst.class)));
			subOrderings.put(MissileWeapon.class, new ArrayList<>(Arrays.asList(MissileWeapon.class, Bomb.class)));
			subOrderings.put(Potion.class, new ArrayList<>(Arrays.asList(Waterskin.class, Potion.class, ExoticPotion.class, Brew.class, Elixir.class, LiquidMetal.class)));
			subOrderings.put(Scroll.class, new ArrayList<>(Arrays.asList(Scroll.class, ExoticScroll.class, Spell.class, ArcaneResin.class)));
		}

		//in case there are multiple matches, this will return the latest match
		public static int order( Item item ) {
			int catResult = -1, subResult = 0;
			for (int i=0; i < values().length; i++) {
				ArrayList<Class> subOrdering = subOrderings.get(values()[i].superClass);
				if (subOrdering != null){
					for (int j=0; j < subOrdering.size(); j++){
						if (subOrdering.get(j).isInstance(item)){
							catResult = i;
							subResult = j;
						}
					}
				} else {
					if (values()[i].superClass.isInstance(item)) {
						catResult = i;
						subResult = 0;
					}
				}
			}
			if (catResult != -1) return catResult*100 + subResult;

			//items without a category-defined order are sorted based on the spritesheet
			return Short.MAX_VALUE+item.image();
		}

		static {
			GOLD.classes = new Class<?>[]{
					Gold.class };
			GOLD.probs = new float[]{ 1 };
			
			POTION.classes = new Class<?>[]{
					PotionOfStrength.class, //2 drop every chapter, see Dungeon.posNeeded()
					PotionOfHealing.class,
					PotionOfMindVision.class,
					PotionOfFrost.class,
					PotionOfLiquidFlame.class,
					PotionOfToxicGas.class,
					PotionOfHaste.class,
					PotionOfInvisibility.class,
					PotionOfLevitation.class,
					PotionOfParalyticGas.class,
					PotionOfPurity.class,
					PotionOfExperience.class};
			POTION.defaultProbs  = new float[]{ 0, 3, 2, 1, 2, 1, 1, 1, 1, 1, 1, 1 };
			POTION.defaultProbs2 = new float[]{ 0, 3, 2, 2, 1, 2, 1, 1, 1, 1, 1, 0 };
			POTION.probs = POTION.defaultProbs.clone();
			
			SEED.classes = new Class<?>[]{
					Rotberry.Seed.class, //quest item
					Sungrass.Seed.class,
					Fadeleaf.Seed.class,
					Icecap.Seed.class,
					Firebloom.Seed.class,
					Sorrowmoss.Seed.class,
					Swiftthistle.Seed.class,
					Blindweed.Seed.class,
					Stormvine.Seed.class,
					Earthroot.Seed.class,
					Dreamfoil.Seed.class,
					Starflower.Seed.class};
			SEED.defaultProbs = new float[]{ -1, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 2 };
			SEED.probs = SEED.defaultProbs.clone();
			
			SCROLL.classes = new Class<?>[]{
					ScrollOfUpgrade.class, //3 drop every chapter, see Dungeon.souNeeded()
					ScrollOfIdentify.class,
					ScrollOfRemoveCurse.class,
					ScrollOfMirrorImage.class,
					ScrollOfRecharging.class,
					ScrollOfTeleportation.class,
					ScrollOfLullaby.class,
					ScrollOfMagicMapping.class,
					ScrollOfRage.class,
					ScrollOfRetribution.class,
					ScrollOfTerror.class,
					ScrollOfTransmutation.class
			};
			SCROLL.defaultProbs  = new float[]{ 0, 3, 2, 1, 2, 1, 1, 1, 1, 1, 1, 1 };
			SCROLL.defaultProbs2 = new float[]{ 0, 3, 2, 2, 1, 2, 1, 1, 1, 1, 1, 0 };
			SCROLL.probs = SCROLL.defaultProbs.clone();
			
			STONE.classes = new Class<?>[]{
					StoneOfEnchantment.class,   //1 is guaranteed to drop on floors 6-19
					StoneOfIntuition.class,     //1 additional stone is also dropped on floors 1-3
					StoneOfDisarming.class,
					StoneOfFlock.class,
					StoneOfShock.class,
					StoneOfBlink.class,
					StoneOfDeepSleep.class,
					StoneOfClairvoyance.class,
					StoneOfAggression.class,
					StoneOfBlast.class,
					StoneOfFear.class,
					StoneOfAugmentation.class  //1 is sold in each shop
			};
			STONE.defaultProbs = new float[]{ 0, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 0 };
			STONE.probs = STONE.defaultProbs.clone();

			WAND.classes = new Class<?>[]{
					WandOfMagicMissile.class,
					WandOfLightning.class,
					WandOfDisintegration.class,
					WandOfFireblast.class,
					WandOfCorrosion.class,
					WandOfBlastWave.class,
					WandOfLivingEarth.class,
					WandOfFrost.class,
					WandOfPrismaticLight.class,
					WandOfWarding.class,
					WandOfTransfusion.class,
					WandOfCorruption.class,
					WandOfRegrowth.class };
			WAND.probs = new float[]{ 4, 4, 4, 4, 4, 3, 3, 3, 3, 3, 3, 3, 3 };
			
			//see generator.randomWeapon
			WEAPON.classes = new Class<?>[]{};
			WEAPON.probs = new float[]{};
			
			WEP_T1.classes = new Class<?>[]{
					Gun561.class,
					Ump45.class,
					MagesStaff.class,
                    Welrod.class,
					M9.class,
					Dp.class,
					SR3.class,
                    Ump40.class,
					SRS.class,
					Thunder.class,
					GSH18.class,
					M4A1.class
			};
			WEP_T1.probs = new float[]{ -1, 1, -1, 1, 1, 1, 1, 1, 1, 0.5f, 0.75f, 1 };
			
			WEP_T2.classes = new Class<?>[]{
					M16.class,
					M1911.class,
					M1903.class,
					M1a1.class,
					G36.class,
					NagantRevolver.class,
					Cypros.class
			};
			WEP_T2.probs = new float[]{ 5, 4, 5, 4, 4, 4 ,-1 };
			
			WEP_T3.classes = new Class<?>[]{
					Ks23.class,
					Kar98.class,
					Negev.class,
					Mos.class,
					Kriss.class,
					Wa.class,
					C96.class,
					Gun562.class,
					MOSINNAGANT.class,
					Pickaxe.class
			};
			WEP_T3.probs = new float[]{ 6, 5, 5, 4, 4, 4, 2, -1 ,2 ,-1 };
			
			WEP_T4.classes = new Class<?>[]{
					Win97.class,
					Hk416.class,
					AWP.class,
					AK47.class,
					GUA91.class,
					Gepard.class,
					AN94.class,
					ColtDefenderMK1.class,
					Spas12.class
			};
			WEP_T4.probs = new float[]{ 6, 5, 5, 5, 4, 6 ,3, 0, 0 };
			
			WEP_T5.classes = new Class<?>[]{
					Sass.class,
					Lar.class,
					Usas12.class,
					M99.class,
					SakuraBlade.class,
					SaigaPlate.class,
					P90.class,
					Spas15.class,
					FostechOrigin12.class
			};
			//P90（索引6）默认权重0，机密商店解锁后由 refreshUnlockables() 放开；
			//新增四把霰弹枪权重0：保留在生成器/图鉴中，但不在地牢自然生成
			WEP_T5.probs = new float[]{ 6, 3, 5, 4, 6, 4, 0, 0, 0 };

			WEP_T6.classes = new Class<?>[]{
					SAIGA.class,
					Ntw20.class,
					Mg42.class,
					GROZA.class
			};
			WEP_T6.probs = new float[]{ 2, 3, 2, 2 };
			
			//see Generator.randomArmor
			ARMOR.classes = new Class<?>[]{
					ClothArmor.class,
					LeatherArmor.class,
					MailArmor.class,
					ScaleArmor.class,
					PlateArmor.class,

					WarriorArmor.class,
					MageArmor.class,
					RogueArmor.class,
					HuntressArmor.class,
					Type561Armor.class };
			ARMOR.probs = new float[]{ -1, 0, 0, 0, 0, -1, -1, -1, -1, -1 };
			
			//see Generator.randomMissile
			MISSILE.classes = new Class<?>[]{};
			MISSILE.probs = new float[]{};
			
			MIS_T1.classes = new Class<?>[]{
					ThrowingStone.class,
					ThrowingKnife.class,
					Dart.class
			};
			MIS_T1.probs = new float[]{ 6, 5, -1 };
			
			MIS_T2.classes = new Class<?>[]{
					FishingSpear.class,
					ThrowingClub.class,
					Shuriken.class,
					Clipper.class
			};
			MIS_T2.probs = new float[]{ 6, 5, 4, -1 };
			
			MIS_T3.classes = new Class<?>[]{
					ThrowingSpear.class,
					Kunai.class,
					Bolas.class
			};
			MIS_T3.probs = new float[]{ 6, 5, 4 };
			
			MIS_T4.classes = new Class<?>[]{
					Javelin.class,
					Tomahawk.class,
					HeavyBoomerang.class
			};
			MIS_T4.probs = new float[]{ 6, 5, 4 };
			
			MIS_T5.classes = new Class<?>[]{
					Trident.class,
					ThrowingHammer.class,
					ForceCube.class
			};
			MIS_T5.probs = new float[]{ 6, 5, 4 };
			
			FOOD.classes = new Class<?>[]{
					Food.class,
					Pasty.class,
					XMasSugar.class,
					Choco.class,
					MysteryMeat.class,
					ChargrilledMeat.class,
					StewedMeat.class,
					FrozenCarpaccio.class,
					Maccol.class,
					SmallRation.class,
					Berry.class,
					Blandfruit.class,
					MeatPie.class,
					SaltyZongzi.class,
					SugarZongzi.class,
					WholeCake.class
            };
            FOOD.defaultProbs = new float[]{ 4, HolidayDiff(Pasty.class), HolidayDiff(XMasSugar.class), -1, -1, -1, -1, -1, 0, -1, -1, 0, -1, 0, -1, -1};
			FOOD.probs = FOOD.defaultProbs.clone();
			
			RING.classes = new Class<?>[]{
					RingOfAccuracy.class,
					RingOfEvasion.class,
					RingOfForce.class,
					RingOfFuror.class,
					RingOfHaste.class,
					RingOfEnergy.class,
					RingOfKing.class,
					RingOfMight.class,
					RingOfSharpshooting.class,
					RingOfTenacity.class,
					RingOfWealth.class};
			RING.probs = new float[RING.classes.length];
			Arrays.fill(RING.probs, 1F);
			
			ARTIFACT.classes = new Class<?>[]{
					CapeOfThorns.class,
					ChaliceOfBlood.class,
					CloakOfShadows.class,
					HornOfPlenty.class,
					MasterThievesArmband.class,
					SandalsOfNature.class,
					TalismanOfForesight.class,
					TimekeepersHourglass.class,
					UnstableSpellbook.class,
					AlchemistsToolkit.class,
					DriedRose.class,
					LloydsBeacon.class,
					EtherealChains.class
			};
			ARTIFACT.defaultProbs = new float[]{ 1, 1, -1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1};
			ARTIFACT.probs = ARTIFACT.defaultProbs.clone();

			TRINKET.classes = new Class<?>[]{
					RatSkull.class,
					ParchmentScrap.class,
					PetrifiedSeed.class,
					ExoticCrystals.class,
					MossyClump.class,
					DimensionalSundial.class,
					ThirteenLeafClover.class,
					TrapMechanism.class,
					MimicTooth.class,
					WondrousResin.class,
					EyeOfNewt.class,
					SaltCube.class,
					VialOfBlood.class,
					ShardOfOblivion.class,
					ChaoticCenser.class,
					FerretTuft.class,
					CrackedSpyglass.class
			};
			TRINKET.defaultProbs = new float[]{ 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1 };
			TRINKET.probs = TRINKET.defaultProbs.clone();

			//双牌堆类别的完整牌堆 = 两套之和，供非牌堆生成路径（randomUsingDefaults）使用
			for (Category category : Category.values()){
				if (category.defaultProbs2 != null){
					category.defaultProbsTotal = new float[category.defaultProbs.length];
					for (int i = 0; i < category.defaultProbs.length; i++){
						category.defaultProbsTotal[i] = category.defaultProbs[i] + category.defaultProbs2[i];
					}
				}
			}

			for (Category category : Category.values())
				if (category.classes.length != category.probs.length)
					GirlsFrontlinePixelDungeon.reportException(new Exception(category.name() + "长度不匹配"));
		}
	}

	public static final class State {
		boolean usingFirstDeck;
		LinkedHashMap<Category, Float> categoryProbs;
		//类别权重的默认值（两套牌堆之和），不受当前牌堆消耗情况影响
		LinkedHashMap<Category, Float> defaultCatProbs;
		float[][] catProbs;
		long[] catSeeds;
		int[] catDropped;
		boolean[] catUsing2ndProbs;

		public State() {
			//从 Category 的静态模板克隆每局独立的生成概率数组
			categoryProbs = new LinkedHashMap<>();
			defaultCatProbs = new LinkedHashMap<>();
			Category[] cats = Category.values();
			catProbs = new float[cats.length][];
			catSeeds = new long[cats.length];
			catDropped = new int[cats.length];
			catUsing2ndProbs = new boolean[cats.length];
			for (Category cat : cats) {
				catProbs[cat.ordinal()] = (cat.probs != null) ? cat.probs.clone() : null;
				//构造时即填好默认权重：牌堆清空到下一次 random() 翻转之间的窗口内，
				//randomUsingDefaults() 仍能取到有效类别（否则 chances 返回 null 会 NPE）
				defaultCatProbs.put(cat, cat.firstProb + cat.secondProb);
			}
		}

		// === 本局生成状态的作用域访问器 ===
		// 与 Category 上的同名方法不同，这里只读写本实例，不经 Generator.cur()，
		// 因此实例方法内部不会误取到其他线程（查种 worker）的生成状态。
		private float[] probs(Category cat) {
			return catProbs[cat.ordinal()];
		}

		private void setProbs(Category cat, float[] p) {
			catProbs[cat.ordinal()] = p;
		}

		private boolean using2ndProbs(Category cat) {
			return catUsing2ndProbs[cat.ordinal()];
		}

		private void setUsing2ndProbs(Category cat, boolean b) {
			catUsing2ndProbs[cat.ordinal()] = b;
		}

		private long seed(Category cat) {
			return catSeeds[cat.ordinal()];
		}

		private void setSeed(Category cat, long s) {
			catSeeds[cat.ordinal()] = s;
		}

		private int dropped(Category cat) {
			return catDropped[cat.ordinal()];
		}

		private void setDropped(Category cat, int d) {
			catDropped[cat.ordinal()] = d;
		}

		public void fullReset() {
			usingFirstDeck = Random.Int(2) == 0;
			generalReset();
			for (Category cat : Category.values()) {
				//双牌堆类别随机选择本局起始牌堆（随后的 reset 会切换到另一套）
				setUsing2ndProbs(cat, cat.defaultProbs2 != null && Random.Int(2) == 0);
				reset(cat);
				//牌堆系统：为每个使用牌堆的类别生成固定种子并清零已掉落次数
				if (cat.defaultProbs != null) {
					setSeed(cat, Random.Long());
					setDropped(cat, 0);
				}
			}
			//同步机密商店永久解锁状态（如 P90 生成池）
			refreshUnlockables();
		}

		public void generalReset() {
			for (Category cat : Category.values()) {
				categoryProbs.put(cat, usingFirstDeck ? cat.firstProb : cat.secondProb);
				defaultCatProbs.put(cat, cat.firstProb + cat.secondProb);
			}
		}

		public void reset(Category cat) {
			if (cat.defaultProbs != null) {
				//双牌堆类别在补充牌堆时切换到另一套概率
				if (cat.defaultProbs2 != null) {
					setUsing2ndProbs(cat, !using2ndProbs(cat));
					setProbs(cat, using2ndProbs(cat) ? cat.defaultProbs2.clone() : cat.defaultProbs.clone());
				} else {
					setProbs(cat, cat.defaultProbs.clone());
				}
			}
		}

		//撤销此物品造成的掉落概率变更
		//相当于把这张牌洗回牌堆，但不保留顺序！
		public void undoDrop(Item item) {
			undoDrop(item.getClass());
		}

		public void undoDrop(Class cls) {
			for (Category cat : Category.values()) {
				if (cls.isAssignableFrom(cat.superClass)) {
					if (cat.defaultProbs == null) continue;
					for (int i = 0; i < cat.classes.length; i++) {
						if (cls == cat.classes[i]) {
							probs(cat)[i]++;
						}
					}
				}
			}
		}

		public Item random(int floorSet) {
			Category cat = Random.chances(categoryProbs);
			if (cat == null) {
				usingFirstDeck = !usingFirstDeck;
				generalReset();
				cat = Random.chances(categoryProbs);
			}
			categoryProbs.put(cat, categoryProbs.get(cat) - 1);

			//种子主要来源于草丛而非关卡生成，故统一使用默认概率，
			//让少数由关卡生成产出的种子与其他来源保持一致
			if (cat == Category.SEED) {
				return randomUsingDefaults(cat, floorSet);
			}
			return random(cat, floorSet);
		}

		public Item random(Category cat, int floorSet) {
			switch (cat) {
				case ARMOR:
					return randomArmor(floorSet);
				case WEAPON:
					return randomWeapon(floorSet);
				case MISSILE:
					return randomMissile(floorSet);
				case ARTIFACT:
					return randomArtifact();
				default:
					//牌堆系统：以固定种子重放已掉落次数，使掉落结果与发生时机无关
					boolean decked = cat.defaultProbs != null;
					int i;
					try (Rng.Scope s = decked ? Rng.substream(seed(cat), dropped(cat)) : null) {
						i = Random.chances(probs(cat));
						if (i == -1) {
							reset(cat);
							i = Random.chances(probs(cat));
						}
					}
					if (decked) setDropped(cat, dropped(cat) + 1);

					if (cat.defaultProbs != null) probs(cat)[i]--;
					Class<?> itemCls = cat.classes[i];

					//异晶簇饰品：概率将普通药剂/卷轴转化为异域版本（实现见 ExoticCrystals）
					if (ExoticPotion.regToExo.containsKey(itemCls)) {
						if (Random.Float() < ExoticCrystals.consumableExoticChance()) {
							itemCls = ExoticPotion.regToExo.get(itemCls);
						}
					} else if (ExoticScroll.regToExo.containsKey(itemCls)) {
						if (Random.Float() < ExoticCrystals.consumableExoticChance()) {
							itemCls = ExoticScroll.regToExo.get(itemCls);
						}
					}

					return ((Item) Reflection.newInstance(itemCls)).random();
			}
		}

		public Item randomUsingDefaults(int floorSet) {
			//用独立的默认权重选类别：既不受牌堆剩余量影响，也不会在牌堆耗尽窗口内取到 null
			return randomUsingDefaults(Random.chances(defaultCatProbs), floorSet);
		}

		//overrides any deck systems and always uses default probs
		public Item randomUsingDefaults(Category cat, int floorSet) {
			if (cat == Category.WEAPON) {
				return randomWeapon(floorSet);
			} else if (cat == Category.MISSILE) {
				return randomMissile(floorSet);
			} else if (cat.defaultProbs == null || cat == Category.ARTIFACT) {
				return random(cat, floorSet); //currently covers weapons/armor/missiles
			} else if (cat.defaultProbsTotal != null) {
				//双牌堆类别使用完整牌堆（两套之和），不受当前使用哪套的影响
				return ((Item) Reflection.newInstance(cat.classes[Random.chances(cat.defaultProbsTotal)])).random();
			} else {
				Class<?> itemCls = cat.classes[Random.chances(cat.defaultProbs)];

				//异晶簇饰品：概率将普通药剂/卷轴转化为异域版本（实现见 ExoticCrystals）
				if (ExoticPotion.regToExo.containsKey(itemCls)) {
					if (Random.Float() < ExoticCrystals.consumableExoticChance()) {
						itemCls = ExoticPotion.regToExo.get(itemCls);
					}
				} else if (ExoticScroll.regToExo.containsKey(itemCls)) {
					if (Random.Float() < ExoticCrystals.consumableExoticChance()) {
						itemCls = ExoticScroll.regToExo.get(itemCls);
					}
				}

				return ((Item) Reflection.newInstance(itemCls)).random();
			}
		}

		public Item random(Class<? extends Item> cl) {
			return Reflection.newInstance(cl).random();
		}

		public Armor randomArmor(int floorSet) {
			floorSet = (int)GameMath.gate(0, floorSet, floorSetTierProbs.length-1);

			//按楼层档位抽取护甲阶级（索引 0=T1 ... 4=T5）
			int tierIdx = Random.chances(floorSetTierProbs[floorSet]);
			Class<?> armorCls = Category.ARMOR.classes[tierIdx];

			//X系列外骨骼与B系列防弹插板：解锁后共用 100% 替换预算，各自按仓库设置的 25% 档位分配。
			//随机数取自全局种子流，保证同一 seed 下替换结果可复现。
			if (tierIdx >= 1 && tierIdx <= 3){
				int exoSteps = SPDSettings.exoArmorUnlocked() ? SPDSettings.exoSpawnSteps() : 0;
				int bulletproofSteps = SPDSettings.bulletproofUnlocked() ? SPDSettings.bulletproofSpawnSteps() : 0;
				if (exoSteps + bulletproofSteps > 0){
					if (bulletproofSteps == 0){
						//仅X启用时沿用旧版随机消耗，保证已有种子的替换结果不变
						if (exoSteps >= 4 || (exoSteps == 2 ? Random.Int(2) == 0 : Random.Int(4) < exoSteps)){
							armorCls = EXO_ARMOR_BY_TIER[tierIdx - 1];
						}
					} else if (exoSteps == 0){
						if (bulletproofSteps >= 4
								|| (bulletproofSteps == 2 ? Random.Int(2) == 0 : Random.Int(4) < bulletproofSteps)){
							armorCls = BULLETPROOF_ARMOR_BY_TIER[tierIdx - 1];
						}
					} else {
						//两者都启用：一次判定同时决定替换与否以及由谁替换
						int roll = Random.Int(4);
						if (roll < exoSteps){
							armorCls = EXO_ARMOR_BY_TIER[tierIdx - 1];
						} else if (roll < exoSteps + bulletproofSteps){
							armorCls = BULLETPROOF_ARMOR_BY_TIER[tierIdx - 1];
						}
					}
				}
			}

			Armor a = (Armor)Reflection.newInstance(armorCls);
			a.random();
			return a;
		}

		public MeleeWeapon randomWeapon(int floorSet) {
			floorSet = (int)GameMath.gate(0, floorSet, WeaponTierProbs.length-1);

			Category c = wepTiers[Random.chances(WeaponTierProbs[floorSet])];
			MeleeWeapon w = (MeleeWeapon)Reflection.newInstance(c.classes[Random.chances(probs(c))]);
			w.random();
			return w;
		}

		public MissileWeapon randomMissile(int floorSet) {
			floorSet = (int)GameMath.gate(0, floorSet, floorSetTierProbs.length-1);

			Category c = misTiers[Random.chances(floorSetTierProbs[floorSet])];
			MissileWeapon w = (MissileWeapon)Reflection.newInstance(c.classes[Random.chances(probs(c))]);
			w.random();
			return w;
		}
		
		public Item randomArtifact() {
			Category cat = Category.ARTIFACT;
			float[] p = probs(cat);
			int i, j;
			try (Rng.Scope s = Rng.substream(seed(cat), dropped(cat))) {
				i = Random.chances(p);
				j = Random.chances(p);
			}
			Item item;

			//if no artifacts are left, fall back to a random ring (never returns null)
			if (i != -1) {
				//抽中 LloydsBeacon 视为重抽：落点改用 j，且 LB 权重保留（仅连续抽中或垫底时才会真正产出）
				int pick = (cat.classes[i] == LloydsBeacon.class) ? j : i;
				item = (Item) Reflection.newInstance(cat.classes[pick]);
				p[pick] = 0;

				item.random(); //契约：Artifact.random() 恰好从父流消耗 1 次 Float（见 Artifact#random 处注释）
			} else {
				//等效令artifact侧与ring侧使用同一随机数生成。
				try (Rng.Scope s = Rng.substream(seed(cat), dropped(cat))) {
					Category ringCat = Category.RING;
					Class<?> ringCls = ringCat.classes[Random.chances(probs(ringCat))];
					item = (Item) Reflection.newInstance(ringCls);
					item.random();
					//artifact消耗1次，ring消耗两次，所以将ring的消耗停留在子随机流。
				}
				Random.Float(); //补上artifact侧的item.random()消耗的那 1 次
			}
			setDropped(cat, dropped(cat) + 1);
			return item;
		}

		public boolean removeArtifact(Class<? extends Artifact> artifact) {
			Category cat = Category.ARTIFACT;
			for (int i = 0; i < cat.classes.length; i++) {
				if (cat.classes[i].equals(artifact) && probs(cat)[i] > 0) {
					probs(cat)[i] = 0;
					return true;
				}
			}
			return false;
		}

		public void refreshUnlockables() {
			//需同时在机密商店永久解锁并在0层储存仓库开启生成开关
			probs(Category.WEP_T5)[P90_INDEX] = (SPDSettings.p90Unlocked() && SPDSettings.p90Spawn()) ? P90_UNLOCKED_PROB : 0;
		}

		private void storeInBundle(Bundle bundle) {
			bundle.put(FIRST_DECK, usingFirstDeck);

			Float[] genProbs = categoryProbs.values().toArray(new Float[0]);
			float[] storeProbs = new float[genProbs.length];
			for (int i = 0; i < storeProbs.length; i++){
				storeProbs[i] = genProbs[i];
			}
			bundle.put( GENERAL_PROBS, storeProbs);

			for (Category cat : Category.values()){
				if (cat.defaultProbs == null) continue;
				float[] curProbs = probs(cat);
				//双牌堆类别总是入档概率数组，确保与 _using_probs2 成对还原
				boolean needsStore = cat.defaultProbs2 != null;
				for (int i = 0; i < curProbs.length; i++){
					if (curProbs[i] != cat.defaultProbs[i]){
						needsStore = true;
						break;
					}
				}

				if (needsStore){
					bundle.put(cat.name().toLowerCase() + CATEGORY_PROBS, curProbs);
				}

				//双牌堆类别本局使用的牌堆选择
				if (cat.defaultProbs2 != null){
					bundle.put(cat.name().toLowerCase() + CATEGORY_USING_PROBS2, using2ndProbs(cat));
				}

				//牌堆系统的固定种子与已掉落次数
				if (cat.defaultProbs != null){
					bundle.put(cat.name().toLowerCase() + CATEGORY_SEED, seed(cat));
					bundle.put(cat.name().toLowerCase() + CATEGORY_DROPPED, dropped(cat));
				}
			}
		}

		private void restoreFromBundle(Bundle bundle) {
			fullReset();

			usingFirstDeck = bundle.getBoolean(FIRST_DECK);

			if (bundle.contains(GENERAL_PROBS)){
				float[] probs = bundle.getFloatArray(GENERAL_PROBS);
				for (int i = 0; i < probs.length; i++){
					categoryProbs.put(Category.values()[i], probs[i]);
				}
			}

			for (Category cat : Category.values()){
				String catName = cat.name().toLowerCase();
				if (bundle.contains(catName + CATEGORY_PROBS)){
					float[] probs = bundle.getFloatArray(catName + CATEGORY_PROBS);
					if (cat.defaultProbs != null && probs.length == cat.defaultProbs.length){
						catProbs[cat.ordinal()] = probs;
					}
				}
				//双牌堆类别的牌堆选择（旧存档无此字段时回退到第 1 套）
				if (cat.defaultProbs2 != null){
					boolean using2nd = bundle.contains(catName + CATEGORY_USING_PROBS2)
							&& bundle.getBoolean(catName + CATEGORY_USING_PROBS2);
					catUsing2ndProbs[cat.ordinal()] = using2nd;
				}
				//牌堆系统的固定种子与已掉落次数（独立判断，概率数组不一定与其同时入档）
				if (cat.defaultProbs != null){
					if (bundle.contains(catName + CATEGORY_SEED)){
						catSeeds[cat.ordinal()] = bundle.getLong(catName + CATEGORY_SEED);
						catDropped[cat.ordinal()] = bundle.getInt(catName + CATEGORY_DROPPED);
					} else {
						//旧存档没有牌堆种子：与 fullReset 一致，补一枚种子并清零已掉落次数
						setSeed(cat, Random.Long());
						setDropped(cat, 0);
					}
				}
			}
		}
	}

	private static State cur() {
		return Dungeons.cur().generator;
	}

    public static int HolidayDiff(Class<?> food){
        if(food == Food.SummonPasty().getClass())
            return 1;
        else return -1;
    }

	private static final float[][] WeaponTierProbs = new float[][]{
			{0, 63, 20, 12,  2,  3},
			{0, 25, 54, 14,  6,  1},
			{0, 10, 35, 43,  7,  2},
			{0,  5, 30, 33, 27,  5},
			{0,  0,  8, 35, 30, 35},
			{0,  0,  8, 20, 40, 10}
	};

	//T2-T4 对应的 X 系列外骨骼（供 randomArmor 替换使用）
	private static final Class<?>[] EXO_ARMOR_BY_TIER = new Class<?>[]{
			X2Armor.class, X3Armor.class, X4Armor.class
	};

	//T2-T4 对应的 B 系列防弹插板（与 X 系列共用 100% 替换预算）
	private static final Class<?>[] BULLETPROOF_ARMOR_BY_TIER = new Class<?>[]{
			B2Armor.class, B3Armor.class, B4Armor.class
	};

	private static final float[][] floorSetTierProbs = new float[][] {
			{0, 75, 20,  4,  1},
			{0, 25, 50, 20,  5},
			{0,  0, 40, 50, 10},
			{0,  0, 20, 40, 40},
			{0,  0,  0, 20, 80}
	};

	public static void fullReset() {
		cur().fullReset();
	}

	public static void generalReset(){
		cur().generalReset();
	}

	public static void reset(Category cat){
		cur().reset(cat);
	}

	//撤销此物品造成的掉落概率变更
	//相当于把这张牌洗回牌堆，但不保留顺序！
	public static void undoDrop(Item item){
		cur().undoDrop(item);
	}

	public static void undoDrop(Class cls){
		cur().undoDrop(cls);
	}

	
	public static Item random() {
		return cur().random(Dungeon.depth() / 5);
	}
	
	public static Item random( Category cat ) {
		return cur().random(cat, Dungeon.depth() / 5);
	}
    public static Item randomUsingDefaults() {
        return cur().randomUsingDefaults(Dungeon.depth() / 5);
    }

    //overrides any deck systems and always uses default probs
	public static Item randomUsingDefaults( Category cat ){
        return cur().randomUsingDefaults(cat, Dungeon.depth() / 5);
	}
	
	public static Item random( Class<? extends Item> cl ) {
		return cur().random(cl);
	}

	public static Armor randomArmor(){
		return cur().randomArmor(Dungeon.depth() / 5);
	}
	
	public static Armor randomArmor(int floorSet) {
		return cur().randomArmor(floorSet);
	}

	public static final Category[] wepTiers = new Category[]{
			Category.WEP_T1,
			Category.WEP_T2,
			Category.WEP_T3,
			Category.WEP_T4,
			Category.WEP_T5,
			Category.WEP_T6
	};

	//机密商店永久解锁项：P90 位于 WEP_T5.classes 索引6，解锁后恢复此生成权重
	private static final int P90_INDEX = 6;
	private static final float P90_UNLOCKED_PROB = 5;

	/**
	 * 依据 SPDSettings 中的永久解锁状态刷新受机密商店控制的生成池权重。
	 * 在每次开局/读档（{@link #fullReset()}）及商店购买解锁后调用。
	 * 所有武器生成路径（randomWeapon、random(Category)、幽灵奖励、嬗变卷轴、商店）
	 * 都读取 WEP_T5.probs，故只需在此一处放开/屏蔽 P90。
	 */
	public static void refreshUnlockables() {
		cur().refreshUnlockables();
	}

	public static MeleeWeapon randomWeapon(){
		return cur().randomWeapon(Dungeon.depth() / 5);
	}
	
	public static MeleeWeapon randomWeapon(int floorSet) {
		return cur().randomWeapon(floorSet);
	}
	
	public static final Category[] misTiers = new Category[]{
			Category.MIS_T1,
			Category.MIS_T2,
			Category.MIS_T3,
			Category.MIS_T4,
			Category.MIS_T5
	};
	
	public static MissileWeapon randomMissile(){
		return cur().randomMissile(Dungeon.depth() / 5);
	}
	
	public static MissileWeapon randomMissile(int floorSet) {
		return cur().randomMissile(floorSet);
	}

	//enforces uniqueness of artifacts throughout a run.
	public static Item randomArtifact() {
		return cur().randomArtifact();
	}

	public static boolean removeArtifact(Class<?extends Artifact> artifact) {
		return cur().removeArtifact(artifact);
	}

	private static final String FIRST_DECK = "first_deck";
	private static final String GENERAL_PROBS = "general_probs";
	private static final String CATEGORY_PROBS = "_probs";
	private static final String CATEGORY_USING_PROBS2 = "_using_probs2";
	private static final String CATEGORY_SEED = "_seed";
	private static final String CATEGORY_DROPPED = "_dropped";
	
	public static void store(Bundle bundle) {
		Dungeons.MAIN().generator.storeInBundle(bundle);
	}

	public static void restore(Bundle bundle) {
		Dungeons.MAIN().generator.restoreFromBundle(bundle);
	}
}
