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

package com.shatteredpixel.shatteredpixeldungeon;

import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.bags.Bag;
import com.shatteredpixel.shatteredpixeldungeon.journal.Notes;
import com.watabou.utils.Bundlable;
import com.watabou.utils.Bundle;
import com.watabou.utils.Random;

import java.util.ArrayList;
import java.util.Collection;

public class QuickSlot {

	/**
	 * Slots contain objects which are also in a player's inventory. The one exception to this is when quantity is 0,
	 * which can happen for a stackable item that has been 'used up', these are refered to a placeholders.
	 *
	 * 每个槽位绑定的是「物品实例 + 动作ID」：
	 *  - action 为 null 表示该槽位跟随物品当前的 defaultAction()（旧存档的兼容行为）。
	 *  - 同一实例的不同动作可以各占一个槽位；同一实例 + 相同动作视为同一个绑定，会被“换位”。
	 */

	//note that the current max size is coded at 4, due to UI constraints, but it could be much much bigger with no issue.
	public static int SIZE = 6;
	private Item[] slots = new Item[SIZE];
	//与 slots 平行，记录每个槽位绑定的动作ID；null 表示跟随默认动作
	private String[] actions = new String[SIZE];

	//判断两个动作ID是否相同（均允许为 null）
	private static boolean sameAction(String a, String b){
		return a == null ? b == null : a.equals(b);
	}


	//direct array interaction methods, everything should build from these methods.
	public void setSlot(int slot, Item item){
		//旧调用方式：跟随物品默认动作
		setSlot(slot, item, null);
	}

	public void setSlot(int slot, Item item, String action){
		if (item == null){
			slots[slot] = null;
			actions[slot] = null;
			return;
		}
		//同一实例 + 相同动作只保留一个槽位（换位语义），不影响同一实例的其他动作
		for (int i = 0; i < SIZE; i++){
			if (i != slot && slots[i] == item && sameAction(actions[i], action)){
				slots[i] = null;
				actions[i] = null;
			}
		}
		slots[slot] = item;
		actions[slot] = action;
	}

	public void clearSlot(int slot){
		slots[slot] = null;
		actions[slot] = null;
	}

	public void reset(){
		slots = new Item[SIZE];
		actions = new String[SIZE];
	}

	public Item getItem(int slot){
		return slots[slot];
	}

	//该槽位绑定的动作ID；null 表示跟随物品默认动作
	public String getAction(int slot){
		return actions[slot];
	}

	@SuppressWarnings("unchecked")
	public <T extends Item> T getItem(Class<T> itemClass){
		for (int i = 0; i < SIZE; i++) {
			Item item = getItem(i);
			if (item == null)
				continue;
			if (item.getClass() == itemClass)
				return (T) getItem(i);
			if (item instanceof Bag){
				T it = ((Bag) item).getItem(itemClass, true);
				if (it != null)
					return it;
			}
		}
		return null;
	}
	public Item getItem( int customNoteID , int ignored ){
		for (int i = 0; i < SIZE; i++) {
			Item item = getItem(i);
			if (item == null)
				continue;
			if (customNoteID == item.customNoteID)
				return item;
			else if (item instanceof Bag)
				if (((Bag) item).getItem(customNoteID) != null)
					return ((Bag) item).getItem(customNoteID);
		}
		return null;
	}
	public Item getItem(Notes.CustomRecord record){
		if (record.type() == Notes.CustomType.SPECIFIC_ITEM)
			return getItem(record.ID(), 0);
		else if (record.type() == Notes.CustomType.ITEM_TYPE)
			return getItem(record.itemClass());
		return null;
	}
	public boolean hasItemNote(Bag bag){
		for (Item item : bag){
			if (!contains(item))
				continue;
			if (item.customNoteID != -1 && Notes.findCustomRecord(item.customNoteID) != null)
				return true;
			if (Notes.findCustomRecord(item) != null)
				return true;
		}
		return false;
	}
	//utility methods, for easier use of the internal array.
	public int getSlot(Item item) {
		for (int i = 0; i < SIZE; i++)
			if (getItem(i) == item)
				return i;
		return -1;
	}

