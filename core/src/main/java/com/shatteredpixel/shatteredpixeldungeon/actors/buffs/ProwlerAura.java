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

package com.shatteredpixel.shatteredpixeldungeon.actors.buffs;

import com.shatteredpixel.shatteredpixeldungeon.ui.BuffIndicator;

/**
 * 巡游者光环（怪物专用，仅作可见标记）：
 * 由巡游者每回合对周围同阵营、同立场的存活友军刷新，本身不承担任何数值逻辑，
 * 增伤由 Prowler.friendlyAuraDamageBonus 结算。作用只是让玩家在观察窗口里看到光环存在。
 */
public class ProwlerAura extends FlavourBuff {
	
	{
		type = buffType.POSITIVE;
	}
	
	@Override
	public int icon() {
		//占位图标，待替换：请在 buffs.png / large_buffs.png 的 58 号索引补图后，
		//改为 return BuffIndicator.PROWLER_AURA;
		return BuffIndicator.SPEEDY;
	}
}
