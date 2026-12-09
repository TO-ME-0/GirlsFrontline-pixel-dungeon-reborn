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

package com.shatteredpixel.shatteredpixeldungeon.levels;

import com.shatteredpixel.shatteredpixeldungeon.Bones;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.CounterBuff;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Talent;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.EbonyMimic;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.GoldenMimic;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Mimic;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Mob;
import com.shatteredpixel.shatteredpixeldungeon.items.Generator;
import com.shatteredpixel.shatteredpixeldungeon.items.Heap;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.Artifact;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.DriedRose;
import com.shatteredpixel.shatteredpixeldungeon.items.food.SmallRation;
import com.shatteredpixel.shatteredpixeldungeon.items.food.SugarZongzi;
import com.shatteredpixel.shatteredpixeldungeon.items.journal.GuidePage;
import com.shatteredpixel.shatteredpixeldungeon.items.keys.GoldenKey;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.CrackedSpyglass;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.MimicTooth;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.TrinketCatalyst;
import com.shatteredpixel.shatteredpixeldungeon.journal.Document;
import com.shatteredpixel.shatteredpixeldungeon.levels.builders.Builder;
import com.shatteredpixel.shatteredpixeldungeon.levels.builders.FigureEightBuilder;
import com.shatteredpixel.shatteredpixeldungeon.levels.builders.LoopBuilder;
import com.shatteredpixel.shatteredpixeldungeon.levels.painters.Painter;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.Room;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.secret.SecretRoom;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.special.FairyRoom;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.special.PitRoom;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.special.ShopRoom;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.special.SpecialRoom;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.standard.EntranceRoom;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.standard.ExitRoom;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.standard.StandardRoom;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.BlazingTrap;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.BurningTrap;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.ChillingTrap;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.DisintegrationTrap;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.ExplosiveTrap;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.FrostTrap;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.Trap;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.WornDartTrap;
import com.watabou.utils.Bundle;
import com.watabou.utils.Point;
import com.shatteredpixel.shatteredpixeldungeon.utils.Rng;
import com.watabou.utils.Random;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

public abstract class RegularLevel extends Level {
	
	protected ArrayList<Room> rooms;
	protected HashMap<Room, ArrayList<Heap>> rooms_Heap = new HashMap<>();
	protected HashMap<Room, ArrayList<Mob>> rooms_Mob = new HashMap<>();
	
	protected Builder builder;
	
	protected Room roomEntrance;
	protected Room roomExit;
	private ArrayList<Room> initRoomsList;
	//通用刷怪：需要在 placeMobs 中随机落到标准房间的怪物
	protected final ArrayList<Mob> mobsToPlace = new ArrayList<>();
	//通用物品：需要在 placeItems 中随机落点的堆（含创造出的特殊堆）
	protected final ArrayList<Heap> heapsToPlace = new ArrayList<>();
	//拟态怪：随物品堆一起随机落点
	protected final ArrayList<Mob> mimicsToPlace = new ArrayList<>();
	//黑檀拟态怪：本体与奖励在 createItems 预生成，placeItems 只负责选落点
	private Mob pendingEbonyMimic;
	//定向落到特殊房间的堆（天赋干粮/粽子）
	protected final ArrayList<Heap> specialRoomHeaps = new ArrayList<>();

	@Override
	protected void createRooms() {
		builder = builder();

		initRoomsList = initRooms();
		Random.shuffle(initRoomsList);

		//查种模式不再布局，rooms 保持未布局的房间实例即可
		rooms = initRoomsList;
	}

	@Override
	protected void createRoomContents() {
		if (rooms == null) return;
		//声明阶段禁止触碰地形：此时 width/height/length 仍为 0，
		//任何在 createContents 里读写地图/坐标/尺寸的行为都会立刻暴露，而不是被后续 build 悄悄掩盖。
		assertDeclaringPhase("createRoomContents");
		rooms_Heap.clear();
		rooms_Mob.clear();
		for (Room r : rooms) {
			//对比调用前后差值，准确记录该房间预生成的 heap / mob
			HashMap<Heap, Boolean> heapsBefore = snapshot(heapsCreating);
			HashMap<Mob, Boolean> mobsBefore = snapshot(mobsCreating);

			r.createContents(this);

			rooms_Heap.put(r, collectAdded(heapsCreating, heapsBefore));
			rooms_Mob.put(r, collectAdded(mobsCreating, mobsBefore));
		}
		assertDeclaringPhase("Room.createContents");
	}

