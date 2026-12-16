/*
 * Pixel Dungeon
 * Copyright (C) 2012-2015 Oleg Dolya
 *
 * Shattered Pixel Dungeon
 * Copyright (C) 2014-2018 Evan Debenham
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
import com.shatteredpixel.shatteredpixeldungeon.items.Torch;
import com.shatteredpixel.shatteredpixeldungeon.mechanics.Ballistica;
import com.shatteredpixel.shatteredpixeldungeon.sprites.DragunSprite;
import com.watabou.utils.Bundle;
import com.watabou.utils.Random;

public class Dragun extends Mob {

    //被惊动（进入战斗状态）后的前 4 个游戏回合内，攻击距离 +1
    public static final int RANGE_BONUS_TURNS = 4;
    public static final int RANGE_BONUS = 1;

    protected int rangeBonusTurns = 0;
    //上一回合是否已处于战斗状态，用于侦测“刚进入战斗”
    private boolean wasHunting = false;

    {
        spriteClass = DragunSprite.class;
        faction = Faction.SANGVIS_FERRI;

        HP = HT = 20;
        EXP = 16;
        defenseSkill = 75;
        baseSpeed = 2f;
        maxLvl = 28;

        loot = new Torch();
        lootChance = 0.253f;
    }

    @Override
    public int damageRoll() {
        return Random.NormalIntRange( 30, 35 );
    }

    @Override
    public int attackSkill( Char target ) {
        return 55;
    }

    @Override
    public float attackDelay() {
        return 0.5f;
    }

    @Override
    public int drRoll() {
        return Random.NormalIntRange(0, 5);
    }

    @Override
    protected boolean act() {
        //刚进入战斗状态：开启攻击距离加成（本回合的攻击即可生效）
        if (!wasHunting && state == HUNTING) {
            rangeBonusTurns = RANGE_BONUS_TURNS;
        }
        wasHunting = state == HUNTING;

        boolean result = super.act();

        //按游戏回合递减加成剩余回合数
        if (rangeBonusTurns > 0) rangeBonusTurns--;

        return result;
    }

    @Override
    protected boolean canAttack( Char enemy ) {
        if (super.canAttack( enemy )) return true;

        //加成期间可以攻击到 2 格外的目标，但仍需视线通畅，避免隔墙攻击
        if (rangeBonusTurns > 0 && Dungeon.level.distance( pos, enemy.pos ) <= 1 + RANGE_BONUS) {
            return new Ballistica( pos, enemy.pos, Ballistica.PROJECTILE ).collisionPos == enemy.pos;
        }

        return false;
    }

    private static final String RANGE_BONUS_LEFT = "range_bonus_left";
    private static final String WAS_HUNTING = "was_hunting";

    @Override
    public void storeInBundle( Bundle bundle ) {
        super.storeInBundle( bundle );
        bundle.put( RANGE_BONUS_LEFT, rangeBonusTurns );
        bundle.put( WAS_HUNTING, wasHunting );
    }

    @Override
    public void restoreFromBundle( Bundle bundle ) {
        super.restoreFromBundle( bundle );
        rangeBonusTurns = bundle.getInt( RANGE_BONUS_LEFT );
        wasHunting = bundle.getBoolean( WAS_HUNTING );
    }
}
