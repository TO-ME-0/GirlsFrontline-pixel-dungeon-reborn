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

package com.shatteredpixel.shatteredpixeldungeon.items.scrolls;

import com.shatteredpixel.shatteredpixeldungeon.Challenges;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.effects.Speck;
import com.shatteredpixel.shatteredpixeldungeon.effects.Transmuting;
import com.shatteredpixel.shatteredpixeldungeon.items.EquipableItem;
import com.shatteredpixel.shatteredpixeldungeon.items.Generator;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.B1Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.B2Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.B3Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.B4Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.ClothArmor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.LeatherArmor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.MailArmor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.ScaleArmor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.X1Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.X2Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.X3Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.X4Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.XArmor;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.Artifact;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.AlchemicalCatalyst;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.Potion;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.brews.Brew;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.elixirs.Elixir;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.exotic.ExoticPotion;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.Ring;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.exotic.ExoticScroll;
import com.shatteredpixel.shatteredpixeldungeon.items.stones.Runestone;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.Trinket;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.Wand;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Weapon;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.MagesStaff;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.MeleeWeapon;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.MissileWeapon;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.darts.Dart;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.darts.TippedDart;
import com.shatteredpixel.shatteredpixeldungeon.journal.Catalog;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.plants.Plant;
import com.shatteredpixel.shatteredpixeldungeon.plants.Rotberry;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.watabou.utils.GameMath;
import com.watabou.utils.Random;
import com.watabou.utils.Reflection;

public class ScrollOfTransmutation extends InventoryScroll {
	
	{
		icon = ItemSpriteSheet.Icons.SCROLL_TRANSMUTE;
		
        mulOnTalentUsed = 2F;
		bones = true;
	}

	@Override
	protected boolean usableOnItem(Item item) {
		if(item instanceof MeleeWeapon)
            return true;
        else if (item instanceof MissileWeapon)
            return item.getClass() != Dart.class;
        else if (item instanceof Potion)
            return !(item instanceof Elixir || item instanceof Brew || item instanceof AlchemicalCatalyst);
        else if (item instanceof Scroll)
            return item != this || item.quantity() > 1 || identifiedByUse;
        else if(item instanceof Ring)
            return true;
        else if(item instanceof Wand)
            return true;
        else if(item instanceof Plant.Seed)
            return item.getClass() != Rotberry.Seed.class;
        else if(item instanceof Runestone)
            return true;
        else if(item instanceof Artifact)
            return true;
        else if(item instanceof Trinket)
            return true;
        else if (item instanceof Armor)
            return transmutableArmor((Armor)item);
        else
            return false;
	}
	
	@Override
	protected void onItemSelected(Item item) {
		
		Item result = changeItem(item);
		
		if (result == null){
			//This shouldn't ever trigger
			GLog.n( Messages.get(this, "nothing") );
			collect( curUser.belongings.backpack );
		} else {
			if (result != item) {
				int slot = Dungeon.quickslot.getSlot(item);
				if (item.isEquipped(Dungeon.hero())) {
					item.cursed = false; //to allow it to be unequipped
					((EquipableItem) item).doUnequip(Dungeon.hero(), false);
					((EquipableItem) result).doEquip(Dungeon.hero());
				} else {
					item.detach(Dungeon.hero().belongings.backpack);
					if (!result.collect()) {
						Dungeon.level.drop(result, curUser.pos).sprite.drop();
					} else if (Dungeon.hero().belongings.getSimilar(result) != null){
						result = Dungeon.hero().belongings.getSimilar(result);
					}
				}
				if (slot != -1
						&& result.defaultAction != null
						&& !Dungeon.quickslot.isNonePlaceholder(slot)
						&& Dungeon.hero().belongings.contains(result)){
					Dungeon.quickslot.setSlot(slot, result);
				}
			}
			if (result.isIdentified()){
				Catalog.setSeen(result.getClass());
			}
			result.Tracker(Dungeon.hero());
			Transmuting.show(curUser, item, result);
			curUser.sprite.emitter().start(Speck.factory(Speck.CHANGE), 0.2f, 10);
			GLog.p( Messages.get(this, "morph") );
		}
		
	}

