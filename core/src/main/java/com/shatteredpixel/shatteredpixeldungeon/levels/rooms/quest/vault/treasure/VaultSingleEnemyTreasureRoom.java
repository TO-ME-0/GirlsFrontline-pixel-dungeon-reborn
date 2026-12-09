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

package com.shatteredpixel.shatteredpixeldungeon.levels.rooms.quest.vault.treasure;

import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Mob;
import com.shatteredpixel.shatteredpixeldungeon.items.Heap;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.levels.Level;
import com.shatteredpixel.shatteredpixeldungeon.levels.Terrain;
import com.shatteredpixel.shatteredpixeldungeon.levels.VaultLevel;
import com.shatteredpixel.shatteredpixeldungeon.levels.painters.Painter;
import com.watabou.utils.PathFinder;
import com.watabou.utils.Point;
import com.watabou.utils.Random;
import com.watabou.utils.Reflection;

import java.util.ArrayList;

public class VaultSingleEnemyTreasureRoom extends VaultTreasureRoom {

	@Override
	public void createContents( Level level ) {
		Mob enemy = Reflection.newInstance(Random.oneOf(VaultLevel.T2Mobs));
		level.addMobToCreate( enemy );

		level.addHeapToCreate( level.createHeap( ((VaultLevel)level).createEquipment(2), Heap.Type.CHEST, Heap.Room.NONE ) );

		level.addHeapToCreate( level.createHeap( ((VaultLevel)level).createConsumabe(2), Heap.Type.HEAP, Heap.Room.NONE ) );
	}

	@Override
	public void paint(Level level) {
		Painter.fill( level, this, Terrain.WALL );

		Painter.fillEllipse( level, this, 3, Terrain.EMPTY );

		Painter.drawInside(level, this, entrance(), 3, Terrain.EMPTY);

		ArrayList<Heap> heaps = level.createdHeaps(this);
		Heap equipment = heaps.get(0);
		Heap consumable = heaps.get(1);

		ArrayList<Mob> mobs = level.createdMobs(this);
		Mob enemy = mobs.get(0);

		enemy.pos = level.pointToCell(center());
		level.mobs.add(enemy);

		int treasurePos;
		if (entrance().x == left){
			treasurePos = enemy.pos+2;
			enemy.pos += 1;
		} else if (entrance().y == top){
			treasurePos = enemy.pos+2*level.width();
			enemy.pos += level.width();
		} else if (entrance().x == right){
			treasurePos = enemy.pos-2;
			enemy.pos -= 1;
		} else {
			treasurePos = enemy.pos-2*level.width();
			enemy.pos -= level.width();
		}

		level.placeCreatedHeap(equipment, treasurePos);

		int i;
		do {
			//reborn 的 PathFinder.NEIGHBOURS4 是方法而非字段
			i = PathFinder.NEIGHBOURS4()[Random.Int(PathFinder.NEIGHBOURS4().length)];
		} while (level.map[treasurePos+i] == Terrain.WALL || treasurePos+i == enemy.pos);

		level.placeCreatedHeap(consumable, treasurePos+i);

		entrance().set(Door.Type.REGULAR);

	}

	@Override
	public boolean canPlaceGrass(Point p) {
		return false; //不要草遮挡视线
	}

	@Override
	public boolean canConnect(Point p) {
		Point c = center();
		return (Math.abs(c.x - p.x) <= 2 || Math.abs(c.y - p.y) <= 2) && super.canConnect(p);
	}
}
