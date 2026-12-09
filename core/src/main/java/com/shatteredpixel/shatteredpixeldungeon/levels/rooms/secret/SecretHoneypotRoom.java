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
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Bee;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Mob;
import com.shatteredpixel.shatteredpixeldungeon.items.Heap;
import com.shatteredpixel.shatteredpixeldungeon.items.Honeypot;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.bombs.Bomb;
import com.shatteredpixel.shatteredpixeldungeon.levels.Level;
import com.shatteredpixel.shatteredpixeldungeon.levels.Terrain;
import com.shatteredpixel.shatteredpixeldungeon.levels.painters.Painter;
import com.watabou.utils.Point;

import java.util.ArrayList;

public class SecretHoneypotRoom extends SecretRoom {

	@Override
	public void createContents(Level level) {
		//预生成表顺序：破罐(0)、蜂蜜(1)、炸弹(2)
		level.addHeapToCreate(level.createHeap(new Honeypot.ShatteredPot(), Heap.Type.HEAP, Heap.Room.NONE));

		Bee bee = new Bee();
		bee.spawn( Dungeon.depth() );
		bee.HP = bee.HT;
		level.addMobToCreate(bee);

		level.addHeapToCreate(level.createHeap(new Honeypot(), Heap.Type.HEAP, Heap.Room.NONE));
		level.addHeapToCreate(level.createHeap(new Bomb().random(), Heap.Type.HEAP, Heap.Room.NONE));
	}
	
	@Override
	public void paint(Level level) {
		Painter.fill( level, this, Terrain.WALL );
		Painter.fill(level, this, 1, Terrain.EMPTY );
		
		Point brokenPotPos = center();
		
		brokenPotPos.x = (brokenPotPos.x + entrance().x) / 2;
		brokenPotPos.y = (brokenPotPos.y + entrance().y) / 2;
		
		int potPos = level.pointToCell(brokenPotPos);

		//从房间预生成表取用：0 号是破罐，其余是物品堆
		ArrayList<Heap> heaps = level.createdHeaps(this);
		level.placeCreatedHeap(heaps.get(0), potPos);

		ArrayList<Mob> mobs = level.createdMobs(this);
		Bee bee = mobs.isEmpty() ? new Bee() : (Bee) mobs.get(0);
		bee.pos = potPos;
		level.mobs.add( bee );

		bee.setPotInfo(potPos, null);

		for (int i = 1; i < heaps.size(); i++) {
			placeHeap(heaps.get(i), level);
		}

		entrance().setHidden();
	}
	
	private void placeHeap(Heap heap, Level level){
		int itemPos;
		do {
			itemPos = level.pointToCell(random());
		} while (level.heaps.get(itemPos) != null);

		level.placeCreatedHeap(heap, itemPos);
	}
}
