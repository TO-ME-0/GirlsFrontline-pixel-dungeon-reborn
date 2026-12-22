/*
 * Pixel Dungeon
 * Copyright (C) 2012-2015 Oleg Dolya
 *
 * Shattered Pixel Dungeon
 * Copyright (C) 2014-2026 Evan Debenham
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

package com.shatteredpixel.shatteredpixeldungeon.levels.rooms.quest.vault;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.Imp;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.quest.vault.VaultBossElemental;
import com.shatteredpixel.shatteredpixeldungeon.items.Heap;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.quest.ImpStatue;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.Ring;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.Wand;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.MagesStaff;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.MeleeWeapon;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.MissileWeapon;
import com.shatteredpixel.shatteredpixeldungeon.levels.Level;
import com.shatteredpixel.shatteredpixeldungeon.levels.Terrain;
import com.shatteredpixel.shatteredpixeldungeon.levels.painters.Painter;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.Room;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.special.SpecialRoom;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.standard.EmptyRoom;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.P7Sprite;
import com.shatteredpixel.shatteredpixeldungeon.tiles.CustomTilemap;
import com.shatteredpixel.shatteredpixeldungeon.tiles.DungeonTileSheet;
import com.shatteredpixel.shatteredpixeldungeon.tiles.custom.Carpet;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndTitledMessage;
import com.watabou.noosa.Game;
import com.watabou.noosa.Image;
import com.watabou.noosa.Tilemap;
import com.watabou.noosa.audio.Sample;
import com.watabou.utils.Bundle;
import com.watabou.utils.Callback;
import com.watabou.utils.PathFinder;
import com.watabou.utils.Point;
import com.watabou.utils.Random;

import java.util.ArrayList;

public class VaultFinalRoom extends SpecialRoom {

	@Override
	public int minWidth() {
		return 21;
	}

	@Override
	public int maxWidth() {
		return 21;
	}

	@Override
	public int minHeight() {
		return 21;
	}

	@Override
	public int maxHeight(){
		return 21;
	}

	@Override
	public boolean isExit() {
		return true;
	}

	@Override
	public boolean canConnect(Point p) {
		return (Math.abs(p.x - center().x) <= 5 || Math.abs(p.y - center().y) <= 5);
	}

	@Override
	public boolean canConnect(Room r) {
		if (r.isEntrance()){
			return false;
		}

		//与入口房之间必须至少隔 3 个房间
		for (Room r1 : r.connected.keySet()) {
			if (r1.isEntrance()){
				return false;
			}
			for (Room r2 : r1.connected.keySet()) {
				if (r2.isEntrance()){
					return false;
				}
				for (Room r3 : r2.connected.keySet()) {
					if (r3.isEntrance()){
						return false;
					}
				}
			}
		}

		return super.canConnect(r);
	}

	@Override
	public boolean canPlaceGrass(Point p) {
		return false;
	}

	@Override
	public boolean canPlaceWater(Point p) {
		return false;
	}

	private Point entryDoor;
	private Point lockedDoor;

	@Override
	public void createContents( Level level ) {
		level.addHeapToCreate( level.createHeap( new ImpStatue(), Heap.Type.HEAP, Heap.Room.NONE ) );

		for (Item i : Imp.Quest.cur().rewardOptions){
			if (i == null) continue;
			level.addHeapToCreate( level.createHeap( i, Heap.Type.HEAP, Heap.Room.NONE ) );
		}
	}

	@Override
	public void paint(Level level) {
		Painter.fill( level, this, Terrain.WALL );
		Painter.fillEllipse( level, this, 5, Terrain.EMPTY_SP );

		Point c = center();

		MarkerTiles marker = new MarkerTiles();
		marker.pos(c.x-4, c.y-4);
		level.customTiles.add(marker);

		Door entrance = entrance();
		entrance.set( Door.Type.REGULAR );
		Room entry = new EmptyRoom();
		Room treasure = new EmptyRoom();;
		if (entrance.x == left) {
			entry.set(left + 1, top + 5, left + 3, bottom - 5);
			entryDoor = new Point(left+4, c.y);
			treasure.set(right - 3,  top + 3, right - 1, bottom - 3);
			lockedDoor = new Point(right-4, c.y);
		} else if (entrance.x == right){
			treasure.set(left + 1, top + 3, left + 3, bottom - 3);
			lockedDoor = new Point(left+4, c.y);
			entry.set(right - 3,  top + 5, right - 1, bottom - 5);
			entryDoor = new Point(right-4, c.y);
		} else if (entrance.y == top) {
			entry.set(left + 5, top + 1, right-5, top + 3);
			entryDoor = new Point(c.x, top+4);
			treasure.set(left + 3, bottom - 3, right-3, bottom - 1);
			lockedDoor = new Point(c.x, bottom-4);
		} else {
			treasure.set(left + 3, top + 1, right-3, top + 3);
			lockedDoor = new Point(c.x, top+4);
			entry.set(left + 5, bottom - 3, right-5, bottom - 1);
			entryDoor = new Point(c.x, bottom-4);
		}

		Painter.set(level, entryDoor, Terrain.DOOR);
		Painter.set(level, lockedDoor, Terrain.LOCKED_DOOR);
		Painter.fill(level, entry, Terrain.CUSTOM_DECO_EMPTY);

		Carpet carpet = new Carpet();
		carpet.setRect(entry.left, entry.top, entry.width(), entry.height());
		level.customTiles.add(carpet);

		ArrayList<Integer> treasureSpots = new ArrayList<>();

		if (entry.width() > entry.height()){
			Painter.set(level, entry.left+1, entry.top+1, Terrain.REGION_DECO);
			carpet.overrideTile(level, entry.left+1, entry.top+1, Carpet.CITY_PEDESTAL);
			Painter.set(level, entry.left+3, entry.top+1, Terrain.REGION_DECO);
			carpet.overrideTile(level, entry.left+3, entry.top+1, Carpet.CITY_PEDESTAL);
			Painter.set(level, entry.left+7, entry.top+1, Terrain.REGION_DECO);
			carpet.overrideTile(level, entry.left+7, entry.top+1, Carpet.CITY_PEDESTAL);
			Painter.set(level, entry.left+9, entry.top+1, Terrain.REGION_DECO);
			carpet.overrideTile(level, entry.left+9, entry.top+1, Carpet.CITY_PEDESTAL);

			treasureSpots.add(treasure.left+1 + (treasure.top+1)*level.width());
			treasureSpots.add(treasure.left+3 + (treasure.top+1)*level.width());
			treasureSpots.add(treasure.left+5 + (treasure.top+1)*level.width());
			treasureSpots.add(treasure.left+7 + (treasure.top+1)*level.width());
			treasureSpots.add(treasure.left+9 + (treasure.top+1)*level.width());
			treasureSpots.add(treasure.left+11 + (treasure.top+1)*level.width());
			treasureSpots.add(treasure.left+13 + (treasure.top+1)*level.width());
		} else {
			Painter.set(level, entry.left+1, entry.top+1, Terrain.REGION_DECO);
			carpet.overrideTile(level, entry.left+1, entry.top+1, Carpet.CITY_PEDESTAL);
			Painter.set(level, entry.left+1, entry.top+3, Terrain.REGION_DECO);
			carpet.overrideTile(level, entry.left+1, entry.top+3, Carpet.CITY_PEDESTAL);
			Painter.set(level, entry.left+1, entry.top+7, Terrain.REGION_DECO);
			carpet.overrideTile(level, entry.left+1, entry.top+7, Carpet.CITY_PEDESTAL);
			Painter.set(level, entry.left+1, entry.top+9, Terrain.REGION_DECO);
			carpet.overrideTile(level, entry.left+1, entry.top+9, Carpet.CITY_PEDESTAL);

			treasureSpots.add(treasure.left+1 + (treasure.top+1)*level.width());
			treasureSpots.add(treasure.left+1 + (treasure.top+3)*level.width());
			treasureSpots.add(treasure.left+1 + (treasure.top+5)*level.width());
			treasureSpots.add(treasure.left+1 + (treasure.top+7)*level.width());
			treasureSpots.add(treasure.left+1 + (treasure.top+9)*level.width());
			treasureSpots.add(treasure.left+1 + (treasure.top+11)*level.width());
			treasureSpots.add(treasure.left+1 + (treasure.top+13)*level.width());
		}

		Painter.fill(level, treasure, Terrain.EMPTY_SP);

		for (int cell : treasureSpots){
			Painter.set(level, cell, Terrain.PEDESTAL);
		}

		//从房间预生成表取用；索引 0 为小恶魔雕像，其后为最终奖励
		ArrayList<Heap> createdHeaps = level.createdHeaps(this);
		//小恶魔雕像永远放中央
		level.placeCreatedHeap( createdHeaps.get(0), treasureSpots.remove(3) );

		Random.shuffle(treasureSpots);

		//基座只有 6 个：只摆最终奖励（rewardOptions 恒为 6 件），外围装备由各房间自行装载，不能当作最终奖励摆出
		for (int i = 1; i < createdHeaps.size(); i++){
			if (treasureSpots.isEmpty()) break;
			level.placeCreatedHeap( createdHeaps.get(i), treasureSpots.remove(0) );
		}
		//清空统一在 VaultLevel.build() 收尾：本房间的 paint 顺序不保证最后，
		//在这里 clear 会提前抹掉其他房间尚未装载的奖励/装备

		VaultTreasure vis = new VaultTreasure();
		vis.setRect(treasure.left, treasure.top-1, treasure.width(), treasure.height()+1);
		level.customTiles.add(vis);

	}

	private int warnState = 0;
	private boolean lockTriggered = false;

	public void processHeroStep(Hero hero){
		if (!lockTriggered){
			Point heroPos = Dungeon.level.cellToPoint(hero.pos);
			int distance = Math.max(Math.abs(heroPos.x - lockedDoor.x), Math.abs(heroPos.y - lockedDoor.y));
			//英雄离开时清除警告状态
			if (distance <= 3){
				int bossPoss = Dungeon.level.pointToCell(center());
				//if something is occupying the boss's space, try to put him in an adjacent cell
				if (Actor.findChar(bossPoss) != null){
					ArrayList<Integer> candidates = new ArrayList<>();
					for (int i : PathFinder.NEIGHBOURS8()){
						int newPos = bossPoss + i;
						if (Actor.findChar(newPos) == null && Dungeon.level.passable[newPos]){
							candidates.add(newPos);
						}
					}
					if (!candidates.isEmpty()){
						bossPoss = Random.element(candidates);
					}
				}
				Level.set(Dungeon.level.pointToCell(entryDoor), Terrain.LOCKED_DOOR);
				GameScene.updateMap(Dungeon.level.pointToCell(entryDoor));
				VaultBossElemental boss = new VaultBossElemental();
				boss.pos = bossPoss;
				GameScene.add(boss, 1);
				//延迟 1 回合入场，但先计算视野，防止开门就被突袭
				boss.fieldOfView = new boolean[Dungeon.level.length()];
				Dungeon.level.updateFieldOfView( boss, boss.fieldOfView );
				boss.aggro(Dungeon.hero());
				boss.sprite().turnTo(boss.pos, Dungeon.hero().pos);
				boss.setElementalForm(boss.curForm()); //重新设置默认形态以刷新粒子特效
				Dungeon.level.seal();
				lockTriggered = true;
			} else if (distance == 4 && warnState < 2) {
				GLog.n(Messages.get(VaultFinalRoom.class, "final_warning"));
				Sample.INSTANCE.play(Assets.Sounds.CHARGEUP);
				hero.interrupt();
				warnState = 2;
			} else if (distance >= 5 && warnState == 2){
				warnState = 1;
			} else if (distance <= 10 && warnState < 1){
				hero.interrupt();
				Game.runOnRenderThread(new Callback() {
					@Override
					public void call() {
						//检查英雄是否至少各有一件 T2 以上的：
						// 近战武器、投掷武器、护甲、法杖

						boolean[] prepCriteria = new boolean[4];
						for (Item i : Dungeon.hero().belongings){
							//+2 或更高的物品即为 T2 或 T3 金库战利品
							if (i.level() >= 2){
								if (i instanceof MagesStaff){
									if (((MagesStaff) i).wandClass() != null){
										prepCriteria[2] = true;
									}
								}
								else if (i instanceof MeleeWeapon) prepCriteria[0] = true;
								else if (i instanceof MissileWeapon) prepCriteria[1] = true;
								else if (i instanceof Armor) prepCriteria[2] = true;
								else if (i instanceof Wand) prepCriteria[3] = true;
							}
						}

						boolean prepared = true;
						for (Boolean b : prepCriteria){
							prepared = prepared && b;
						}

						if (!Imp.Quest.cur().mirrorUsed){
							prepared = false;
						}

						//若没有，则认为玩家很可能准备不足，给出警告
						if (!prepared) {
							GameScene.show(new WndTitledMessage(new P7Sprite(),
									Messages.titleCase(Messages.get(Imp.class, "name")),
									Messages.get(VaultFinalRoom.class, "imp_warning_unprepared")));
						} else {
							GameScene.show(new WndTitledMessage(new P7Sprite(),
									Messages.titleCase(Messages.get(Imp.class, "name")),
									Messages.get(VaultFinalRoom.class, "imp_warning_prepared")));
						}
					}
				});
				warnState = 1;
			} else if (distance > 12){
				warnState = 0;
			}
		} else if (Dungeon.level.locked){
			//英雄回到房内后重新封口，保持 BOSS 战的封闭（BOSS 死后楼层已解封，不再锁门）
			resealEntryDoor();
		}
	}

	public boolean elementalWasSummoned(){
		return lockTriggered;
	}

	//封印期间英雄若被传到房外（如旧版本的传送磁盘穿过了锁门），把入口门重新打开，
	//否则两扇门都锁死，BOSS 战就再也无法继续
	public void reopenEntryDoor(){
		int cell = Dungeon.level.pointToCell(entryDoor);
		if (Dungeon.level.map[cell] == Terrain.LOCKED_DOOR){
			Level.set(cell, Terrain.DOOR);
			GameScene.updateMap(cell);
		}
	}

	private void resealEntryDoor(){
		int cell = Dungeon.level.pointToCell(entryDoor);
		if (Dungeon.level.map[cell] == Terrain.DOOR){
			Level.set(cell, Terrain.LOCKED_DOOR);
			GameScene.updateMap(cell);
		}
	}

	public void unlock(){
		Level.set(Dungeon.level.pointToCell(entryDoor), Terrain.DOOR);
		GameScene.updateMap(Dungeon.level.pointToCell(entryDoor));
		Level.set(Dungeon.level.pointToCell(lockedDoor), Terrain.DOOR);
		GameScene.updateMap(Dungeon.level.pointToCell(lockedDoor));
		for (Heap h : Dungeon.level.heaps.valueList()){
			Item i = h.peek();
			//只有最终宝藏的戒指尚未鉴定等级
			if (i instanceof Ring && !i.levelKnown){
				i.identify(false);
			}
		}
	}

	private static final String ENTRY_DOOR_X = "entry_door_x";
	private static final String ENTRY_DOOR_Y = "entry_door_y";
	private static final String LOCKED_DOOR_X = "locked_door_x";
	private static final String LOCKED_DOOR_Y = "locked_door_y";
	private static final String WARN_STATE = "warn_state";
	private static final String LOCK_TRIGGERED = "lock_triggered";

	@Override
	public void storeInBundle(Bundle bundle) {
		super.storeInBundle(bundle);

		bundle.put(ENTRY_DOOR_X, entryDoor.x);
		bundle.put(ENTRY_DOOR_Y, entryDoor.y);

		bundle.put(LOCKED_DOOR_X, lockedDoor.x);
		bundle.put(LOCKED_DOOR_Y, lockedDoor.y);

		bundle.put(WARN_STATE, warnState);
		bundle.put(LOCK_TRIGGERED, lockTriggered);
	}

	@Override
	public void restoreFromBundle(Bundle bundle) {
		super.restoreFromBundle(bundle);

		entryDoor = new Point();
		entryDoor.x = bundle.getInt(ENTRY_DOOR_X);
		entryDoor.y = bundle.getInt(ENTRY_DOOR_Y);

		lockedDoor = new Point();
		lockedDoor.x = bundle.getInt(LOCKED_DOOR_X);
		lockedDoor.y = bundle.getInt(LOCKED_DOOR_Y);

		warnState = bundle.getInt(WARN_STATE);
		lockTriggered = bundle.getBoolean(LOCK_TRIGGERED);
	}

	public static class MarkerTiles extends CustomTilemap {

		{
			texture = Assets.Environment.CITY_QUEST;
			tileW = tileH = 9;
		}

		//贴图已拉伸为 384x384（24px 地块）
		final int TEX_WIDTH = 384;

		@Override
		public Tilemap create() {
			Tilemap v = super.create();
			v.map(mapSimpleImage(5, 4, TEX_WIDTH), 9);
			return v;
		}

		@Override
		public Image image(int tileX, int tileY) {
			//边缘不提供查看图像
			if (tileX == 0 || tileY == 0 || tileX == tileW-1 || tileY == tileH-1){
				return null;
			}
			//……边缘内缩 1 格的角落也不提供
			if ((tileX == 1 || tileX == tileW-2) && (tileY == 1 || tileY == tileH-2)){
				return null;
			}
			return super.image(tileX, tileY);
		}

		@Override
		public String name(int tileX, int tileY) {
			return Messages.get(this, "name");
		}

		@Override
		public String desc(int tileX, int tileY) {
			return Messages.get(this, "desc");
		}

		@Override
		public void restoreFromBundle(Bundle bundle) {
			super.restoreFromBundle(bundle);

			//BETA-4 之前的旧存档兼容
			if (tileW == 7){
				tileW = tileH = 9;
				tileX -= 1;
				tileY -= 1;
			}

		}
	}

	public static class VaultTreasure extends CustomTilemap {

		{
			texture = Assets.Environment.CITY_QUEST;
		}

		@Override
		public Tilemap create() {
			Tilemap v = super.create();
			int[] data = new int[tileW*tileH];

			for (int i = 0; i < data.length; i++){
				data[i] = -1;
				if (i < tileW) {
					if (i == 0)         data[i] = 5*16 + 4;
					if (i == tileW-1)   data[i] = 5*16 + 3;
				} else {
					int cell = tileX + Dungeon.level.width()*tileY;
					cell += i%tileW + (i/tileW)*Dungeon.level.width();
					if (Dungeon.level.map[cell] == Terrain.PEDESTAL){
						data[i] = 7*16 + 3;
					} else if (Dungeon.level.map[cell-Dungeon.level.width()] == Terrain.WALL
							|| Dungeon.level.map[cell-Dungeon.level.width()] == Terrain.WALL_DECO) {
						data[i] = 6 * 16 + 2;
						if (Dungeon.level.map[cell+1] == Terrain.WALL){
							data[i] += 1;
						} else if (Dungeon.level.map[cell-1] == Terrain.WALL){
							data[i] += 2;
						}
					} else {
						if (Dungeon.level.map[cell+1] == Terrain.WALL){
							data[i] = 6 * 16 + 0;
						} else if (Dungeon.level.map[cell-1] == Terrain.WALL){
							data[i] = 6 * 16 + 1;
						} else {
							//加 0 1 或 2
							data[i] = 7*16 + DungeonTileSheet.tileVariance[cell]/34;
						}
					}
				}
			}
			v.map(data, tileW);
			return v;
		}

		@Override
		public Image image(int tileX, int tileY) {
			if (tileY < 1){
				return null;
			}
			return super.image(tileX, tileY);
		}

		@Override
		public String desc(int tileX, int tileY) {
			int cell = tileX+this.tileX + (tileY+this.tileY)*Dungeon.level.width();
			if (Dungeon.level.map[cell] != Terrain.PEDESTAL){
				return Messages.get(this, "desc");
			} else {
				return super.desc(tileX, tileY);
			}
		}
	}
}