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

import static com.shatteredpixel.shatteredpixeldungeon.Challenges.NO_FOOD;

import com.shatteredpixel.shatteredpixeldungeon.Challenges;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Hunger;
import com.shatteredpixel.shatteredpixeldungeon.items.Heap;
import com.shatteredpixel.shatteredpixeldungeon.items.food.Blandfruit;
import com.shatteredpixel.shatteredpixeldungeon.items.food.ChargrilledMeat;
import com.shatteredpixel.shatteredpixeldungeon.items.food.Food;
import com.shatteredpixel.shatteredpixeldungeon.items.food.Maccol;
import com.shatteredpixel.shatteredpixeldungeon.levels.Level;
import com.shatteredpixel.shatteredpixeldungeon.levels.Terrain;
import com.shatteredpixel.shatteredpixeldungeon.levels.painters.Painter;
import com.shatteredpixel.shatteredpixeldungeon.plants.BlandfruitBush;
import com.watabou.utils.Point;

import java.util.ArrayList;

public class SecretLarderRoom extends SecretRoom {

	@Override
	public void createContents( Level level ) {
		//预生成表顺序：有草药禁用挑战时先放一颗无花果（0 号），其后是食物堆
		if (Dungeon.isChallenged(Challenges.NO_HERBALISM)) {
			level.addHeapToCreate( level.createHeap( new Blandfruit(), Heap.Type.HEAP, Heap.Room.NONE ) );
		}

		int extraFood = (int)(Hunger.STARVING - Hunger.HUNGRY) * (1 + Dungeon.depth() / 5);
		while (extraFood > 0){
			Food food;
			if (extraFood >= Hunger.STARVING){
				food = Dungeon.isChallenged(NO_FOOD) ? new Maccol() : Food.SummonPasty();
				extraFood -= Hunger.STARVING;
			} else {
				food = new ChargrilledMeat();
				extraFood -= (Hunger.STARVING - Hunger.HUNGRY);
			}
			level.addHeapToCreate( level.createHeap( food, Heap.Type.HEAP, Heap.Room.NONE ) );
		}
	}
	
	@Override
	public int minHeight() {
		return 6;
	}
	
	@Override
	public int minWidth() {
		return 6;
	}
	
	@Override
	public void paint(Level level) {
		Painter.fill(level, this, Terrain.WALL);
		Painter.fill(level, this, 1, Terrain.EMPTY_SP);
		
		Point c = center();
		
		Painter.fill(level, c.x-1, c.y-1, 3, 3, Terrain.WATER);
		Painter.set(level, c, Terrain.GRASS);

		//从房间预生成表取用：0 号可能是无花果，其余为食物堆
		ArrayList<Heap> heaps = level.createdHeaps(this);
		int foodStart = 0;
		if (Dungeon.isChallenged(Challenges.NO_HERBALISM)) {
			level.placeCreatedHeap(heaps.get(0), level.pointToCell(c));
			foodStart = 1;
		} else {
			level.plant(new BlandfruitBush.Seed(), level.pointToCell(c));
		}

		for (int i = foodStart; i < heaps.size(); i++) {
			Heap heap = heaps.get(i);
			int foodPos;
			do {
				foodPos = level.pointToCell(random());
			} while (level.map[foodPos] != Terrain.EMPTY_SP || level.heaps.get(foodPos) != null);
			level.placeCreatedHeap(heap, foodPos);
		}

		entrance().setHidden();
	}
	
	
}
