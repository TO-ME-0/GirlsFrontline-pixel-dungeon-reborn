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

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.CharSprite;
import com.shatteredpixel.shatteredpixeldungeon.ui.BuffIndicator;
import com.watabou.noosa.audio.Sample;
import com.watabou.utils.Bundle;

/**
 * 护卫者护盾反击（怪物专用）：
 * 获得护盾后开始蓄能，蓄能结束进入“蓄势就绪”状态；
 * 就绪后护卫者的下一次命中攻击会附加护盾值的额外伤害，且这一次攻击的攻击距离 +1 格。
 */
public class GuardShieldRetaliation extends Buff {
	
	//蓄能回合数：自获得护盾起 10 个游戏回合后进入蓄势就绪状态
	public static final int COUNTDOWN = 10;
	
	{
		type = buffType.POSITIVE;
		announced = true;
	}
	
	//护盾值：就绪后附加到下一次命中攻击上的额外伤害
	private int shieldValue = 0;
	//剩余蓄能回合数
	private int turnsLeft = COUNTDOWN;
	//是否已蓄能完成：完成后等待下一次命中的攻击来释放
	private boolean ready = false;
	
	public void setGuardShield( int shieldValue ){
		this.shieldValue = shieldValue;
		this.turnsLeft = COUNTDOWN;
		this.ready = false;
		//从下一回合开始计时
		postpone( TICK );
	}
	
	public boolean isReady(){
		return ready;
	}
	
	public int shieldValue(){
		return shieldValue;
	}
	
	@Override
	public boolean act() {
		//已就绪：等待护卫者打出一次命中的攻击来释放，不再占用行动时间
		if (ready) {
			deActivate();
			return true;
		}
		
		if (--turnsLeft <= 0) {
			ready = true;
			announceReady();
			deActivate();
			return true;
		}
		
		spend( TICK );
		return true;
	}
	
	//蓄能完成时在护卫者头顶飘字并播放蓄力音效
	private void announceReady() {
		if (target.sprite == null || target.pos < 0 || !Dungeon.level.heroFOV[target.pos]) {
			return;
		}
		target.sprite.showStatus( CharSprite.WARNING, Messages.get(this, "omen") );
		Sample.INSTANCE.play( Assets.Sounds.CHARGEUP, 1f, 0.9f );
	}
	
	@Override
	public int icon() {
		//占位图标，待替换：暂用“星之护盾”图标，与护盾语义最接近
		return BuffIndicator.STAR_SHIELD;
	}
	
	@Override
	public String iconTextDisplay() {
		//就绪后不再显示倒计时
		return ready ? "" : Integer.toString( Math.max( turnsLeft, 0 ) );
	}
	
	@Override
	public String toString() {
		return Messages.get(this, "name");
	}
	
	@Override
	public String desc() {
		return ready
				? Messages.get(this, "desc_ready", shieldValue)
				: Messages.get(this, "desc", Math.max( turnsLeft, 0 ), shieldValue);
	}
	
	private static final String SHIELD_VALUE = "shield_value";
	private static final String TURNS_LEFT = "turns_left";
	private static final String READY = "ready";
	
	@Override
	public void storeInBundle( Bundle bundle ) {
		super.storeInBundle( bundle );
		bundle.put( SHIELD_VALUE, shieldValue );
		bundle.put( TURNS_LEFT, turnsLeft );
		bundle.put( READY, ready );
	}
	
	@Override
	public void restoreFromBundle( Bundle bundle ) {
		super.restoreFromBundle( bundle );
		shieldValue = bundle.getInt( SHIELD_VALUE );
		turnsLeft = bundle.getInt( TURNS_LEFT );
		ready = bundle.getBoolean( READY );
	}
}
