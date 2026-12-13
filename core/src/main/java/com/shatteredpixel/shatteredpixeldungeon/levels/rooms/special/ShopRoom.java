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

package com.shatteredpixel.shatteredpixeldungeon.levels.rooms.special;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Belongings;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Talent;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Mob;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.Shopkeeper;
import com.shatteredpixel.shatteredpixeldungeon.items.Ankh;
import com.shatteredpixel.shatteredpixeldungeon.items.AutoIdentify;
import com.shatteredpixel.shatteredpixeldungeon.items.Generator;
import com.shatteredpixel.shatteredpixeldungeon.items.Heap;
import com.shatteredpixel.shatteredpixeldungeon.items.Honeypot;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.Stylus;
import com.shatteredpixel.shatteredpixeldungeon.items.Torch;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.LeatherArmor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.MailArmor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.PlateArmor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.ScaleArmor;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.TimekeepersHourglass;
import com.shatteredpixel.shatteredpixeldungeon.items.bags.Bag;
import com.shatteredpixel.shatteredpixeldungeon.items.bags.MagicalHolster;
import com.shatteredpixel.shatteredpixeldungeon.items.bags.PotionBandolier;
import com.shatteredpixel.shatteredpixeldungeon.items.bags.ScrollHolder;
import com.shatteredpixel.shatteredpixeldungeon.items.bags.VelvetPouch;
import com.shatteredpixel.shatteredpixeldungeon.items.bombs.Bomb;
import com.shatteredpixel.shatteredpixeldungeon.items.food.SaltyZongzi;
import com.shatteredpixel.shatteredpixeldungeon.items.food.SmallRation;
import com.shatteredpixel.shatteredpixeldungeon.items.food.SugarZongzi;
import com.shatteredpixel.shatteredpixeldungeon.items.food.Maccol;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfExperience;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfHealing;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfIdentify;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfMagicMapping;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfRemoveCurse;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfTransmutation;
import com.shatteredpixel.shatteredpixeldungeon.items.spells.Alchemize;
import com.shatteredpixel.shatteredpixeldungeon.items.stones.StoneOfAugmentation;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.MeleeWeapon;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.MissileWeapon;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.darts.TippedDart;
import com.shatteredpixel.shatteredpixeldungeon.journal.IdentifyKnowledge;
import com.shatteredpixel.shatteredpixeldungeon.levels.Level;
import com.shatteredpixel.shatteredpixeldungeon.levels.RegularLevel;
import com.shatteredpixel.shatteredpixeldungeon.levels.Terrain;
import com.shatteredpixel.shatteredpixeldungeon.levels.painters.Painter;
import com.watabou.utils.Point;
import com.shatteredpixel.shatteredpixeldungeon.utils.Rng;
import com.watabou.utils.Random;

import java.util.ArrayList;
import java.util.HashMap;

public class ShopRoom extends SpecialRoom {

	private ArrayList<Item> itemsToSpawn;

	//固定补给商品实例：generateItems 时记录，placeItems 落地时补登记实例级线索
	private final ArrayList<Item> fixedStock = new ArrayList<>();

	//非 RegularLevel 路径（城市 boss 的商店）没有房间预生成表，就地保留一份货架缓存
	private ArrayList<Heap> pendingHeaps;

	private void addFixedStock( ArrayList<Item> items, Item item ) {
		fixedStock.add( item );
		items.add( item );
	}

	@Override
	public int minWidth() {
		return Math.max(7, (int)(Math.sqrt(itemCount())+3));
	}
	
	@Override
	public int minHeight() {
		return Math.max(7, (int)(Math.sqrt(itemCount())+3));
	}

	public int itemCount(){
		if (itemsToSpawn == null) itemsToSpawn = generateItems();
		return itemsToSpawn.size();
	}
	
	@Override
	public void createContents( Level level ) {
		if (itemsToSpawn == null) itemsToSpawn = generateItems();

		//RegularLevel 由房间预生成表统一记录；其他层级（城市 boss）保留本地缓存供落位使用
		boolean roomTable = level instanceof RegularLevel;
		pendingHeaps = roomTable ? null : new ArrayList<Heap>();

		for (Item item : itemsToSpawn) {
			Heap heap = level.createHeap(item, Heap.Type.FOR_SALE, Heap.Room.NONE);
			if (!roomTable) pendingHeaps.add(heap);
			level.addHeapToCreate(heap);
		}

		level.addMobToCreate( new Shopkeeper() );
	}

