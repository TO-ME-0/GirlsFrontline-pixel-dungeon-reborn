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
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Mimic;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Mob;
import com.shatteredpixel.shatteredpixeldungeon.items.Gold;
import com.shatteredpixel.shatteredpixeldungeon.items.Heap;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.keys.IronKey;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.MimicTooth;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.TrinketCatalyst;
import com.shatteredpixel.shatteredpixeldungeon.levels.Level;
import com.shatteredpixel.shatteredpixeldungeon.levels.Terrain;
import com.shatteredpixel.shatteredpixeldungeon.levels.painters.Painter;
import com.watabou.utils.Random;

import java.util.ArrayList;

public class TreasuryRoom extends SpecialRoom {

	//预生成表里奖励堆在前、金币堆在后；记录奖励堆数量用于绘制时切分（仅布局元数据）
	private int rewardCount;

	@Override
	public void createContents( Level level ) {
		rewardCount = 0;

		Heap.Type heapType = Random.Int( 2 ) == 0 ? Heap.Type.CHEST : Heap.Type.HEAP;

		int n = Random.IntRange( 2, 3 );
		for (int i=0; i < n; i++) {
			Item item = level.findPrizeItem(TrinketCatalyst.class);
			if (item == null) item = new Gold().random();

			//拟态怪之牙饰品：增加宝箱怪生成概率（实现见 MimicTooth）
			float mimicChance = 1/5f * MimicTooth.mimicChanceMultiplier();
			if (heapType == Heap.Type.CHEST && Dungeon.depth() > 1 && Random.Float() < mimicChance){
				level.addMobToCreate( Mimic.spawnAt(-1, item) );
			} else {
				Heap heap = level.createHeap( item, heapType, Heap.Room.NONE );
				level.addHeapToCreate( heap );
				rewardCount++;
			}
		}

		if (heapType == Heap.Type.HEAP) {
			for (int i=0; i < 6; i++) {
				Heap heap = level.createHeap( new Gold( Random.IntRange( 5, 12 ) ), Heap.Type.HEAP, Heap.Room.NONE );
				level.addHeapToCreate( heap );
			}
		}

		level.addItemToSpawn( new IronKey( Dungeon.depth() ) );
	}

	public void paint( Level level ) {
		
		Painter.fill( level, this, Terrain.WALL );
		Painter.fill( level, this, 1, Terrain.EMPTY );
		
		Painter.set( level, center(), Terrain.STATUE );
		
		ArrayList<Heap> heaps = level.createdHeaps(this);

		for (int i = 0; i < rewardCount; i++) {
			Heap heap = heaps.get(i);
			int pos;
			do {
				pos = level.pointToCell(random());
			} while (level.map[pos] != Terrain.EMPTY || level.heaps.get( pos ) != null || level.findMob(pos) != null);
			level.placeCreatedHeap( heap, pos );
		}

		for (Mob mimic : level.createdMobs(this)) {
			int pos;
			do {
				pos = level.pointToCell(random());
			} while (level.map[pos] != Terrain.EMPTY || level.heaps.get( pos ) != null || level.findMob(pos) != null);
			mimic.pos = pos;
			level.mobs.add( mimic );
		}

		for (int i = rewardCount; i < heaps.size(); i++) {
			Heap heap = heaps.get(i);
			int pos;
			do {
				pos = level.pointToCell(random());
			} while (level.map[pos] != Terrain.EMPTY);
			level.placeCreatedHeap( heap, pos );
		}
		
		entrance().set( Door.Type.LOCKED );
	}
}
