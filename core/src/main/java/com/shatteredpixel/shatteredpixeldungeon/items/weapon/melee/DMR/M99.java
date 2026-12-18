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

package com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.DMR;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class M99 extends DesignatedMarksmanRifle {

	//破甲：命中时无视目标 10 点护甲，对 .50 口径子弹同样生效
	public static final int ARMOR_PIERCE = 10;

	{
		image = ItemSpriteSheet.GLAIVE;

		tier = 5;//阶级
        dmgBaseMul = 3F;//基础伤害倍率，与 SASS 一致
        dmgUpgradeMul = 4/3F;//伤害升级倍率
        RCH = 3;//攻击距离
        tag = Tag.RF;//RF 枪种标签，图鉴中会显示
	}

	//破甲：英雄装备时近战与投掷 .50 口径都会削减目标护甲（实现见 Char.armorPierce）
	@Override
	public int armorPierce(){
		return ARMOR_PIERCE;
	}

	@Override
    public boolean canReach(Char owner, int target) {
        //15级及以上时无视墙体，只检查距离；15级以下使用默认的可达性检查
        if (level() >= 15) {
            return Dungeon.level.distance(owner.pos, target) <= reachFactor(owner);
        } else {
            return super.canReach(owner, target);
        }
    }

}