	private static <T> HashMap<T, Boolean> snapshot(Collection<T> source) {
		HashMap<T, Boolean> snapshot = new HashMap<>();
		for (T t : source) snapshot.put(t, Boolean.TRUE);
		return snapshot;
	}

	private static <T> ArrayList<T> collectAdded(Collection<T> source, HashMap<T, Boolean> before) {
		ArrayList<T> added = new ArrayList<>();
		for (T t : source) {
			if (!before.containsKey(t)) added.add(t);
		}
		return added;
	}

	//按房间取用预生成内容：房间 paint 时以本房间为 key，从两张表取回自己那份进行落位。
	//表里不存在时补一个空列表并放回，保证调用方拿到的始终可读。
	@Override
	public ArrayList<Heap> createdHeaps(Room room) {
		return createdList(rooms_Heap, room);
	}

	@Override
	public ArrayList<Mob> createdMobs(Room room) {
		return createdList(rooms_Mob, room);
	}

	private static <T> ArrayList<T> createdList(HashMap<Room, ArrayList<T>> map, Room room) {
		ArrayList<T> list = map.get(room);
		if (list == null) {
			list = new ArrayList<>();
			map.put(room, list);
		}
		return list;
	}

	/** 声明相位的自检：查种与正式局都必须满足，否则房间内容会与地形耦合。 */
	private void assertDeclaringPhase(String phase) {
		if (length() != 0) {
			throw new IllegalStateException(phase + " 不得位于地图构建之后：当前 length=" + length()
					+ "（本层 " + levelDepth + "）");
		}
	}

	@Override
	protected boolean build() {
		if (initRoomsList == null || initRoomsList.isEmpty()) return false;

		//布局器会自行反复尝试尺寸，理论上总能成功；但原来的 while(true) 一旦真的收敛不了，
		//就是无声死循环（查种时表现为某个 worker 永久卡住、进度条不动）。
		//这里给一个足够宽松的上限，把"永久挂起"换成可诊断的异常。
		final int maxTries = 100_000;
		int tries = maxTries;
		while (true) {
			for (Room r : initRoomsList){
				r.neigbours.clear();
				r.connected.clear();
			}
			ArrayList<Room> laid = builder.build(new ArrayList<>(initRoomsList));
			if (laid != null){
				rooms = laid;
				break;
			}
			if (--tries <= 0) {
				throw new IllegalStateException("房间布局连续失败 " + maxTries + " 次：深度 "
						+ levelDepth + "，房间数 " + initRoomsList.size());
			}
		}

		return painter().paint(this, rooms);
	}

	protected ArrayList<Room> initRooms() {
		ArrayList<Room> initRooms = new ArrayList<>();
		initRooms.add ( roomEntrance = new EntranceRoom());
		initRooms.add( roomExit = new ExitRoom());

		//force max standard rooms and multiple by 1.5x for large levels
		int standards = standardRooms(feeling == Feeling.LARGE);
		if (feeling == Feeling.LARGE){
			standards = (int)Math.ceil(standards * 1.5f);
		}
		for (int i = 0; i < standards; i++) {
			StandardRoom s;
			do {
				s = StandardRoom.createRoom();
			} while (!s.setSizeCat( standards-i ));
			i += s.sizeCat.roomValue-1;
			initRooms.add(s);
		}
		
		if (Dungeon.shopOnLevel())
			initRooms.add(new ShopRoom());

		//force max special rooms and add one more for large levels
		int specials = specialRooms(feeling == Feeling.LARGE);
		if (feeling == Feeling.LARGE){
			specials++;
		}
		SpecialRoom.initForFloor();
		for (int i = 0; i < specials; i++) {
			SpecialRoom s = SpecialRoom.createRoom();
			if (s instanceof PitRoom || s instanceof FairyRoom) specials++;
			initRooms.add(s);
		}
		
		int secrets = SecretRoom.secretsForFloor(Dungeon.depth());
		//one additional secret for secret levels
		if (feeling == Feeling.SECRETS) secrets++;
		for (int i = 0; i < secrets; i++) {
			initRooms.add(SecretRoom.createRoom());
		}
		
		return initRooms;
	}
	
