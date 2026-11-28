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

import com.shatteredpixel.shatteredpixeldungeon.Badges;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.GamesInProgress;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.EquipmentBuff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.ItemBuff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.LostInventory;
import com.shatteredpixel.shatteredpixeldungeon.items.EquipableItem;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.KindOfWeapon;
import com.shatteredpixel.shatteredpixeldungeon.items.KindofMisc;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.Artifact;
import com.shatteredpixel.shatteredpixeldungeon.items.bags.Bag;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.Ring;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfRemoveCurse;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.ShardOfOblivion;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.Wand;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Weapon;
import com.shatteredpixel.shatteredpixeldungeon.journal.Notes;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.watabou.utils.Bundle;
import com.watabou.utils.Random;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class Belongings implements Iterable<Item> {

	private final Hero owner;

	public static class Backpack extends Bag {
		public int capacity(){
			int cap = super.capacity();
			for (Item item : items)
				if (item instanceof Bag)
					cap++;

			return cap;
		}
	}

	public Backpack backpack;
	
	public Belongings( Hero owner ) {
		this.owner = owner;
		
		backpack = new Backpack();
		backpack.owner = owner;
	}

	public KindOfWeapon weapon = null;
	public Armor armor = null;
	public Artifact artifact = null;
	public KindofMisc misc = null;
	public Ring ring = null;

	//used when thrown weapons temporary become the current weapon
	public KindOfWeapon thrownWeapon = null;

	//*** these accessor methods are so that worn items can be affected by various effects/debuffs
	// we still want to access the raw equipped items in cases where effects should be ignored though,
	// such as when equipping something, showing an interface, or dealing with items from a dead hero

	public KindOfWeapon weapon(){
		//no point in lost invent check, if it's assigned it must be usable
		if (thrownWeapon != null) return thrownWeapon;

		boolean lostInvent = owner != null && owner.buff(LostInventory.class) != null;
		if (!lostInvent || (weapon != null && weapon.keptThoughLostInvent)){
			return weapon;
		} else {
			return null;
		}
	}

    public Armor armor(){
        boolean lostInvent = owner != null && owner.buff(LostInventory.class) != null;
        if (!lostInvent || (armor != null && armor.keptThoughLostInvent)){
            return armor;
        } else {
            return null;
        }
    }
    public int ArmorProc( Char attacker, Char defender, int damage ){
        if (armor()!=null)
            damage = armor().proc(attacker, defender, damage);
        return damage;
    }

    public Artifact artifact(){
		boolean lostInvent = owner != null && owner.buff(LostInventory.class) != null;
		if (!lostInvent || (artifact != null && artifact.keptThoughLostInvent)){
			return artifact;
		} else {
			return null;
		}
	}

	public KindofMisc misc(){
		boolean lostInvent = owner != null && owner.buff(LostInventory.class) != null;
		if (!lostInvent || (misc != null && misc.keptThoughLostInvent)){
			return misc;
		} else {
			return null;
		}
	}

	public Ring ring(){
		boolean lostInvent = owner != null && owner.buff(LostInventory.class) != null;
		if (!lostInvent || (ring != null && ring.keptThoughLostInvent)){
			return ring;
		} else {
			return null;
		}
	}

	// ***

	//清空全部物品与装备：进入金库时由 EscapeCrystal 暂存背包后调用
	public void clear(){
		backpack.clear();
		weapon = null;
		armor = null;
		artifact = null;
		misc = null;
		ring = null;
		thrownWeapon = null;
	}

	private static final String WEAPON		= "weapon";
    private static final String ARMOR		= "armor";
    private static final String OLD_SECOND_ARMOR = "secondArmor";
	private static final String ARTIFACT   = "artifact";
	private static final String MISC       = "misc";
	private static final String RING       = "ring";

	public void storeInBundle( Bundle bundle ) {
		
		backpack.storeInBundle( bundle );
		
		bundle.put( WEAPON, weapon );
        bundle.put( ARMOR, armor );
		bundle.put( ARTIFACT, artifact );
		bundle.put( MISC, misc );
		bundle.put( RING, ring );
	}
	
	public void restoreFromBundle( Bundle bundle ) {
		
		backpack.clear();
		backpack.restoreFromBundle( bundle );
		
		weapon = (KindOfWeapon) bundle.get(WEAPON);
		if (weapon() != null)       weapon().activate(owner);

        armor = (Armor)bundle.get( ARMOR );
        if (bundle.contains(OLD_SECOND_ARMOR)){
            Armor a = (Armor)bundle.get(OLD_SECOND_ARMOR);
			if (armor != null)
				armor.bindInside(a);
			else
				armor = a;
		}
        if (armor() != null)        armor().activate( owner );

		artifact = (Artifact) bundle.get(ARTIFACT);
		if (artifact() != null)     artifact().activate(owner);

		misc = (KindofMisc) bundle.get(MISC);
		if (misc() != null)         misc().activate( owner );

		ring = (Ring) bundle.get(RING);
		if (ring() != null)         ring().activate( owner );
	}
	
	public static void preview( GamesInProgress.Info info, Bundle bundle ) {
		if (bundle.contains( ARMOR )){
			Armor armor = ((Armor)bundle.get( ARMOR ));
			info.armorTier = armor.tier();
		} else {
			info.armorTier = 0;
		}
	}

	//ignores lost inventory debuff
	public ArrayList<Bag> getBags(){
		ArrayList<Bag> result = new ArrayList<>();

		result.add(backpack);

		for (Item i : this){
			if (i instanceof Bag){
				result.add((Bag)i);
			}
		}

		return result;
	}

	public<T extends Item> T getItem( Class<T> itemClass ) {
		return getItem(itemClass, false);
	}
	@SuppressWarnings("unchecked")
	public<T extends Item> T getItem( Class<T> itemClass, boolean strict ) {
		boolean lostInvent = owner != null && owner.buff(LostInventory.class) != null;
		for (Item item : this) {
			if ( !strict && itemClass.isInstance( item )
					|| strict && item.getClass() == itemClass) {
				if (!lostInvent || item.keptThoughLostInvent) {
					return (T) item;
				}
			}
		}
		return null;
	}
	public Item getItem(Notes.CustomRecord record) {
		boolean lostInvent = owner != null && owner.buff(LostInventory.class) != null;
		for (Item item : this) {
			if ( item.customNoteID == record.ID() ) {
				if (!lostInvent || item.keptThoughLostInvent) {
					return item;
				}
			}
		}
		return null;
	}
	@SuppressWarnings("unchecked")
	public <T extends Item> T findItem(int customID, Class<T> ignore){
		boolean lostInvent = owner != null && owner.buff(LostInventory.class) != null;
		for (Item item : this) {
			if ( item.customNoteID == customID ) {
				if (!lostInvent || item.keptThoughLostInvent) {
					return (T) item;
				}
			}
		}
		return null;
	}
	@SuppressWarnings("unchecked")
	public<T extends Item> ArrayList<T> getAllItems( Class<T> itemClass ) {
		ArrayList<T> result = new ArrayList<>();

		boolean lostInvent = owner != null && owner.buff(LostInventory.class) != null;

		for (Item item : this) {
			if (itemClass.isInstance( item )) {
				if (!lostInvent || item.keptThoughLostInvent) {
					result.add((T) item);
				}
			}
		}

		return result;
	}
	
	public boolean contains( Item contains ){

		boolean lostInvent = owner != null && owner.buff(LostInventory.class) != null;
		
		for (Item item : this) {
			if (contains == item) {
				if (!lostInvent || item.keptThoughLostInvent) {
					return true;
				}
			}
		}
		
		return false;
	}
	
	public Item getSimilar( Item similar ){

		boolean lostInvent = owner != null && owner.buff(LostInventory.class) != null;
		
		for (Item item : this) {
			if (similar != item && similar.isSimilar(item)) {
				if (!lostInvent || item.keptThoughLostInvent) {
					return item;
				}
			}
		}
		
		return null;
	}
	
	public ArrayList<Item> getAllSimilar( Item similar ){
		ArrayList<Item> result = new ArrayList<>();

		boolean lostInvent = owner != null && owner.buff(LostInventory.class) != null;
		
		for (Item item : this) {
			if (item != similar && similar.isSimilar(item)) {
				if (!lostInvent || item.keptThoughLostInvent) {
					result.add(item);
				}
			}
		}
		
		return result;
	}

	//triggers when a run ends, so ignores lost inventory effects
	public void identify() {
		for (Item item : this) {
			item.identify();
		}
	}
	
	public void observe() {
		//遗忘碎片饰品：持有时武器/护甲/戒指不再随楼层观察被动鉴定，而是标记为“鉴定就绪”（实现见 ShardOfOblivion）
		if (weapon() != null) {
			if (ShardOfOblivion.passiveIDDisabled() && weapon() instanceof Weapon){
				((Weapon) weapon()).setIDReady();
			} else {
				weapon().identify();
				Badges.validateItemLevelAquired(weapon());
			}
		}
		if (armor() != null) {
			if (ShardOfOblivion.passiveIDDisabled()){
				armor().setIDReady();
				//嵌套护甲同样处理
				for (Armor in = armor().inside; in != null; in = in.inside){
					in.setIDReady();
				}
			} else {
				armor().identify();
				Badges.validateItemLevelAquired(armor());
			}
		}
		if (artifact() != null) {
			//oblivion shard does not prevent artifact IDing
			artifact().identify();
			Badges.validateItemLevelAquired(artifact());
		}
		if (misc() != null) {
			if (ShardOfOblivion.passiveIDDisabled() && misc() instanceof Ring){
				((Ring) misc()).setIDReady();
			} else {
				misc().identify();
				Badges.validateItemLevelAquired(misc());
			}
		}
		if (ring() != null) {
			if (ShardOfOblivion.passiveIDDisabled()){
				ring().setIDReady();
			} else {
				ring().identify();
				Badges.validateItemLevelAquired(ring());
			}
		}
		//通过 EquipmentBuff 装备的物品同样遵循遗忘碎片的鉴定规则
		for (EquipmentBuff buff : owner.buffs(EquipmentBuff.class)){
			EquipableItem equip = buff.getEquipment();
			if (equip == null) continue;
			if (ShardOfOblivion.passiveIDDisabled()){
				if (equip instanceof Weapon){
					((Weapon) equip).setIDReady();
				} else if (equip instanceof Armor){
					((Armor) equip).setIDReady();
				} else if (equip instanceof Ring){
					((Ring) equip).setIDReady();
				}
			} else {
				equip.identify();
				Badges.validateItemLevelAquired(equip);
			}
		}
		if (ShardOfOblivion.passiveIDDisabled()){
			GLog.p(Messages.get(ShardOfOblivion.class, "identify_ready_worn"));
		}
		for (Item item : backpack) {
			if (item instanceof EquipableItem || item instanceof Wand) {
				item.cursedKnown = true;
			}
		}
		Item.updateQuickslot();
	}
	
	public void uncurseEquipped() {
		ScrollOfRemoveCurse.uncurse( owner, armor(), weapon(), artifact(), misc(), ring());
	}
	
	public Item randomUnequipped() {
		if (owner.buff(LostInventory.class) != null) return null;

		return Random.element( backpack.items );
	}
	
	public int charge( float charge ) {
		
		int count = 0;
		
		for (Wand.Charger charger : owner.buffs(Wand.Charger.class)){
			charger.gainCharge(charge);
			count++;
		}
		
		return count;
	}

	@Override
	public Iterator<Item> iterator() {
		return new ItemIterator();
	}
	
	private class ItemIterator implements Iterator<Item> {

		private int index = 0;
		private int iterIndex = 0;
		private final Iterator<Item> backpackIterator = backpack.iterator();
		private final Iterator<ItemBuff> itemBuffIterator = owner.buffs(ItemBuff.class).iterator();
		//副护甲作为主护甲的私有从属，跟随主护甲一起参与遍历
		private final Item[] equipped = {weapon, armor, artifact, misc, ring};
		//缓存的buff物品，保证hasNext与next消费一致（部分buff的item可能为null，如未来之星补挂的GunSwap）
		private Item buffItem = null;
		private boolean buffScanned = false;

		private Item scanBuffItem() {
			if (!buffScanned) {
				buffScanned = true;
				buffItem = null;
				while (itemBuffIterator.hasNext()) {
					Item item = itemBuffIterator.next().item();
					if (item != null) {
						buffItem = item;
						break;
					}
				}
			}
			return buffItem;
		}

		@Override
		public boolean hasNext() {

			for (int i=index; i < equipped.length; i++) {
				if (equipped[i] != null) {
					return true;
				}
			}

			return scanBuffItem() != null || backpackIterator.hasNext();
		}

		@Override
		public Item next() {
			Item item;
			iterIndex = 0;
			while (index < equipped.length && (item = equipped[index++]) != null)
					return item;

			iterIndex = 1;
			item = scanBuffItem();
			if (item != null) {
				buffItem = null;
				buffScanned = false;
				return item;
			}

			iterIndex = 2;
			if (backpackIterator.hasNext()) {
				return backpackIterator.next();
			}

			throw new NoSuchElementException();
		}

		@Override
		public void remove() {
			switch (iterIndex) {
				case 0:
					switch (index) {
						case 0:
							equipped[0] = weapon = null;
							break;
						case 1:
							equipped[1] = armor = null;
							break;
						case 2:
							equipped[2] = artifact = null;
							break;
						case 3:
							equipped[3] = misc = null;
							break;
						case 4:
							equipped[4] = ring = null;
							break;
					}
					break;
				case 1: itemBuffIterator.remove(); break;
				case 2: backpackIterator.remove(); break;
			}
		}
	}
}
