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

package com.shatteredpixel.shatteredpixeldungeon.levels.rooms.quest;

import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.CrystalSpire;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.FungalCore;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.GnollGeomancer;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Mob;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.Blacksmith;
import com.shatteredpixel.shatteredpixeldungeon.levels.Level;
import com.shatteredpixel.shatteredpixeldungeon.levels.Terrain;
import com.shatteredpixel.shatteredpixeldungeon.levels.painters.Painter;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.Room;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.secret.SecretRoom;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.standard.CaveRoom;
import com.watabou.utils.GameMath;
import com.watabou.utils.Point;
import com.watabou.utils.Random;
import com.watabou.utils.Rect;

import java.util.ArrayList;

public class MineGiantRoom extends CaveRoom {

	@Override
	public void createContents(Level level) {
		int type = Blacksmith.Quest.type();
		if (type == Blacksmith.Quest.CRYSTAL) {
			CrystalSpire crystalSpire = new CrystalSpire();
			level.addMobToCreate(crystalSpire);
		} else if (type == Blacksmith.Quest.GNOLL) {
			GnollGeomancer geomancer = new GnollGeomancer();
			Buff.affect(geomancer, GnollGeomancer.RockArmor.class).setShield(50);
			level.addMobToCreate(geomancer);
		} else if (type == Blacksmith.Quest.FUNGI) {
			FungalCore fungalCore = new FungalCore();
			level.addMobToCreate(fungalCore);
		}
	}

	@Override
	public float[] sizeCatProbs() {
		return new float[]{0, 0, 1};
	}

	@Override
	protected float fill() {
		return 0.70f;
	}

	//mod Room 没有 mobSpawnWeight 钩子，此房间自带 Boss，不额外调整普通刷怪权重

	@Override
	public void paint(Level level) {
		super.paint(level);

		ArrayList<Mob> mobs = level.createdMobs(this);

		if (Blacksmith.Quest.type() == Blacksmith.Quest.CRYSTAL){
			Painter.fillEllipse(level, this, 3, Terrain.EMPTY);

			for (int i = 0; i < width()*height()/2; i ++){
				Point r = random(1);
				if (level.map[level.pointToCell(r)] != Terrain.WALL) {
					Painter.set(level, r, Terrain.MINE_CRYSTAL);
				}
			}

			Point p = center();
			Mob boss = mobs.get(0);
			boss.pos = level.pointToCell(p);
			level.mobs.add(boss);
			Painter.set(level, p, Terrain.EMPTY);

		} else if (Blacksmith.Quest.type() == Blacksmith.Quest.GNOLL){
			Painter.fillEllipse(level, this, 3, Terrain.EMPTY);

			//通往非密室的连接有 9/10 概率被实墙封死，否则变成空地
			for (Room n : connected.keySet()){
				if (!(n instanceof SecretRoom) && connected.get(n).type == Door.Type.REGULAR){
					if (Random.Int(10) == 0){
						connected.get(n).set(Door.Type.EMPTY);
					} else {
						connected.get(n).set(Door.Type.WALL);
					}
				}
			}

			ArrayList<Door> doors = new ArrayList<>();
			for (Door d : connected.values()){
				if (d.type == Door.Type.WALL){
					doors.add(d);
				}
			}

			for (Point pnt : getPoints()){
				int cell = level.pointToCell(pnt);
				if (level.map[cell] == Terrain.EMPTY){
					float dist = 1000;
					for (Door d : doors){
						//mod Point 无静态 distance，内联等价实现
						dist = Math.min(dist, (float)Math.hypot(pnt.x - d.x, pnt.y - d.y));
					}
					dist = GameMath.gate(1f, dist-0.5f, 3.1f);
					float val = Random.Float((float) Math.pow(dist, 2));
					if (val <= 0.75f || dist <= 1) {
						Painter.set(level, cell, Terrain.MINE_BOULDER);
					} else if (val <= 5f && dist <= 3){
						Painter.set(level, cell, Terrain.EMPTY_DECO);
					}
				}
			}

			Point center = center();
			Rect centerArea = new Rect(center.x-2, center.y-2, center.x+3, center.y+3);
			Painter.fillEllipse(level, centerArea, 0, Terrain.MINE_BOULDER);
			Painter.fill(level, centerArea, 2, Terrain.EMPTY_DECO);

			Mob boss = mobs.get(0);
			boss.pos = level.pointToCell(center);
			level.mobs.add(boss);

		} else if (Blacksmith.Quest.type() == Blacksmith.Quest.FUNGI){
			Painter.fillEllipse(level, this, 2, Terrain.HIGH_GRASS);

			Painter.fillEllipse(level, this, 3, Terrain.GRASS);

			Painter.fillEllipse(level, this, 4, Terrain.HIGH_GRASS);
			Painter.fillEllipse(level, this, 5, Terrain.GRASS);

			Point p = center();
			Mob boss = mobs.get(0);
			boss.pos = level.pointToCell(p);
			level.mobs.add(boss);

		} else {
			Painter.fillEllipse(level, this, 3, Terrain.EMPTY);
		}

	}

}
