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

package com.shatteredpixel.shatteredpixeldungeon.levels.rooms.secret;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.items.Generator;
import com.shatteredpixel.shatteredpixeldungeon.items.Heap;
import com.shatteredpixel.shatteredpixeldungeon.items.keys.GoldenKey;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfLevitation;
import com.shatteredpixel.shatteredpixeldungeon.levels.Level;
import com.shatteredpixel.shatteredpixeldungeon.levels.Terrain;
import com.shatteredpixel.shatteredpixeldungeon.levels.painters.Painter;
import com.watabou.utils.Point;

import java.util.ArrayList;

public class SecretChestChasmRoom extends SecretRoom {

	@Override
	public void createContents(Level level) {
		//预生成表顺序：先 4 个宝箱（0-3），再 4 把金钥匙（4-7）
		for (int i = 0; i < 4; i++) {
			level.addHeapToCreate(level.createHeap(Generator.random(), Heap.Type.LOCKED_CHEST, Heap.Room.FOUR_GOLDEN));
		}

		for (int i = 0; i < 4; i++) {
			level.addHeapToCreate(level.createHeap(new GoldenKey(Dungeon.depth()), Heap.Type.HEAP, Heap.Room.NONE));
		}

		level.addItemToSpawn(new PotionOfLevitation());
	}
	
	//width and height are controlled here so that this room always requires 2 levitation potions
	
	@Override
	public int minWidth() {
		return 8;
	}
	
	@Override
	public int maxWidth() {
		return 9;
	}
	
	@Override
	public int minHeight() {
		return 8;
	}
	
	@Override
	public int maxHeight() {
		return 9;
	}
	
	@Override
	public void paint(Level level) {
		Painter.fill(level, this, Terrain.WALL);
		Painter.fill(level, this, 1, Terrain.CHASM);
		
		int chests = 0;

		//从房间预生成表取用：0-3 为宝箱，4-7 为金钥匙
		ArrayList<Heap> heaps = level.createdHeaps(this);

		Point p = new Point(left+3, top+3);
		Painter.set(level, p, Terrain.EMPTY_SP);
		level.placeCreatedHeap(heaps.get(0), level.pointToCell(p));
		if (level.heaps.get(level.pointToCell(p)) != null) chests++;

		p.x = right-3;
		Painter.set(level, p, Terrain.EMPTY_SP);
		level.placeCreatedHeap(heaps.get(1), level.pointToCell(p));
		if (level.heaps.get(level.pointToCell(p)) != null) chests++;

		p.y = bottom-3;
		Painter.set(level, p, Terrain.EMPTY_SP);
		level.placeCreatedHeap(heaps.get(2), level.pointToCell(p));
		if (level.heaps.get(level.pointToCell(p)) != null) chests++;

		p.x = left+3;
		Painter.set(level, p, Terrain.EMPTY_SP);
		level.placeCreatedHeap(heaps.get(3), level.pointToCell(p));
		if (level.heaps.get(level.pointToCell(p)) != null) chests++;

		p = new Point(left+1, top+1);
		Painter.set(level, p, Terrain.EMPTY_SP);
		if (chests > 0) {
			level.placeCreatedHeap(heaps.get(4), level.pointToCell(p));
			chests--;
		}

		p.x = right-1;
		Painter.set(level, p, Terrain.EMPTY_SP);
		if (chests > 0) {
			level.placeCreatedHeap(heaps.get(5), level.pointToCell(p));
			chests--;
		}

		p.y = bottom-1;
		Painter.set(level, p, Terrain.EMPTY_SP);
		if (chests > 0) {
			level.placeCreatedHeap(heaps.get(6), level.pointToCell(p));
			chests--;
		}

		p.x = left+1;
		Painter.set(level, p, Terrain.EMPTY_SP);
		if (chests > 0) {
			level.placeCreatedHeap(heaps.get(7), level.pointToCell(p));
			chests--;
		}

		entrance().setHidden();
	}
}