	protected int standardRooms(boolean forceMax){
		return 0;
	}
	
	protected int specialRooms(boolean forceMax){
		return 0;
	}
	
	protected Builder builder(){
		if (Random.Int(2) == 0){
			return new LoopBuilder()
					.setLoopShape( 2 ,
							Random.Float(0f, 0.65f),
							Random.Float(0f, 0.50f));
		} else {
			return new FigureEightBuilder()
					.setLoopShape( 2 ,
							Random.Float(0.3f, 0.8f),
							0f);
		}

	}
	
	protected abstract Painter painter();
	
	protected int nTraps() {
		return Random.NormalIntRange( 2, 3 + (Dungeon.depth()/5) );
	}
	
	protected Class<?>[] trapClasses(){
		return new Class<?>[]{WornDartTrap.class};
	}

	protected float[] trapChances() {
		return new float[]{1};
	}
	
	@Override
	public int mobLimit() {
		if (Dungeon.depth() <= 1) return 0;

		int mobs = 3 + Dungeon.depth() % 5 + Random.Int(3);
		if (feeling == Feeling.LARGE){
			mobs = (int)Math.ceil(mobs * 1.33f);
		}
		return mobs;
	}
	
	@Override
	protected void createMobs() {
		mobsToPlace.clear();
		mobsCreating.clear();
		int mobsToSpawn = Dungeon.depth() == 1 ? 8 : mobLimit();

		while (mobsToSpawn > 0) {
			Mob mob = createMob();
			mobsToSpawn--;
			if (mob != null) {
				addMobToCreate(mob);
				mobsToPlace.add(mob);
			}

			//chance to add a second mob to this room, except on floor 1
			if (Dungeon.depth() > 1 && mobsToSpawn > 0 && Random.Int(4) == 0){
				Mob second = createMob();
				mobsToSpawn--;
				if (second != null) {
					addMobToCreate(second);
					mobsToPlace.add(second);
				}
			}
		}
	}

	@Override
	protected void placeMobs() {
		if (rooms == null || mobsToPlace.isEmpty()) return;

		ArrayList<Room> stdRooms = new ArrayList<>();
		for (Room room : rooms) {
			if (room instanceof StandardRoom && room != roomEntrance) {
				for (int i = 0; i < ((StandardRoom) room).sizeCat.roomValue; i++) {
					stdRooms.add(room);
				}
			}
		}
		Random.shuffle(stdRooms);
		if (stdRooms.isEmpty()) return;
		Iterator<Room> stdRoomIter = stdRooms.iterator();

		for (Mob mob : mobsToPlace) {
			if (!stdRoomIter.hasNext()) {
				stdRoomIter = stdRooms.iterator();
			}
			Room roomToSpawn = stdRoomIter.next();

			int tries = 1_000;
			do {
				mob.pos = pointToCell(roomToSpawn.random());
				tries--;
			} while (tries >= 0 && (findMob(mob.pos) != null || !passable[mob.pos] || solid[mob.pos] || mob.pos == exit
					|| (!openSpace[mob.pos] && mob.properties().contains(Char.Property.LARGE))));

			if (tries >= 0) {
				mobs.add(mob);
			}
		}

		for (Mob m : mobs){
			if (map[m.pos] == Terrain.HIGH_GRASS || map[m.pos] == Terrain.FURROWED_GRASS) {
				map[m.pos] = Terrain.GRASS;
				losBlocking[m.pos] = false;
			}
		}
	}

	@Override
	public int randomRespawnCell( Char ch ) {
		int count = 0;
		int cell = -1;

		while (true) {

			if (++count > 30) {
				return -1;
			}

			Room room = randomRoom( StandardRoom.class );
			if (room == null || room == roomEntrance) {
				continue;
			}

			cell = pointToCell(room.random(1));
			if (!heroFOV[cell]
					&& Actor.findChar( cell ) == null
					&& passable[cell]
					&& !solid[cell]
					&& (!Char.hasProp(ch, Char.Property.LARGE) || openSpace[cell])
					&& room.canPlaceCharacter(cellToPoint(cell), this)
					&& cell != exit) {
				return cell;
			}

		}
	}
	