	public void paint( Level level ) {
		
		Painter.fill( level, this, Terrain.WALL );
		Painter.fill( level, this, 1, Terrain.EMPTY_SP );

		placeShopkeeper( level );

		placeItems( level );
		
		for (Door door : connected.values()) {
			door.set( Door.Type.REGULAR );
		}

	}

	protected void placeShopkeeper( Level level ) {

		int pos = level.pointToCell(center());

		//从房间预生成表取店主；非 RegularLevel 路径（如城市 boss 商店）没有表时兜底创建
		ArrayList<Mob> mobs = level.createdMobs(this);
		Mob shopkeeper;
		if (mobs.isEmpty()) {
			shopkeeper = new Shopkeeper();
			level.addMobToCreate(shopkeeper);
		} else {
			shopkeeper = mobs.get(0);
		}
		shopkeeper.pos = pos;
		level.mobs.add( shopkeeper );

	}

    protected void placeShopkeeper(Level level, int pos ) {
        Mob shopkeeper = new Shopkeeper();
        shopkeeper.pos = pos;
        level.mobs.add( shopkeeper );
    }

	protected void placeItems( Level level ){

		if (itemsToSpawn == null)
			itemsToSpawn = generateItems();
		//从房间预生成表取货架；非 RegularLevel 路径改用本地缓存或就地生成
		ArrayList<Heap> shopHeaps = level.createdHeaps(this);
		if (shopHeaps.isEmpty() && pendingHeaps != null){
			shopHeaps = pendingHeaps;
		}
		if (shopHeaps.isEmpty()){
			shopHeaps = new ArrayList<>();
			for (Item item : itemsToSpawn) {
				Heap heap = level.createHeap(item, Heap.Type.FOR_SALE, Heap.Room.NONE);
				shopHeaps.add(heap);
				level.addHeapToCreate(heap);
			}
		}

		Point itemPlacement = new Point(entrance());
		if (itemPlacement.y == top)
			itemPlacement.y++;
		else if (itemPlacement.y == bottom)
			itemPlacement.y--;
		else if (itemPlacement.x == left)
			itemPlacement.x++;
		else
			itemPlacement.x--;

		for (int idx = 0; idx < shopHeaps.size(); idx++) {
			Heap heap = shopHeaps.get(idx);

			if (itemPlacement.x == left+1 && itemPlacement.y != top+1)
				itemPlacement.y--;
			else if (itemPlacement.y == top+1 && itemPlacement.x != right-1)
				itemPlacement.x++;
			else if (itemPlacement.x == right-1 && itemPlacement.y != bottom-1)
				itemPlacement.y++;
			else
				itemPlacement.x--;

			int cell = level.pointToCell(itemPlacement);

			if (level.heaps.get( cell ) != null) {
				do {
					cell = level.pointToCell(random());
				} while (level.heaps.get( cell ) != null || level.findMob( cell ) != null);
			}

			level.placeCreatedHeap( heap, cell );
			if (idx < itemsToSpawn.size() && fixedStock.contains( itemsToSpawn.get(idx) )) {
				//商店固定库存：实例级线索，看见货架即激活
				AutoIdentify.tagSingle( itemsToSpawn.get(idx), Dungeon.floorCode(level.levelDepth, level.branch), IdentifyKnowledge.Origin.SHOP, "商店固定补给的商品。" );
			}
		}

	}

