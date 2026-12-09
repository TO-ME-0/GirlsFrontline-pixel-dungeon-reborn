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
import com.shatteredpixel.shatteredpixeldungeon.Challenges;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.items.Heap;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.Torch;
import com.shatteredpixel.shatteredpixeldungeon.items.quest.VaultBeacon;
import com.shatteredpixel.shatteredpixeldungeon.levels.Level;
import com.shatteredpixel.shatteredpixeldungeon.levels.Terrain;
import com.shatteredpixel.shatteredpixeldungeon.levels.painters.Painter;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.Room;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.quest.AmbitiousImpRoom;
import com.shatteredpixel.shatteredpixeldungeon.levels.triggers.VaultExitTrigger;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.tiles.CustomTilemap;
import com.shatteredpixel.shatteredpixeldungeon.tiles.custom.Carpet;
import com.watabou.noosa.Tilemap;
import com.watabou.utils.Point;
import com.watabou.utils.Random;

import java.util.ArrayList;

public class VaultEntranceRoom extends VaultRoom {

	//预生成槽位元数据：本房间按 [减偏移, 中心, 加偏移] 三槽落位，无物品（无火把）的槽位下标，-1 表示三槽都有
	private int missingSlot = -1;

	//reborn 的 Point 无静态 distance，本地补欧氏距离（与 4.0 Point.distance 一致）
	private static float pointDist(Point a, Point b){
		float dx = a.x - b.x;
		float dy = a.y - b.y;
		return (float)Math.sqrt(dx*dx + dy*dy);
	}

	@Override
	public void createContents( Level level ) {
		boolean addTorch = Dungeon.isChallenged(Challenges.DARKNESS);
		Item[] items = new Item[3];
		int torchSlot;
		switch (Random.Int(3)){
			case 0:
				items[0] = addTorch ? new Torch() : null;
				items[1] = new VaultBeacon();
				items[2] = new VaultBeacon();
				torchSlot = 0;
				break;
			case 1:
				items[0] = new VaultBeacon();
				items[1] = addTorch ? new Torch() : null;
				items[2] = new VaultBeacon();
				torchSlot = 1;
				break;
			case 2: default:
				items[0] = new VaultBeacon();
				items[1] = new VaultBeacon();
				items[2] = addTorch ? new Torch() : null;
				torchSlot = 2;
				break;
		}
		missingSlot = addTorch ? -1 : torchSlot;

		for (Item item : items){
			if (item != null){
				level.addHeapToCreate( level.createHeap( item, Heap.Type.HEAP, Heap.Room.NONE ) );
			}
		}
	}

	@Override
	public void paint(Level level) {
		Painter.fill( level, this, Terrain.WALL);
		Painter.fill( level, this, 2, Terrain.EMPTY );

		Point c = center();

		Painter.set(level, c.x-3, c.y-3, Terrain.WALL);
		Painter.set(level, c.x+3, c.y-3, Terrain.WALL);
		Painter.set(level, c.x-3, c.y+3, Terrain.WALL);
		Painter.set(level, c.x+3, c.y+3, Terrain.WALL);

		for (Room.Door door : connected.values()) {
			door.set( Room.Door.Type.REGULAR );
			Painter.drawInside(level, this, door, 3, Terrain.EMPTY);
		}

		Painter.set(level, c.x-2, c.y-2, Terrain.REGION_DECO);
		Painter.set(level, c.x+2, c.y-2, Terrain.REGION_DECO);
		Painter.set(level, c.x-2, c.y+2, Terrain.REGION_DECO);
		Painter.set(level, c.x+2, c.y+2, Terrain.REGION_DECO);

		Painter.fill( level, left+2, top+4, 7, 3, Terrain.CUSTOM_DECO_EMPTY);
		Painter.fill( level, left+4, top+2, 3, 7, Terrain.CUSTOM_DECO_EMPTY);

		Carpet carpet = new Carpet();
		carpet.setRect(left+2, top+4, 7, 3);
		level.customTiles.add(carpet);

		carpet = new Carpet();
		carpet.setRect(left+4, top+2, 3, 7);
		level.customTiles.add(carpet);

		QuestEntranceInternal vis = new QuestEntranceInternal();
		vis.pos(c.x - 1, c.y - 1);
		level.customTiles.add(vis);

		AmbitiousImpRoom.WallBanners vis2 = new AmbitiousImpRoom.WallBanners();
		vis2.pos(left+2, top+1);
		level.customTerrain.add(vis2);

		ArrayList<Point> pedestalCandidates = new ArrayList<>();
		pedestalCandidates.add(new Point(left+2, c.y));
		pedestalCandidates.add(new Point(right-2, c.y));
		pedestalCandidates.add(new Point(c.x, top+2));
		pedestalCandidates.add(new Point(c.x, bottom-2));

		Point furthest = null;
		float furthestDist = 0;
		for (Point p : pedestalCandidates){
			float dist = 0;
			for (Door d : connected.values()){
				dist += pointDist(p, d);
			}
			if (furthest == null || dist > furthestDist){
				furthest = p;
				furthestDist = dist;
			}
		}

		//底座暂时停用，和新地毯搭配起来不好看
		//Painter.set(level, furthest, Terrain.PEDESTAL);

		int ofs = 0;
		if (furthest.x == c.x){
			//Painter.fill(level, furthest.x-1, furthest.y, 3, 1, Terrain.PEDESTAL);
			ofs = 1;
		} else {
			//Painter.fill(level, furthest.x, furthest.y-1, 1, 3, Terrain.PEDESTAL);
			ofs = level.width();
		}

		int centerCell = level.pointToCell(furthest);
		//从房间预生成表取用；跳过无物品的空槽，保持原三槽落位
		ArrayList<Heap> entranceHeaps = level.createdHeaps(this);
		int slot = 0;
		for (Heap heap : entranceHeaps){
			while (slot == missingSlot) slot++;
			if (slot > 2) break;
			int cell = centerCell;
			if (slot == 0) cell = centerCell - ofs;
			else if (slot == 2) cell = centerCell + ofs;
			level.placeCreatedHeap( heap, cell );
			slot++;
		}

		int entrance;
		do {
			entrance = level.pointToCell(center());
		} while (level.findMob(entrance) != null);

		//供 switchLevel 落点解析（-1 → level.entrance）与重生定位，参照 MineEntrance
		level.entrance = entrance;

		//reborn 不用 LevelTransition 踩踏传送，改用触发器（参照 BlacksmithRoom 的矿洞出口）
		level.placeTrigger(new VaultExitTrigger().create(entrance));
	}

	@Override
	public boolean isEntrance() {
		return true;
	}

	@Override
	public boolean canConnect(Point p) {
		return (p.x > left+1 && p.x < right-1) || (p.y > top+1 && p.y < bottom-1);
	}

	public static class QuestEntranceInternal extends CustomTilemap {

		{
			texture = Assets.Environment.CITY_QUEST;

			tileW = tileH = 3;
		}

		//贴图已拉伸为 384x384（24px 地块）
		final int TEX_WIDTH = 384;

		@Override
		public Tilemap create() {
			Tilemap v = super.create();
			v.map(mapSimpleImage(8, 1, TEX_WIDTH), 3);
			return v;
		}

		//TODO 这里的最终视觉与文本待定

		@Override
		public String name(int tileX, int tileY) {
			return Messages.get(this, "name");
		}

		@Override
		public String desc(int tileX, int tileY) {
			return Messages.get(this, "desc");
		}

	}
}