	@Override
	public int randomDestination( Char ch ) {
		
		int count = 0;
		int cell = -1;
		
		while (true) {
			
			if (++count > 30) {
				return -1;
			}
			
			Room room = Random.element( rooms );
			if (room == null) {
				continue;
			}

			ArrayList<Point> points = room.charPlaceablePoints(this);
			if (!points.isEmpty()){
				cell = pointToCell(Random.element(points));
				if (passable[cell] && (!Char.hasProp(ch, Char.Property.LARGE) || openSpace[cell])) {
					return cell;
				}
			}
			
		}
	}
	
	@Override
	protected void createItems() {
		heapsToPlace.clear();
		specialRoomHeaps.clear();
		mimicsToPlace.clear();

		// drops 3/4/5 items 60%/30%/10% of the time
		int nItems = 3 + Random.chances(new float[]{6, 3, 1});

		if (feeling == Feeling.LARGE){
			nItems += 2;
		}

		try (Rng.Scope lv = Rng.nextSubstream()) {
			for (int i = 0; i < nItems; i++) {

				Item toDrop = Generator.random();
				if (toDrop == null) continue;

				Heap.Type type;
				switch (Random.Int(20)) {
					case 0:
						type = Heap.Type.SKELETON;
						break;
					case 1:
					case 2:
					case 3:
					case 4:
						//基础宝箱怪概率为 1/20（case 5），普通宝箱为 4/20
						//所以每 +1 倍宝箱怪生成率，折算为此处 25% 的概率
						//（拟态怪之牙饰品，实现见 MimicTooth）
						if (Random.Float() < (MimicTooth.mimicChanceMultiplier() - 1f) / 4f) {
							addMimicForPlacement(Mimic.spawnAt(-1, toDrop));
							continue;
						}
						type = Heap.Type.CHEST;
						break;
					case 5:
						if (Dungeon.depth() > 1) {
							addMimicForPlacement(Mimic.spawnAt(-1, toDrop));
							continue;
						}
						type = Heap.Type.CHEST;
						break;
					default:
						type = Heap.Type.HEAP;
						break;
				}

				if ((toDrop instanceof Artifact && Random.Int(2) == 0) ||
						(toDrop.isUpgradable() && Random.Int(4 - toDrop.level()) == 0)) {

					//拟态怪之牙饰品：增加金宝箱怪生成概率（实现见 MimicTooth）
					float mimicChance = 1 / 10f * MimicTooth.mimicChanceMultiplier();
					if (Dungeon.depth() > 1 && Random.Float() < mimicChance) {
						addMimicForPlacement(Mimic.spawnAt(-1, toDrop, GoldenMimic.class));
					} else {
						Heap heap = createHeap(toDrop, Heap.Type.LOCKED_CHEST, Heap.Room.NONE);
						addHeapForPlacement(heap);
						addItemToSpawn(new GoldenKey(Dungeon.depth()));
					}
				} else {
					Heap heap = createHeap(toDrop, type, Heap.Room.NONE);
					if (type == Heap.Type.SKELETON) {
						heap.setHauntedIfCursed();
					}
					addHeapForPlacement(heap);
				}
			}
		}

		//这里不再另开一条楼层流：外层 create() 已经用 Rng.levelStream(levelDepth, branch) 起流，
		//全程只依赖 seedForDepth，天然不受持有物/meta/天赋影响（这正是原来那条包裹注释的目的）。
		//若在此再开一条同种子的楼层流，会和上层的子流撞种——同一层里出现两条轨迹相同的随机序列。
		createItemsCore();
		try (Rng.Scope s2 = Rng.nextSubstream()) {
			extraSpyglassLoot();
		}

		//黑檀拟态怪：本体与携带奖励在声明阶段生成，落点留给 placeItems（依赖已落位的地图）
		if (Random.Float() < MimicTooth.ebonyMimicChance()) {
			pendingEbonyMimic = Mimic.spawnAt( -1, new ArrayList<Item>(), EbonyMimic.class );
			addMobToCreate( pendingEbonyMimic );
		}
	}

