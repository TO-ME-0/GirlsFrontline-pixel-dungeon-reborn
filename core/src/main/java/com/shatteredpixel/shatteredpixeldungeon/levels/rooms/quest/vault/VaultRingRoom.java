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

import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Mob;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.quest.vault.VaultDM100;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.quest.vault.VaultSkeleton;
import com.shatteredpixel.shatteredpixeldungeon.levels.Level;
import com.shatteredpixel.shatteredpixeldungeon.levels.Terrain;
import com.shatteredpixel.shatteredpixeldungeon.levels.VaultLevel;
import com.shatteredpixel.shatteredpixeldungeon.levels.painters.Painter;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.Room;
import com.watabou.utils.Point;
import com.watabou.utils.Random;

import java.util.ArrayList;

public class VaultRingRoom extends VaultRoom {

	@Override
	public void createContents( Level level ) {
		level.addMobToCreate( level.createMob() );
	}

	@Override
	public void paint(Level level) {
		Painter.fill( level, this, Terrain.WALL );
		Painter.fill( level, this, 1 , Terrain.EMPTY );

		Painter.fill(level, this, 4, Terrain.WALL);

		for (Door door : connected.values()) {
			door.set( Door.Type.REGULAR );
		}

		int[] wanderPositions;
		if (Random.Int(2) == 0) {
			wanderPositions = new int[]{
					level.pointToCell(new Point(left+2, top+2)),
					level.pointToCell(new Point(right-2, top+2)),
					level.pointToCell(new Point(right-2, bottom-2)),
					level.pointToCell(new Point(left+2, bottom-2))
			};
		} else {
			wanderPositions = new int[]{
					level.pointToCell(new Point(left+2, bottom-2)),
					level.pointToCell(new Point(right-2, bottom-2)),
					level.pointToCell(new Point(right-2, top+2)),
					level.pointToCell(new Point(left+2, top+2))
			};
		}

		int idx = Random.Int(4);
		//从房间预生成表取游荡怪
		ArrayList<Mob> mobs = level.createdMobs(this);
		Mob enemy = mobs.isEmpty() ? level.createMob() : mobs.get(0);
		//入口相邻房间只放 T1 敌人（上游 v4.0.x 规则）
		enemy = entryTierMob( level, enemy, false );

		enemy.pos = wanderPositions[idx];
		//潜行玩法：怪物只在这些点位之间巡逻
		enemy.setupStealthGameplayWanderPositions(wanderPositions, idx);
		enemy.state = enemy.WANDERING;
		level.mobs.add(enemy);
	}
}
