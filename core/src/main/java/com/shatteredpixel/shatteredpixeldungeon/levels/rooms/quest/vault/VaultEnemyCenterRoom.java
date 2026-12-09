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

import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Elemental;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Mob;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.quest.vault.VaultDM100;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.quest.vault.VaultSkeleton;
import com.shatteredpixel.shatteredpixeldungeon.items.Heap;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.levels.Level;
import com.shatteredpixel.shatteredpixeldungeon.levels.Terrain;
import com.shatteredpixel.shatteredpixeldungeon.levels.VaultLevel;
import com.shatteredpixel.shatteredpixeldungeon.levels.painters.Painter;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.Room;
import com.watabou.utils.Point;
import com.watabou.utils.Random;

import java.util.ArrayList;

public class VaultEnemyCenterRoom extends VaultRoom {

	@Override
	public void createContents( Level level ) {
		Mob enemy = level.createMob();

		int tier = 1;
		for (Class<?extends Mob> cls : VaultLevel.T1Mobs){
			if (cls.equals(enemy.getClass())){
				tier = 1;
			}
		}
		for (Class<?extends Mob> cls : VaultLevel.T2Mobs){
			if (cls.equals(enemy.getClass())){
				tier = 2;
			}
		}
		for (Class<?extends Mob> cls : VaultLevel.T3Mobs){
			if (cls.equals(enemy.getClass())){
				tier = 3;
			}
		}
		//元素怪特例
		if (enemy instanceof Elemental){
			tier = 3;
		}

		level.addHeapToCreate( level.createHeap( ((VaultLevel)level).createEquipment(tier), Heap.Type.CHEST, Heap.Room.NONE ) );
		level.addMobToCreate( enemy );
	}

	@Override
	public void paint(Level level) {
		Painter.fill( level, this, Terrain.WALL );
		Painter.fill( level, this, 1 , Terrain.EMPTY );

		Painter.fill( level, this, 2 , Terrain.WALL );
		Painter.fill( level, this, 3 , Terrain.EMPTY );
		Painter.drawLine( level, new Point(left+1, top+3), new Point(right-1, top+3), Terrain.EMPTY);
		Painter.drawLine( level, new Point(left+1, bottom-3), new Point(right-1, bottom-3), Terrain.EMPTY);
		Painter.drawLine( level, new Point(left+3, top+1), new Point(left+3, bottom-1), Terrain.EMPTY);
		Painter.drawLine( level, new Point(right-3, top+1), new Point(right-3, bottom-1), Terrain.EMPTY);

		for (Door door : connected.values()) {
			door.set( Door.Type.REGULAR );
		}

		int[] wanderPositions;
		Point c = center();
		if (Random.Int(2) == 0) {
			wanderPositions = new int[]{
					level.pointToCell(new Point(c.x-1, c.y-1)),
					level.pointToCell(new Point(c.x+1, c.y-1)),
					level.pointToCell(new Point(c.x+1, c.y+1)),
					level.pointToCell(new Point(c.x-1, c.y+1))
			};
		} else {
			wanderPositions = new int[]{
					level.pointToCell(new Point(c.x-1, c.y-1)),
					level.pointToCell(new Point(c.x-1, c.y+1)),
					level.pointToCell(new Point(c.x+1, c.y+1)),
					level.pointToCell(new Point(c.x+1, c.y-1))
			};
		}
		int idx = Random.Int(4);
		//从房间预生成表取怪与宝箱
		ArrayList<Mob> mobs = level.createdMobs(this);
		Mob enemy = mobs.isEmpty() ? level.createMob() : mobs.get(0);
		ArrayList<Heap> heaps = level.createdHeaps(this);
		//入口相邻房间只放 T1 敌人（上游 v4.0.x 规则）
		enemy = entryTierMob( level, enemy, false );

		enemy.pos = wanderPositions[idx];
		enemy.setupStealthGameplayWanderPositions(wanderPositions, idx);
		enemy.state = enemy.WANDERING;
		level.mobs.add(enemy);

		//宝箱档位已在 createContents 按当时的怪定档；入口相邻房间的怪在 paint 被换成 T1，
		//档位保持声明值，故查种与实机一致（SOP 12.10 已接受偏差 R2）。
		level.placeCreatedHeap( heaps.get(0), level.pointToCell(c) );
	}
}