	//返回物品占用的全部槽位（同一实例可能绑定多个动作）
	public ArrayList<Integer> getSlots(Item item){
		ArrayList<Integer> result = new ArrayList<>();
		for (int i = 0; i < SIZE; i++)
			if (slots[i] == item)
				result.add(i);
		return result;
	}

	public int getSlot(Item item, String action){
		for (int i = 0; i < SIZE; i++)
			if (slots[i] == item && sameAction(actions[i], action))
				return i;
		return -1;
	}

	public void replaceSlot(Item old, Item newItem) {
		for (int i = 0; i < SIZE; i++)
			if (slots[i] == old)
				slots[i] = newItem; //保留原动作绑定
	}
	public Boolean isPlaceholder(int slot){
		return getItem(slot) != null && getItem(slot).quantity() == 0;
	}

	public Boolean isNonePlaceholder(int slot){
		return getItem(slot) != null && getItem(slot).quantity() > 0;
	}

	public void clearItem(Item item){
		for (int i = 0; i < SIZE; i++)
			if (slots[i] == item){
				slots[i] = null;
				actions[i] = null;
			}
	}

	public boolean contains(Item item){
		return getSlot(item) != -1;
	}

	public void replacePlaceholder(Item item){
		for (int i = 0; i < SIZE; i++)
			if (isPlaceholder(i) && item.isSimilar(getItem(i)))
				slots[i] = item; //保留该槽位原有的动作绑定
	}

	public void convertToPlaceholder(Item item){
		
		if (contains(item)) {
			for (int i = 0; i < SIZE; i++) {
				if (slots[i] == item) {
					Item placeholder = item.virtual();
					if (placeholder != null) {
						slots[i] = placeholder; //保留该槽位原有的动作绑定
					}
				}
			}
		}
	}

	public Item randomNonePlaceholder(){

		ArrayList<Item> result = new ArrayList<>();
		for (int i = 0; i < SIZE; i ++)
		if (getItem(i) != null && !isPlaceholder(i))
				result.add(getItem(i));

		return Random.element(result);
	}

	private final String PLACEHOLDERS = "placeholders";
	private final String PLACEMENTS = "placements";
	private final String PLACEHOLDER_ACTIONS = "placeholder_actions";

	//Bundle 中的 String 数组用空串表示 null（避免 JSON null 的兼容问题）
	private static String encodeAction(String action){
		return action == null ? "" : action;
	}
	private static String decodeAction(String action){
		return (action == null || action.isEmpty()) ? null : action;
	}

	/**
	 * Placements array is used as order is preserved while bundling, but exact index is not, so if we
	 * bundle both the placeholders (which preserves their order) and an array telling us where the placeholders are,
	 * we can reconstruct them perfectly.
	 */

	public void storePlaceholders(Bundle bundle){
		ArrayList<Item> placeholders = new ArrayList<>(SIZE);
		boolean[] placements = new boolean[SIZE];
		ArrayList<String> acts = new ArrayList<>(SIZE);

		for (int i = 0; i < SIZE; i++)
			if (isPlaceholder(i)) {
				placeholders.add(getItem(i));
				placements[i] = true;
				acts.add(encodeAction(actions[i]));
			}
		bundle.put( PLACEHOLDERS, placeholders );
		bundle.put( PLACEMENTS, placements );
		bundle.put( PLACEHOLDER_ACTIONS, acts.toArray(new String[0]) );
	}

	public void restorePlaceholders(Bundle bundle){
		Collection<Bundlable> placeholders = bundle.getCollection(PLACEHOLDERS);
		boolean[] placements = bundle.getBooleanArray( PLACEMENTS );
		String[] acts = bundle.contains(PLACEHOLDER_ACTIONS) ? bundle.getStringArray(PLACEHOLDER_ACTIONS) : null;

		int i = 0, k = 0;
		for (Bundlable item : placeholders){
			while (i < SIZE && !placements[i]) i++;
			if (i >= SIZE) break;
			slots[i] = (Item)item;
			actions[i] = (acts != null && k < acts.length) ? decodeAction(acts[k]) : null;
			i++;
			k++;
		}

	}

}