	public void placeItems(Level level, int center, int path ){

        if (itemsToSpawn == null){
            itemsToSpawn = generateItems();
        }
        //从房间预生成表取货架；非 RegularLevel 路径改用本地缓存或就地生成
        ArrayList<Heap> shopHeaps = level.createdHeaps(this);
        if (shopHeaps.isEmpty() && pendingHeaps != null){
            shopHeaps = pendingHeaps;
        }
        if (shopHeaps.isEmpty()){
            shopHeaps = new ArrayList<>();
            for (Item item : itemsToSpawn) {
                Heap heap = level.createHeap(item, Heap.Type.FOR_SALE, Heap.Room.NONE);
                shopHeaps.add(heap);
                level.addHeapToCreate(heap);
            }
        }

        //从中心左侧 path 格出发，顺时针螺旋铺货
        Point p = level.cellToPoint(center);
        p.x -= path;

        int[] dx = {0, 1, 0, -1};
        int[] dy = {-1, 0, 1, 0};
        int dir = 0;
        int blocked = 0;
        int placed = 0;

        if (canPlaceItem(level, p)) {
            placeHeap(level, shopHeaps.get(placed++), p);
        }
        while (placed < shopHeaps.size() && blocked < 4) {
            Point next = new Point(p.x + dx[dir], p.y + dy[dir]);
            if (canPlaceItem(level, next)) {
                p = next;
                placeHeap(level, shopHeaps.get(placed++), p);
                blocked = 0;
            } else {
                //前进一步不可放置：退回原位并换方向
                dir = (dir + 1) % 4;
                blocked++;
            }
        }

    }

    //该地格能否铺货：不能是墙/门等实心地格，且不能已有堆或怪物
    private boolean canPlaceItem(Level level, Point p){
        if (p.x < 0 || p.y < 0 || p.x >= level.width() || p.y >= level.height()){
            return false;
        }
        int cell = level.pointToCell(p);
        if ((Terrain.flags[level.map[cell]] & Terrain.SOLID) != 0){
            return false;
        }
        return level.heaps.get(cell) == null && level.findMob(cell) == null;
    }

    private void placeHeap(Level level, Heap heap, Point p){
        level.placeCreatedHeap(heap, level.pointToCell(p));
        if (fixedStock.contains(heap.peek())) {
            //商店固定库存：实例级线索，看见货架即激活
            AutoIdentify.tagSingle(heap.peek(), Dungeon.floorCode(level.levelDepth, level.branch), IdentifyKnowledge.Origin.SHOP, "商店固定补给的商品。" );
        }
    }
	
