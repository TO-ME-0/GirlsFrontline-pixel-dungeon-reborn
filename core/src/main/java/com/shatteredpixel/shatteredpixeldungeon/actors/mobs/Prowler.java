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
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.ProwlerAura;
import com.shatteredpixel.shatteredpixeldungeon.items.Gold;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ProwlerSprite;
import com.watabou.utils.Random;

public class Prowler extends Mob {
	
	//友方增伤光环：以巡游者为中心 1 格半径内、同阵营且存活的友军，攻击伤害 +0~1（每次攻击随机）
	public static final int AURA_RANGE = 1;
	public static final int AURA_BONUS_MIN = 0;
	public static final int AURA_BONUS_MAX = 1;
	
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
	
	//每回合为周围 1 格内、与自身同阵营且同立场的存活友军刷新光环 Buff（用于在观察窗口中显示图标）
	@Override
	protected boolean act() {
		refreshAura();
		return super.act();
	}
	
	private void refreshAura() {
		for (Mob other : Dungeon.level.mobs) {
			if (other == this || !other.isAlive()) continue;
			//阵营与立场都必须一致：被海壬协议策反的单位 alignment 会变成 ALLY，不应继续吃敌方光环
			if (other.faction != faction || other.alignment != alignment) continue;
			if (Dungeon.level.distance( other.pos, pos ) <= AURA_RANGE) {
				Buff.prolong( other, ProwlerAura.class, 2f );
			}
		}
	}
	
	//攻击方（attacker）周围 1 格内若有同阵营、同立场的存活巡游者，则本次攻击伤害追加 1~2 点。
	//只对怪物友军生效：英雄不是 Mob，中立阵营（Faction.NONE）也不受影响，因此不会给敌人加成。
	public static int friendlyAuraDamageBonus( Char attacker ) {
		if (!(attacker instanceof Mob)) return 0;
		
		Mob mob = (Mob)attacker;
		if (mob.faction == Faction.NONE) return 0;
		
		for (Mob other : Dungeon.level.mobs) {
			if (other == mob || !(other instanceof Prowler)) continue;
			//阵营与立场都必须一致，策反后的单位不再与敌方巡游者共享光环
			if (other.faction != mob.faction || other.alignment != mob.alignment || !other.isAlive()) continue;
			if (Dungeon.level.distance( other.pos, mob.pos ) <= AURA_RANGE) {
				return Random.NormalIntRange( AURA_BONUS_MIN, AURA_BONUS_MAX );
			}
		}
		
		return 0;
	}
}