	public static Item changeItem( Item item ){
		if (item instanceof MagesStaff) {
			return changeStaff((MagesStaff) item);
		}else if (item instanceof TippedDart){
			return changeTippeDart( (TippedDart)item );
		} else if (item instanceof MeleeWeapon || item instanceof MissileWeapon) {
			return changeWeapon( (Weapon)item );
		} else if (item instanceof Scroll) {
			return changeScroll( (Scroll)item );
		} else if (item instanceof Potion) {
			return changePotion( (Potion)item );
		} else if (item instanceof Ring) {
			return changeRing( (Ring)item );
		} else if (item instanceof Wand) {
			return changeWand( (Wand)item );
		} else if (item instanceof Plant.Seed) {
			return changeSeed((Plant.Seed) item);
		} else if (item instanceof Runestone) {
			return changeStone((Runestone) item);
		} else if (item instanceof Artifact) {
			return changeArtifact( (Artifact)item );
		} else if (item instanceof Trinket) {
			return changeTrinket( (Trinket)item );
		} else if (item instanceof Armor) {
			return changeArmor( (Armor)item );
		} else {
			return null;
		}
	}

	//护甲嬗变为固定链路：X1-X4 → B1-B4 → T1-T4；T1-T4 为链路终点，不再嬗变
	private static final Class<? extends Armor>[] NORMAL_ARMOR_TIERS = new Class[]{
			ClothArmor.class, LeatherArmor.class, MailArmor.class, ScaleArmor.class };
	private static final Class<? extends Armor>[] BULLETPROOF_ARMOR_TIERS = new Class[]{
			B1Armor.class, B2Armor.class, B3Armor.class, B4Armor.class };
	private static final Class<? extends Armor>[] EXO_ARMOR_TIERS = new Class[]{
			X1Armor.class, X2Armor.class, X3Armor.class, X4Armor.class };

	//带破碎纹章或复合了外骨骼的护甲必须先处理掉，避免纹章/内层护甲数据丢失；
	//B系列加入嬗变池，且嬗变不要求先在商店解锁
	private static boolean transmutableArmor( Armor a ){
		if (a.checkSeal() != null || a.inside != null) return false;
		for (Class<? extends Armor> c : BULLETPROOF_ARMOR_TIERS) {
			if (a.getClass() == c) return true;
		}
		for (Class<? extends Armor> c : EXO_ARMOR_TIERS) {
			if (a.getClass() == c) return true;
		}
		return false;
	}

	private static Armor changeArmor( Armor a ){
		if (!transmutableArmor(a)) return null;

		int tier = GameMath.gate( 1, a.tier(), 4 );
		//X → B，B → T，固定同阶一一对应
		Class<? extends Armor> target = (a instanceof XArmor)
				? BULLETPROOF_ARMOR_TIERS[tier - 1]
				: NORMAL_ARMOR_TIERS[tier - 1];

		Armor n = (Armor)Reflection.newInstance( target );
		n.clone( a );
		return n;
	}
	
	public static MagesStaff changeStaff( MagesStaff staff ){
		Class<?extends Wand> wandClass = staff.wandClass();
		Wand n = (Wand) Generator.random(Generator.Category.WAND);
		if (wandClass != null)
			while (Challenges.isItemBlocked(n) || n.getClass() == wandClass)
				n = (Wand) Generator.random(Generator.Category.WAND);
		n.level(0);
		n.identify();
		staff.imbueWand(n, null);
		//已检查了此方法体，owner为null时，旧wand为null也无所谓，注入新wand前的代码都直接被跳过，然后给旧wand赋值null
		
		return staff;
	}

	private static TippedDart changeTippeDart( TippedDart dart ){
		TippedDart n;
		do {
			n = TippedDart.randomTipped(1);
		} while (n.getClass() == dart.getClass());

		return n;
	}
	