	protected ArrayList<Item> generateItems() {

		ArrayList<Item> itemsToSpawn = new ArrayList<>();

		MeleeWeapon w;
        Armor a;
        MissileWeapon m;
		switch (Dungeon.depth()) {
		case 6: default:
			w = (MeleeWeapon) Generator.random(Generator.wepTiers[1]);
			m = (MissileWeapon) Generator.random(Generator.misTiers[1]).quantity(2);
            a = (Armor) new LeatherArmor().identify(false);
			break;
			
		case 11:
			w = (MeleeWeapon) Generator.random(Generator.wepTiers[2]);
            m = (MissileWeapon) Generator.random(Generator.misTiers[2]).quantity(2);
            a = (Armor) new MailArmor().identify(false);
			break;
			
		case 16:
			w = (MeleeWeapon) Generator.random(Generator.wepTiers[3]);
            m = (MissileWeapon) Generator.random(Generator.misTiers[3]).quantity(2);
            a = (Armor) new ScaleArmor().identify(false);
			break;

		case 20: case 21:
			w = (MeleeWeapon) Generator.random(Generator.wepTiers[4]);
            m = (MissileWeapon) Generator.random(Generator.misTiers[4]).quantity(2);
            a = (Armor) new PlateArmor().identify(false);
			itemsToSpawn.add( new Torch() );
			itemsToSpawn.add( new Torch() );
			itemsToSpawn.add( new Torch() );
			break;
        case 25:
            w = (MeleeWeapon) Generator.random(Generator.wepTiers[5]);
            m = (MissileWeapon) Generator.random(Generator.misTiers[4]).quantity(3);
            a = (Armor) new PlateArmor().identify(false);
            itemsToSpawn.add(new Torch());
            itemsToSpawn.add(new Torch());
            itemsToSpawn.add(new Torch());
            break;
		}
		if (Dungeon.depth() == 25){
			w.identify(false);
			m.identify(false);
			a.identify(false);
		}
		w.enchant(null);
		w.cursed = false;
        if (Dungeon.depth() == 25 && Random.Int(3) == 0) {
			if (Random.Int(3) == 0)
				w.upgrade();
		}
		else
			w.level(0);
		itemsToSpawn.add(w);

        a.inscribe(null);
        a.cursed = false;
        if (Dungeon.depth() == 25) {
			if (Random.Int(3) == 0)
				a.upgrade();
		}
		else
			a.level(0);
        itemsToSpawn.add(a);

        m.level(0);
        if (Dungeon.depth()==25){
            int C = Random.Int(100);
            int lvl = 0;
            if (C < 5) {
                lvl = 2;
            } else if (C < 25) {
                lvl = 1;
            }
            if (Random.Int(10) < 7) {
                lvl += 1;
            }
            m.level(lvl);
        }
        itemsToSpawn.add(m);

        itemsToSpawn.add( TippedDart.randomTipped(2) );

		itemsToSpawn.add( new Alchemize().quantity(Random.IntRange(2, 3)));

		//四种收纳袋都已在之前商店售出时 ChooseBag 返回 null；此处必须跳过，
		//否则会生成空商品的货架（显示为“？”），玩家探查时 heap.peek() 为空导致崩溃。
		Bag shopBag = ChooseBag(Dungeon.hero().belongings);
		if (shopBag != null) {
			itemsToSpawn.add(shopBag);
		}


		addFixedStock( itemsToSpawn, new PotionOfHealing() );
		itemsToSpawn.add( Generator.randomUsingDefaults( Generator.Category.POTION ) );
		itemsToSpawn.add( Generator.randomUsingDefaults( Generator.Category.POTION ) );
        if (Dungeon.depth() == 25) {
            if (Random.Int(2) == 0) {
                if (Random.Int(2) == 0) {
                    addFixedStock( itemsToSpawn, new PotionOfExperience() );
                } else {
                    addFixedStock( itemsToSpawn, new ScrollOfTransmutation() );
                }
            }
        }
		addFixedStock( itemsToSpawn, new ScrollOfIdentify() );
		addFixedStock( itemsToSpawn, new ScrollOfRemoveCurse() );
		addFixedStock( itemsToSpawn, new ScrollOfMagicMapping() );

		for (int i=0; i < 2; i++)
			itemsToSpawn.add( Random.Int(2) == 0 ?
					Generator.randomUsingDefaults( Generator.Category.POTION ) :
					Generator.randomUsingDefaults( Generator.Category.SCROLL ) );

		if (Dungeon.hero().pointsInTalent(Talent.BARGAIN_SKILLS) == 2){
			itemsToSpawn.add(new SaltyZongzi());
			itemsToSpawn.add(new SaltyZongzi());
			itemsToSpawn.add(new SaltyZongzi());
		}
		else {
			if (Dungeon.hero().pointsInTalent(Talent.BARGAIN_SKILLS) == 2){
				itemsToSpawn.add(new SugarZongzi());
				itemsToSpawn.add(new SugarZongzi());
			}
			if (Dungeon.hero().hasTalentB(Talent.Type56One_FOOD) || Dungeon.hero().hasTalentB(Talent.BETTER_FOOD)) {
				switch (Random.Int(3)) {
					case 0:
						itemsToSpawn.add(new Maccol());
						itemsToSpawn.add(new Maccol());
						break;
					case 1:
						itemsToSpawn.add(new SugarZongzi());
						itemsToSpawn.add(new Maccol());
						break;
					case 2:
						itemsToSpawn.add(new SugarZongzi());
						itemsToSpawn.add(new SugarZongzi());
						break;
				}
			}
			else {
				switch (Random.Int(4)) {
					case 0:
					case 1:
						itemsToSpawn.add(new Maccol());
						itemsToSpawn.add(new Maccol());
						break;
					case 2:
						itemsToSpawn.add(new SmallRation());
						itemsToSpawn.add(new Maccol());
						break;
					case 3:
						itemsToSpawn.add(new SmallRation());
						itemsToSpawn.add(new SmallRation());
						break;
				}
			}
		}
		
		switch (Random.Int(4)){
			case 0:
				itemsToSpawn.add( new Bomb() );
				break;
			case 1:
			case 2:
				itemsToSpawn.add( new Bomb.DoubleBomb() );
				break;
			case 3:
				itemsToSpawn.add( new Honeypot() );
				break;
		}

		itemsToSpawn.add( new Ankh() );
		itemsToSpawn.add( new StoneOfAugmentation() );

		TimekeepersHourglass hourglass = Dungeon.hero().belongings.getItem(TimekeepersHourglass.class);
		if (hourglass != null && hourglass.isIdentified() && !hourglass.cursed){
			int bags = 0;
			//creates the given float percent of the remaining bags to be dropped.
			//this way players who get the hourglass late can still max it, usually.
			switch (Dungeon.depth()) {
				case 6:
					bags = (int)Math.ceil(( 5-hourglass.sandBags) * 0.20f ); break;
				case 11:
					bags = (int)Math.ceil(( 5-hourglass.sandBags) * 0.25f ); break;
				case 16:
					bags = (int)Math.ceil(( 5-hourglass.sandBags) * 0.50f ); break;
				case 20: case 21:
					bags = (int)Math.ceil(( 5-hourglass.sandBags) * 0.8f ); break;
                case 25:
                    bags = (int)Math.ceil(( 5-hourglass.sandBags) * 1f ); break;
			}

			for(int i = 1; i <= bags; i++){
				itemsToSpawn.add( new TimekeepersHourglass.sandBag());
				hourglass.sandBags ++;
			}
		}

		Item rare;
		switch (Random.Int(10)){
			case 0:
				rare = Generator.random( Generator.Category.WAND );
                if (!(Dungeon.depth() == 25)) {
                    rare.level(0);
                }
                rare.identify(false);
				break;
			case 1:
				rare = Generator.random(Generator.Category.RING);
                if (!(Dungeon.depth() == 25)) {
                    rare.level(0);
                }
				break;
			case 2:
				rare = Generator.random( Generator.Category.ARTIFACT );
				break;
			default:
				rare = new Stylus();
		}
		rare.cursed = false;
		rare.cursedKnown = true;
		itemsToSpawn.add( rare );

		//hard limit is 63 items + 1 shopkeeper, as shops can't be bigger than 8x8=64 internally
		if (itemsToSpawn.size() > 63)
			throw new RuntimeException("Shop attempted to carry more than 63 items!");

		//use a new generator here to prevent items in shop stock affecting levelgen RNG (e.g. sandbags)
		try (Rng.Scope s = Rng.nextSubstream()) {
			Random.shuffle(itemsToSpawn);
		}

		return itemsToSpawn;
	}