	private void createItemsCore() {

		Item item;
		try (Rng.Scope lv = Rng.nextSubstream()) {
			item = Bones.get();
			if (item != null) {
				Heap heap = createHeap(item, Heap.Type.REMAINS, Heap.Room.NONE);
				heap.setHauntedIfCursed();
				addHeapForPlacement(heap);
			}
		}

		try (Rng.Scope lv = Rng.nextSubstream()) {
			DriedRose rose = Dungeon.hero().belongings.getItem(DriedRose.class);
			if (rose != null && rose.isIdentified() && !rose.cursed) {
				//aim to drop 1 petal every 2 floors
				int petalsNeeded = (int) Math.ceil((float) ((Dungeon.depth() / 2) - rose.droppedPetals) / 3);

				for (int i = 1; i <= petalsNeeded; i++) {
					//the player may miss a single petal and still max their rose.
					if (rose.droppedPetals < 11) {
						Heap heap = createHeap(new DriedRose.Petal(), Heap.Type.HEAP, Heap.Room.NONE);
						addHeapForPlacement(heap);
						rose.droppedPetals++;
					}
				}
			}
		}

		CounterBuff dropped;

		try (Rng.Scope lv = Rng.nextSubstream()) {
			dropped = Dungeon.hero().buff(Talent.CachedRationsDropped.class);
			//cached rations try to drop in a special room on floors 2/3/4/6/7/8, to a max of 4/6
			if (dropped != null) {
				if (dropped.count() > 0) {
					Heap heap = createHeap(new SmallRation(), Heap.Type.CHEST, Heap.Room.NONE);
					specialRoomHeaps.add(heap);
					heapsCreating.add(heap);
					dropped.countDown(1);
					if (dropped.count() <= 0)
						dropped.detach();
				}
			}
		}
		try (Rng.Scope lv = Rng.nextSubstream()) {
			dropped = Dungeon.hero().buff(Talent.ZongziDropped.class);
			if (dropped != null) {
				if (dropped.count() > 0) {
					Heap heap = createHeap(new SugarZongzi(), Heap.Type.CHEST, Heap.Room.NONE);
					specialRoomHeaps.add(heap);
					heapsCreating.add(heap);
					dropped.countDown(1);
					if (dropped.count() <= 0)
						dropped.detach();
				}
			}
		}

		try (Rng.Scope lv = Rng.nextSubstream()) {
			if (!Dungeon.isSearch()) {
				//guide pages
				Collection<String> allPages = Document.ADVENTURERS_GUIDE.pageNames();
				ArrayList<String> missingPages = new ArrayList<>();
				for (String page : allPages) {
					if (!Document.ADVENTURERS_GUIDE.isPageFound(page)) {
						missingPages.add(page);
					}
				}

				//a total of 6 pages drop randomly, the rest are specially dropped or are given at the start
				missingPages.remove(Document.GUIDE_SEARCHING);

				//chance to find a page is 0/25/50/75/100% for floors 1/2/3/4/5+
				float dropChance = 0.25f * (Dungeon.depth() - 1);
				if (!missingPages.isEmpty() && Random.Float() < dropChance) {
					GuidePage p = new GuidePage();
					p.page(missingPages.get(0));
					addHeapForPlacement(createHeap(p, Heap.Type.HEAP, Heap.Room.NONE));
				}
			}
		}
	}

