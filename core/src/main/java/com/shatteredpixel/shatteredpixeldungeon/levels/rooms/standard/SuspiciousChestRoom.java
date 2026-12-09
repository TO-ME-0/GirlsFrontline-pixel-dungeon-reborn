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

package com.shatteredpixel.shatteredpixeldungeon.levels.rooms.standard;

import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Mimic;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Mob;
import com.shatteredpixel.shatteredpixeldungeon.items.Gold;
import com.shatteredpixel.shatteredpixeldungeon.items.Heap;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.MimicTooth;
import com.shatteredpixel.shatteredpixeldungeon.levels.Level;
import com.shatteredpixel.shatteredpixeldungeon.levels.Terrain;
import com.shatteredpixel.shatteredpixeldungeon.levels.painters.Painter;
import com.watabou.utils.Random;

import java.util.ArrayList;

public class SuspiciousChestRoom extends StandardRoom {

	@Override
	public int minWidth() {
		return Math.max(5, super.minWidth());
	}

	@Override
	public int minHeight() {
		return Math.max(5, super.minHeight());
	}

	@Override
	public void createContents(Level level) {
		Item i = level.findPrizeItem();

		if ( i == null ){
			i = new Gold().random();
		}

		//拟态怪之牙饰品：增加宝箱怪生成概率（实现见 MimicTooth）
		float mimicChance = 1/3f * MimicTooth.mimicChanceMultiplier();
		if (Random.Float() < mimicChance) {
			level.addMobToCreate(Mimic.spawnAt(-1, i));
		} else {
			level.addHeapToCreate(level.createHeap(i, Heap.Type.CHEST, Heap.Room.NONE));
		}
	}

	@Override
	public void paint(Level level) {
		Painter.fill( level, this, Terrain.WALL );
		Painter.fill( level, this, 1 , Terrain.EMPTY );

		for (Door door : connected.values()) {
			door.set( Door.Type.REGULAR );
		}

		int center = level.pointToCell(center());

		Painter.set(level, center, Terrain.PEDESTAL);

		//从房间预生成表取用：拟态怪或宝箱二者只会有一份
		ArrayList<Mob> mobs = level.createdMobs(this);
		ArrayList<Heap> heaps = level.createdHeaps(this);
		if (!mobs.isEmpty()) {
			Mob mimic = mobs.get(0);
			mimic.pos = center;
			level.mobs.add(mimic);
		} else if (!heaps.isEmpty()) {
			level.placeCreatedHeap(heaps.get(0), center);
		}
	}
}
