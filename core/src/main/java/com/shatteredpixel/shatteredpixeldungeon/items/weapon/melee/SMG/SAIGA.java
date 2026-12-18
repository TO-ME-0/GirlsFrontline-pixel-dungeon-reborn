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

package com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.SMG;

import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Weapon;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;

import java.util.ArrayList;

public class SAIGA extends SubMachineGun {

    //巨羚号角：强化射击次数
    private static final int HORN_SHOTS = 3;

    {
        image = ItemSpriteSheet.SAIGA;

        tier=6;
        tag = Tag.SG;
        DLY = 0.5f;
        ACC = 1.27f; //27% boost to accuracy
        DEF = 5;
        DEFUPGRADE = 2;

        BASE_COOLDOWN_TURNS = 50;
        defaultAction = AC_SKILL;
    }

    @Override
    public int magSize(){
        return 8;
    }

    @Override
    public float kickbackChance(){
        return 0.10f;
    }

    @Override
    public float reloadMultiplier(){
        return 2f;
    }

    @Override
    public ArrayList<String> actions( Hero hero ) {
        ArrayList<String> actions = super.actions( hero );
        actions.add( AC_SKILL );
        return actions;
    }

    @Override
    public void execute( Hero hero, String action ) {

        super.execute( hero, action );

        if (action.equals( AC_SKILL )) {
            if (!isEquipped( hero )) {
                GLog.w( Messages.get( this, "must_hold" ) );
            } else if (cursed) {
                GLog.i( Messages.get( this, "curse" ) );
            } else if (hero.STR() < STRReq()) {
                GLog.w( Messages.get( Weapon.class, "too_heav" ) );
            } else if (coolDownLeft > 0) {
                GLog.w( Messages.get( this, "cooldown", coolDownLeft ) );
            } else {
                startHorn( hero );
            }
        }
    }

    //巨羚号角：接下来三次攻击攻速提升、伤害递增，用尽后立即装弹（结算见 ShotgunMechanic）
    private void startHorn( Hero hero ) {
        hornCharges = HORN_SHOTS;
        coolDownLeft = BASE_COOLDOWN_TURNS;
        GLog.p( Messages.get( this, "horn_ready" ) );
        hero.spendAndNext( Actor.TICK );
        updateQuickslot();
    }
}