	@Override
	protected void placeItems() {
		//1. 通用物品堆：随机落点（每个落点独立随机流）
		for (Heap heap : heapsToPlace) {
			int cell = randomDropCellInSubstream();
			if (cell < 0) continue;
			clearGrass(cell);
			placeCreatedHeap(heap, cell);
		}

		//2. 拟态怪：与物品同样落点，落点后加入 mobs
		for (Mob mimic : mimicsToPlace) {
			int cell = randomDropCellInSubstream();
			if (cell < 0) continue;
			clearGrass(cell);
			mimic.pos = cell;
			mobs.add(mimic);
		}

		//3. 特殊房间定向物品（天赋干粮/粽子）
		for (Heap heap : specialRoomHeaps) {
			int cell = -1;
			try (Rng.Scope s = Rng.nextSubstream()) {
				int tries = 100;
				boolean valid;
				do {
					cell = randomDropCell(SpecialRoom.class);
					valid = cell != -1 && !(room(cell) instanceof SecretRoom)
							&& !(room(cell) instanceof ShopRoom)
							&& map[cell] != Terrain.EMPTY_SP
							&& map[cell] != Terrain.WATER
							&& map[cell] != Terrain.PEDESTAL;
				} while (tries-- > 0 && !valid);
				if (!valid) cell = -1;
			}
			if (cell < 0) continue;
			clearGrass(cell);
			placeCreatedHeap(heap, cell);
		}

		//4. itemsToSpawn：普通落点（含房间预生成与自身固定物品）
		for (Item item : itemsToSpawn) {
			int cell;
			try (Rng.Scope s = Rng.nextSubstream()) {
				cell = randomDropCell();
			}
			if (cell < 0) continue;

			if (item instanceof TrinketCatalyst) {
				drop(item, cell).type = Heap.Type.LOCKED_CHEST;
				int keyCell;
				try (Rng.Scope s = Rng.nextSubstream()) {
					keyCell = randomDropCell();
				}
				if (keyCell >= 0) {
					drop(new GoldenKey(Dungeon.depth()), keyCell).type = Heap.Type.HEAP;
					clearGrass(keyCell);
				}
			} else {
				drop(item, cell).type = Heap.Type.HEAP;
			}
			clearGrass(cell);
		}

		//5. 黑檀拟态怪：本体与奖励已预生成，这里只选落点（依赖已落位的堆与门）
		try (Rng.Scope s = Rng.nextSubstream()) {
			ebonyMimic();
		}
	}

	@Override
	protected void materializeForSearch() {
		//查种模式：落位阶段不执行，这里把尚未落位的 itemsToSpawn 投影成可读的堆。
		//投影必须保住正式局的容器语义，否则查种会漏报（例如把上锁宝箱报成普通堆）：
		// - 饰品催化剂在正式局是"上锁宝箱 + 额外一把金钥匙"，这里同样投影锁箱并补一把钥匙。
		if (itemsToSpawn != null) {
			for (Item item : itemsToSpawn) {
				if (item instanceof TrinketCatalyst) {
					addHeapToCreate(createHeap(item, Heap.Type.LOCKED_CHEST, Heap.Room.NONE));
					addHeapToCreate(createHeap(new GoldenKey(Dungeon.depth()), Heap.Type.HEAP, Heap.Room.NONE));
				} else {
					addHeapToCreate(createHeap(item, Heap.Type.HEAP, Heap.Room.NONE));
				}
			}
			itemsToSpawn.clear();
		}

		//以下内容在查种侧是有意不投影的，留注以便日后核对：
		// - mimicsToPlace：createItems 阶段已同步登记进 mobsCreating，查种直接可读（含 Mimic.items 战利品）；
		// - specialRoomHeaps：房间 createContents 阶段已 addHeapToCreate，重复投影会变成两份；
		// - ebonyMimic / GoldenMimic 等落位产物：依赖真实地形与已落位的堆，正式局也未必生成，不参与查种。
	}

	private void addHeapForPlacement(Heap heap){
		if (heap == null) return;
		heapsCreating.add(heap);
		heapsToPlace.add(heap);
	}

	/** 拟态怪：既要进落位队列（paint 后找格子），也要进预生成列表（查种读取）。 */
	private void addMimicForPlacement(Mob mimic){
		if (mimic == null) return;
		mimicsToPlace.add(mimic);
		//Mimic.spawnAt 不会把自己注册进 level.mobs，所以这里登记不会导致正式局重复放置；
		//正式局落位仍由 placeItems 独占（mobs.add），查种则从 mobsCreating 读到它。
		addMobToCreate(mimic);
	}

	private int randomDropCellInSubstream(){
		try (Rng.Scope s = Rng.nextSubstream()) {
			return randomDropCell();
		}
	}

	private void clearGrass(int cell){
		if (map[cell] == Terrain.HIGH_GRASS || map[cell] == Terrain.FURROWED_GRASS) {
			map[cell] = Terrain.GRASS;
			losBlocking[cell] = false;
		}
	}