	protected static Bag ChooseBag(Belongings pack){

		//generate a hashmap of all valid bags.
		HashMap<Bag, Integer> bags = new HashMap<>();
		if (!Dungeon.LimitedDrops.VELVET_POUCH.dropped()) bags.put(new VelvetPouch(), 1);
		if (!Dungeon.LimitedDrops.SCROLL_HOLDER.dropped()) bags.put(new ScrollHolder(), 0);
		if (!Dungeon.LimitedDrops.POTION_BANDOLIER.dropped()) bags.put(new PotionBandolier(), 0);
		if (!Dungeon.LimitedDrops.MAGICAL_HOLSTER.dropped()) bags.put(new MagicalHolster(), 0);

		if (bags.isEmpty()) return null;

		//count up items in the main bag
		for (Item item : pack.backpack.items) {
			for (Bag bag : bags.keySet()){
				if (bag.canHold(item)){
					bags.put(bag, bags.get(bag)+1);
				}
			}
		}

		//find which bag will result in most inventory savings, drop that.
		Bag bestBag = null;
		for (Bag bag : bags.keySet()){
			if (bestBag == null){
				bestBag = bag;
			} else if (bags.get(bag) > bags.get(bestBag)){
				bestBag = bag;
			}
		}

		if (bestBag instanceof VelvetPouch){
			Dungeon.LimitedDrops.VELVET_POUCH.drop();
		} else if (bestBag instanceof ScrollHolder){
			Dungeon.LimitedDrops.SCROLL_HOLDER.drop();
		} else if (bestBag instanceof PotionBandolier){
			Dungeon.LimitedDrops.POTION_BANDOLIER.drop();
		} else if (bestBag instanceof MagicalHolster){
			Dungeon.LimitedDrops.MAGICAL_HOLSTER.drop();
		}

		return bestBag;

	}

}
