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

package com.shatteredpixel.shatteredpixeldungeon.actors.mobs;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.items.Gold;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ProwlerSprite;
import com.watabou.utils.Random;

public class Prowler extends Mob {
	
	//友方增伤光环：以巡游者为中心 1 格半径内、同阵营且存活的友军，攻击伤害 +1~2（每次攻击随机）
	public static final int AURA_RANGE = 1;
	public static final int AURA_BONUS_MIN = 1;
	public static final int AURA_BONUS_MAX = 2;
	
	{
		spriteClass = ProwlerSprite.class;
		faction = Faction.SANGVIS_FERRI;
		
		HP = HT = 12;
		defenseSkill = 4;
		
		EXP = 2;
		maxLvl = 8;
		
		loot = Gold.class;
		lootChance = 0.5f;
	}
	
	@Override
	public int damageRoll() {
		return Random.NormalIntRange( 1, 6 );
	}
	
	@Override
	public int attackSkill( Char target ) {
		return 10;
	}
	
	@Override
	public int drRoll() {
		return Random.NormalIntRange(0, 2);
	}
	
	//攻击方（attacker）周围 1 格内若有同阵营的存活巡游者，则本次攻击伤害追加 1~2 点。
	//只对怪物友军生效：英雄不是 Mob，中立阵营（Faction.NONE）也不受影响，因此不会给敌人加成。
	public static int friendlyAuraDamageBonus( Char attacker ) {
		if (!(attacker instanceof Mob)) return 0;
		
		Mob mob = (Mob)attacker;
		if (mob.faction == Faction.NONE) return 0;
		
		for (Mob other : Dungeon.level.mobs) {
			if (other == mob || !(other instanceof Prowler)) continue;
			if (other.faction != mob.faction || !other.isAlive()) continue;
			if (Dungeon.level.distance( other.pos, mob.pos ) <= AURA_RANGE) {
				return Random.NormalIntRange( AURA_BONUS_MIN, AURA_BONUS_MAX );
			}
		}
		
		return 0;
	}
}
