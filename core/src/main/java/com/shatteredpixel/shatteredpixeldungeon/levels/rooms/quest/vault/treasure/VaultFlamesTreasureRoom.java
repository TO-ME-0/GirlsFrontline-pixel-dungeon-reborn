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

import com.shatteredpixel.shatteredpixeldungeon.items.Heap;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfPurity;
import com.shatteredpixel.shatteredpixeldungeon.items.quest.DwarfToken;
import com.shatteredpixel.shatteredpixeldungeon.levels.Level;
import com.shatteredpixel.shatteredpixeldungeon.levels.Terrain;
import com.shatteredpixel.shatteredpixeldungeon.levels.VaultLevel;
import com.shatteredpixel.shatteredpixeldungeon.levels.painters.Painter;
import com.watabou.utils.Point;
import com.watabou.utils.Random;

import java.util.ArrayList;

public class VaultFlamesTreasureRoom extends VaultTreasureRoom {

	@Override
	public void createContents( Level level ) {
		level.addHeapToCreate( level.createHeap( ((VaultLevel)level).createEquipment(2), Heap.Type.CHEST, Heap.Room.NONE ) );

		Item treasureItem = ((VaultLevel) level).findT3SolveItem();
		if (treasureItem == null) {
			treasureItem = ((VaultLevel) level).createConsumabe(2);
		}
		level.addHeapToCreate( level.createHeap( treasureItem, Heap.Type.HEAP, Heap.Room.NONE ) );

		level.addHeapToCreate( level.createHeap( new DwarfToken(), Heap.Type.HEAP, Heap.Room.NONE ) );

		level.addItemToSpawn(new PotionOfPurity());
	}

	@Override
	public void paint(Level level) {
		Painter.fill( level, this, Terrain.WALL );

		ArrayList<Heap> heaps = level.createdHeaps(this);
		Heap equipment = heaps.get(0);
		Heap solveItem = heaps.get(1);
		Heap token = heaps.get(2);

		Painter.fillEllipse( level, this, 2, Terrain.EMPTY );

		Point c = center();

		int[] treasurePositions = new int[]{
				level.pointToCell(c)-3*level.width(),
				level.pointToCell(c)+3,
				level.pointToCell(c)+3*level.width(),
				level.pointToCell(c)-3,
				level.pointToCell(c)-3*level.width(),
				level.pointToCell(c)+3,
		};

		int treasureIdx;
		int consumablePos;
		if (entrance().x == left){
			treasureIdx = 1;
		} else if (entrance().y == top){
			treasureIdx = 2;
		} else if (entrance().x == right){
			treasureIdx = 3;
		} else {
			treasureIdx = 4;
		}
		Painter.set(level, treasurePositions[treasureIdx-1], Terrain.PEDESTAL);
		Painter.set(level, treasurePositions[treasureIdx], Terrain.PEDESTAL);
		Painter.set(level, treasurePositions[treasureIdx+1], Terrain.PEDESTAL);

		level.placeCreatedHeap(equipment, treasurePositions[treasureIdx]);

		for (int x = left + 2; x <= right - 2; x++){
			for (int y = top + 2; y <= bottom - 2; y++){
				int cell = x + level.width()*y;
				if (level.map[cell] == Terrain.EMPTY) {
					VaultLevel.VaultFlameTrap.setupTrap(level, x + level.width() * y, 1, 1, 1);
				}
			}
		}

		if (Math.abs(c.x - entrance().x) <= 1 || Math.abs(c.y - entrance().y) <= 1){
			Painter.drawInside(level, this, entrance(), 1, Terrain.EMPTY);
		} else {
			Painter.drawInside(level, this, entrance(), 2, Terrain.EMPTY);
		}

		if (Random.Int(2) == 0){
			level.placeCreatedHeap(solveItem, treasurePositions[treasureIdx-1]);
			level.placeCreatedHeap(token, treasurePositions[treasureIdx+1]);
		} else {
			level.placeCreatedHeap(token, treasurePositions[treasureIdx-1]);
			level.placeCreatedHeap(solveItem, treasurePositions[treasureIdx+1]);
		}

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
