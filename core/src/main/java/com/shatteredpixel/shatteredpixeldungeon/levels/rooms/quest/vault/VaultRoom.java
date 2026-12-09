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

import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Mob;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.quest.vault.VaultDM100;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.quest.vault.VaultSkeleton;
import com.shatteredpixel.shatteredpixeldungeon.levels.Level;
import com.shatteredpixel.shatteredpixeldungeon.levels.VaultLevel;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.Room;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.standard.StandardRoom;
import com.watabou.utils.Point;
import com.watabou.utils.Random;
import com.watabou.utils.Reflection;

import java.util.ArrayList;

public abstract class VaultRoom extends StandardRoom {

	//总是“大”房间，内部固定为 9x9 的有效区域

	@Override
	public float[] sizeCatProbs() {
		return new float[]{0, 1, 0};
	}

	@Override
	public int minHeight() { return 11; }
	public int maxHeight() { return 11; }

	@Override
	public int minWidth() { return 11; }
	public int maxWidth() { return 11; }

	// 默认不允许合并，也许以后可以在特定情况下放开？
	@Override
	public boolean canMerge(Level l, Point p, int mergeTerrain) {
		return false;
	}

	//reborn 的 StandardRoom 无 sizeFactor 方法，此处为普通方法，供 VaultLevel.initRooms 直接调用
	public int sizeFactor() {
		return 1;
	}

	private static ArrayList<Class<?extends VaultRoom>> rooms = new ArrayList<>();
	static {
		rooms.add(VaultRingRoom.class);
		rooms.add(VaultCrossRoom.class);
		rooms.add(VaultQuadrantsRoom.class);
		rooms.add(VaultRingsRoom.class);
		rooms.add(VaultEnemyCenterRoom.class);

		rooms.add(VaultHallwayRoom.class);
		rooms.add(VaultLongRingsRoom.class);
		//代币房是必然生成的，在 VaultLevel 中单独添加

		rooms.add(VaultCircleRoom.class);
		rooms.add(VaultAlternatingFireRoom.class);
		rooms.add(VaultLasersRoom.class);
		// 一个简单的敌人宝藏房也是必然生成的
	}

	//房间权重必须是建层局部的：查种器多线程同时建层，静态权重会被其它线程扣减，
	//同一种子会算出不同房间组合（不崩但结果错误）
	public static float[] setupChances(){
		return new float[]{2,2,2,2,2, 1,1, 1,1,1};
	}

	/** 入口相邻的房间只刷 T1 敌人（上游 v4.0.x 规则）。
	 * Room.connected 要等地形相位（build/paint）才就绪，声明相位拿不到邻接关系，
	 * 所以这条判定只能在 paint 里补：把不合格的怪换掉，被换下的交回 VaultLevel 复用。
	 * rejectLarge：本房间没有大怪站位时一并排除 LARGE 怪。 */
	protected Mob entryTierMob( Level level, Mob enemy, boolean rejectLarge ){
		boolean nextToEntry = false;
		for (Room r : connected.keySet()){
			if (r.isEntrance()){
				nextToEntry = true;
				break;
			}
		}
		if (!nextToEntry){
			return enemy;
		}

		ArrayList<Class<?extends Mob>> toReturn = new ArrayList<>();
		boolean valid;
		int tries = 0;
		do {
			valid = true;
			if (rejectLarge && Char.hasProp(enemy, Char.Property.LARGE)){
				valid = false;
			}
			//only T1 enemies next to entrance
			if (!(enemy instanceof VaultSkeleton || enemy instanceof VaultDM100)){
				valid = false;
			}
			if (!valid && ++tries < 1000){
				toReturn.add(enemy.getClass());
				enemy = level.createMob();
			} else if (!valid){
				//兜底：极端情况下金库怪池里抽不到 T1，直接放行，避免死循环
				valid = true;
			}
		} while (!valid);
		for (Class<?extends Mob> cls : toReturn){
			((VaultLevel) level).returnMob(cls);
		}
		return enemy;
	}
	public static VaultRoom createRoom(float[] chances){
		int idx = Random.chances(chances);
		if (idx == -1){
			//原地重置，保持调用方持有的数组有效
			System.arraycopy(setupChances(), 0, chances, 0, chances.length);
			idx = Random.chances(chances);
		}
		chances[idx]--;
		return Reflection.newInstance(rooms.get(idx));
	}

}