	private static Weapon changeWeapon( Weapon w ) {
		
		Weapon n;
		Generator.Category c;
		if (w instanceof MeleeWeapon) {
			c = Generator.wepTiers[(int) (GameMath.gate(1, w.tier, 6) - 1)];
		} else {
			c = Generator.misTiers[(int) (GameMath.gate(1, w.tier, 6) - 1)];
		}
		
		do {
			n = (Weapon) Reflection.newInstance(c.classes[Random.chances(c.probs())]);
		} while (Challenges.isItemBlocked(n) || n.getClass() == w.getClass());

		n.clone(w);
		
		return n;
		
	}
	
	private static Ring changeRing( Ring r ) {
		Ring n;
		do {
			n = (Ring)Generator.random( Generator.Category.RING );
		} while (Challenges.isItemBlocked(n) || n.getClass() == r.getClass());

		n.clone(r);
		
		return n;
	}
	
	private static Artifact changeArtifact( Artifact a ) {
		Item item = Generator.randomArtifact();
		//目前正在考虑神器生成完毕后嬗变的影响，倘若打算补ring则直接返回ring，目前暂且返回null收回神器。
		Artifact n = item instanceof Artifact ? (Artifact)item : null;
		
		if (n != null && !Challenges.isItemBlocked(n)){
			n.cursedKnown = a.cursedKnown;
			n.cursed = a.cursed;
			n.levelKnown = a.levelKnown;
			n.transferUpgrade(a.visiblyUpgraded());
			return n;
		}
		
		return null;
	}
	
	private static Wand changeWand( Wand w ) {
		
		Wand n;
		do {
			n = (Wand)Generator.random( Generator.Category.WAND );
		} while ( Challenges.isItemBlocked(n) || n.getClass() == w.getClass());
		
		n.level( 0 );
		int level = w.trueLevel();
		n.upgrade( level );

		n.levelKnown = w.levelKnown;
		n.curChargeKnown = w.curChargeKnown;
		n.cursedKnown = w.cursedKnown;
		n.cursed = w.cursed;
		n.curseInfusionBonus = w.curseInfusionBonus;
		n.resinBonus = w.resinBonus;

		n.curCharges =  w.curCharges;
		n.updateLevel();
		
		return n;
	}
	
	private static Trinket changeTrinket( Trinket t ){
		Trinket n;
		do {
			n = (Trinket)Generator.random(Generator.Category.TRINKET);
		} while ( Challenges.isItemBlocked(n) || n.getClass() == t.getClass());

		n.level(t.trueLevel());
		n.levelKnown = t.levelKnown;
		n.cursedKnown = t.cursedKnown;
		n.cursed = t.cursed;

		return n;
	}

	private static Plant.Seed changeSeed( Plant.Seed s ) {
		
		Plant.Seed n;
		
		do {
			n = (Plant.Seed)Generator.random( Generator.Category.SEED );
		} while (n.getClass() == s.getClass());
		
		return n;
	}
	
	private static Runestone changeStone( Runestone r ) {
		
		Runestone n;
		
		do {
			n = (Runestone) Generator.random( Generator.Category.STONE );
		} while (n.getClass() == r.getClass());
		
		return n;
	}
	
	private static Scroll changeScroll( Scroll s ) {
		if (s instanceof ExoticScroll) {
			return Reflection.newInstance(ExoticScroll.exoToReg.get(s.getClass()));
		} else {
			return Reflection.newInstance(ExoticScroll.regToExo.get(s.getClass()));
		}
	}
	
	private static Potion changePotion( Potion p ) {
		if	(p instanceof ExoticPotion) {
			return Reflection.newInstance(ExoticPotion.exoToReg.get(p.getClass()));
		} else {
			return Reflection.newInstance(ExoticPotion.regToExo.get(p.getClass()));
		}
	}
	
	@Override
	public int value() {
		return isKnown() ? 50 * quantity : super.value();
	}

	@Override
	public int energyVal() {
		return isKnown() ? 8 * quantity : super.energyVal();
	}
}
