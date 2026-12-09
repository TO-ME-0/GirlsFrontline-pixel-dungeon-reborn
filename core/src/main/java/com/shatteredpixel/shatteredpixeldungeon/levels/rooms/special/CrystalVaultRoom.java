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

import com.shatteredpixel.shatteredpixeldungeon.Challenges;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.CrystalMimic;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Mimic;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Mob;
import com.shatteredpixel.shatteredpixeldungeon.items.Generator;
import com.shatteredpixel.shatteredpixeldungeon.items.Heap;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.keys.CrystalKey;
import com.shatteredpixel.shatteredpixeldungeon.items.keys.IronKey;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.Ring;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.MimicTooth;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.RatSkull;
import com.shatteredpixel.shatteredpixeldungeon.levels.Level;
import com.shatteredpixel.shatteredpixeldungeon.levels.Terrain;
import com.shatteredpixel.shatteredpixeldungeon.levels.painters.Painter;
import com.watabou.utils.PathFinder;
import com.watabou.utils.Random;

import java.util.ArrayList;
import java.util.Arrays;

public class CrystalVaultRoom extends SpecialRoom {

	@Override
	public void createContents( Level level ) {
		prizeClasses.clear();
		prizeClasses.addAll(Arrays.asList(Generator.Category.WAND,
				Generator.Category.RING,
				Generator.Category.ARTIFACT));
		Random.shuffle(prizeClasses);

		Item i1 = prize();
		Item i2 = prize();

		if(i1 instanceof Ring && i2 instanceof Ring)
			i2 = prize();
		//强制双水晶箱不同时生成两个瞄准镜

		level.addHeapToCreate( level.createHeap( i1, Heap.Type.CRYSTAL_CHEST, Heap.Room.NONE ) );

		//老鼠头骨/拟态怪之牙饰品：增加水晶宝箱怪生成概率（实现见 RatSkull / MimicTooth）
		float altChance = 1/10f * RatSkull.exoticChanceMultiplier();
		if (altChance > 0.1f) altChance = (altChance+0.1f)/2f; //rat skull is 1/2 as effective here
		altChance *= MimicTooth.mimicChanceMultiplier(); //mimic tooth has full effectiveness
		if (Random.Float() < altChance){
			level.addMobToCreate( Mimic.spawnAt(-1, i2, CrystalMimic.class) );
		} else {
			level.addHeapToCreate( level.createHeap( i2, Heap.Type.CRYSTAL_CHEST, Heap.Room.NONE ) );
		}

		level.addItemToSpawn( new CrystalKey( Dungeon.depth() ) );
		level.addItemToSpawn( new IronKey( Dungeon.depth() ) );
	}

	//fixed size to improve presentation and provide space for crystal mimics
	@Override
	public int minHeight() { return 7; }
	public int maxHeight() { return 7; }
	public int minWidth() { return 7; }
	public int maxWidth() { return 7; }

	public void paint( Level level ) {

		Painter.fill( level, this, Terrain.WALL );
		Painter.fill( level, this, 1, Terrain.EMPTY_SP );
		Painter.fill( level, this, 2, Terrain.EMPTY );
		
		int c = level.pointToCell(center());

		int i1Pos, i2Pos;
		int doorPos = level.pointToCell(entrance());
		do {
			int neighbourIdx = Random.Int(PathFinder.CIRCLE8().length);
			i1Pos = c + PathFinder.CIRCLE8()[neighbourIdx];
			i2Pos = c + PathFinder.CIRCLE8()[(neighbourIdx+4)%8];
		} while (level.adjacent(i1Pos, doorPos) || level.adjacent(i2Pos, doorPos));

		ArrayList<Heap> heaps = level.createdHeaps(this);
		ArrayList<Mob> mobs = level.createdMobs(this);

		level.placeCreatedHeap( heaps.get(0), i1Pos );
		if (!mobs.isEmpty()){
			Mob mimic = mobs.get(0);
			mimic.pos = i2Pos;
			level.mobs.add( mimic );
		} else {
			level.placeCreatedHeap( heaps.get(1), i2Pos );
		}
		Painter.set(level, i1Pos, Terrain.PEDESTAL);
		Painter.set(level, i2Pos, Terrain.PEDESTAL);
		
		entrance().set( Door.Type.LOCKED );
	}
	
	private Item prize() {
		Generator.Category cat = prizeClasses.remove(0);
		prizeClasses.add(cat);
		Item prize;
		do {
			prize = Generator.random(cat);
		} while (prize == null || Challenges.isItemBlocked(prize));
		return prize;
	}
	
	private ArrayList<Generator.Category> prizeClasses = new ArrayList<>(
			Arrays.asList(Generator.Category.WAND,
					Generator.Category.RING,
					Generator.Category.ARTIFACT));
}
