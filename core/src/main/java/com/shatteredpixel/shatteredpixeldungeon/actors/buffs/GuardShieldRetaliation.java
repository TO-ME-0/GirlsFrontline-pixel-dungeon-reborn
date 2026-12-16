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

import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.ui.BuffIndicator;
import com.watabou.utils.Bundle;

/**
 * 护卫者护盾反击（怪物专用）：
 * 记录获得护盾时的护盾值与“当初攻击它的目标”，倒计时结束后对该目标结算一次必中伤害
 * （必中 = 不判定命中/闪避/格挡/护甲，直接走 Char.damage）。
 */
public class GuardShieldRetaliation extends Buff {
	
	//倒计时：自获得护盾起 10 个游戏回合后结算
	public static final int COUNTDOWN = 10;
	
	{
		type = buffType.POSITIVE;
		announced = true;
	}
	
	//获得护盾时记录的护盾值，结算伤害时使用
	private int shieldValue = 0;
	//当初攻击它的目标（角色 id）
	private int sourceId = -1;
	//剩余回合数
	private int turnsLeft = COUNTDOWN;
	
	public void setGuardShield( int shieldValue, Char source ){
		this.shieldValue = shieldValue;
		this.sourceId = source == null ? -1 : source.id();
		this.turnsLeft = COUNTDOWN;
		//从下一回合开始计时，保证是“获得护盾起 10 回合后”结算
		postpone( TICK );
	}
	
	@Override
	public boolean act() {
		if (--turnsLeft <= 0) {
			Char victim = sourceId == -1 ? null : (Char)Actor.findById( sourceId );
			//必中伤害：直接结算，不经过命中、闪避、格挡、护甲的任何判定
			if (victim != null && victim.isAlive() && target.isAlive()) {
				victim.damage( shieldValue, target );
			}
			detach();
			return true;
		}
		
		spend( TICK );
		return true;
	}
	
	@Override
	public int icon() {
		//占位图标，待替换：暂用“星之护盾”图标，与护盾语义最接近
		return BuffIndicator.STAR_SHIELD;
	}
	
	@Override
	public String iconTextDisplay() {
		return Integer.toString( Math.max( turnsLeft, 0 ) );
	}
	
	@Override
	public String toString() {
		return Messages.get(this, "name");
	}
	
	@Override
	public String desc() {
		return Messages.get(this, "desc", Math.max( turnsLeft, 0 ), shieldValue);
	}
	
	private static final String SHIELD_VALUE = "shield_value";
	private static final String SOURCE_ID = "source_id";
	private static final String TURNS_LEFT = "turns_left";
	
	@Override
	public void storeInBundle( Bundle bundle ) {
		super.storeInBundle( bundle );
		bundle.put( SHIELD_VALUE, shieldValue );
		bundle.put( SOURCE_ID, sourceId );
		bundle.put( TURNS_LEFT, turnsLeft );
	}
	
	@Override
	public void restoreFromBundle( Bundle bundle ) {
		super.restoreFromBundle( bundle );
		shieldValue = bundle.getInt( SHIELD_VALUE );
		sourceId = bundle.getInt( SOURCE_ID );
		turnsLeft = bundle.getInt( TURNS_LEFT );
	}
}