	private void ebonyMimic() {
		if (pendingEbonyMimic != null) {
			ArrayList<Integer> candidateCells = new ArrayList<>();
			if (Random.Int(2) == 0) {
				for (Heap h : heaps.valueList()) {
					if (h.type == Heap.Type.HEAP
							&& !(room(h.pos) instanceof SpecialRoom)
							&& findMob(h.pos) == null) {
						candidateCells.add(h.pos);
					}
				}
			}

			if (candidateCells.isEmpty()) {
				if (Random.Int(5) == 0 && findMob(exit) == null) {
					candidateCells.add(exit);
				} else {
					for (int i = 0; i < length(); i++) {
						if (map[i] == Terrain.DOOR && findMob(i) == null) {
							candidateCells.add(i);
						}
					}
				}
			}

			//候选可能为空（整层没有可替换的普通堆、也没有空闲门可用），
			//Random.element 对空列表返回 null，直接拆箱会 NPE，因此先早退
			if (candidateCells.isEmpty()) candidateCells.add(exit);

			int pos = Random.element(candidateCells);
			pendingEbonyMimic.pos = pos;
			mobs.add(pendingEbonyMimic);
			pendingEbonyMimic = null;
		}

	}

	private void extraSpyglassLoot() {
		for (int i = 0; i < CrackedSpyglass.extraLootChance(); i++) {
			Heap heap = createHeap(Generator.randomUsingDefaults(), Heap.Type.HEAP, Heap.Room.Glass);
			heap.opacityReroll();
			addHeapForPlacement(heap);
		}
	}
	
	public ArrayList<Room> rooms() {
		return new ArrayList<>(rooms);
	}
	
	//FIXME pit rooms shouldn't be problematic enough to warrant this
	public boolean hasPitRoom(){
		for (Room r : rooms) {
			if (r instanceof PitRoom) {
				return true;
			}
		}
		return false;
	}
	
	public Room randomRoom( Class<?extends Room> type ) {
		Random.shuffle( rooms );
		for (Room r : rooms) {
			if (type.isInstance(r)) {
				return r;
			}
		}
		return null;
	}
	@SuppressWarnings("unchecked")
	public <T extends Room> T getRoom( Class<T> type){
		for (Room r : rooms)
			if (type.isInstance(r))
				return (T) r;
		return null;
	}
	
	public Room room( int pos ) {
		for (Room room : rooms) {
			if (room.inside( cellToPoint(pos) )) {
				return room;
			}
		}
		
		return null;
	}

	protected int randomDropCell(){
		return randomDropCell(StandardRoom.class);
	}
	
	protected int randomDropCell( Class<?extends Room> roomType ) {
		int tries = 100;
		while (tries-- > 0) {
			Room room = randomRoom( roomType );
			if (room == null){
				return -1;
			}
			if (room != roomEntrance) {
				int pos = pointToCell(room.random());
				if (passable[pos] && !solid[pos]
						&& pos != exit
						&& heaps.get(pos) == null
						&& findMob(pos) == null) {
					
					Trap t = traps.get(pos);
					
					//items cannot spawn on traps which destroy items
					if (t == null ||
							! (t instanceof BurningTrap || t instanceof BlazingTrap
							|| t instanceof ChillingTrap || t instanceof FrostTrap
							|| t instanceof ExplosiveTrap || t instanceof DisintegrationTrap)) {
						
						return pos;
					}
				}
			}
		}
		return -1;
	}
	
	@Override
	public int fallCell( boolean fallIntoPit ) {
		if (fallIntoPit) {
			for (Room room : rooms) {
				if (room instanceof PitRoom) {
					int result;
					do {
						result = pointToCell(room.random());
					} while (traps.get(result) != null
							|| findMob(result) != null
							|| heaps.get(result) != null);
					return result;
				}
			}
		}
		
		return super.fallCell( false );
	}
	@Override
	public void storeInBundle( Bundle bundle ) {
		super.storeInBundle( bundle );
		bundle.put( ROOMS, rooms );
	}
	private static final String ROOMS = "rooms";

	@Override
	public void restoreFromBundle( Bundle bundle ) {
		super.restoreFromBundle( bundle );
		
		rooms = bundle.getArrayList(ROOMS, Room.class);
		for (Room r : rooms) {
			r.onLevelLoad( this );
			if (r.isEntrance()){
				roomEntrance = r;
			} else if (r.isExit()){
				roomExit = r;
			}
		}
	}
	
}
