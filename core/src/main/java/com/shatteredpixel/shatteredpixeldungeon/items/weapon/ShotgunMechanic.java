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

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Bleeding;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Cripple;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Vulnerable;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.items.KindOfWeapon;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfBlastWave;
import com.shatteredpixel.shatteredpixeldungeon.mechanics.Ballistica;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.CharSprite;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.watabou.utils.Random;

//霰弹枪（SG 词条）弹量机制：
//弹量不会自动回复；攻击前先消耗一发弹量，无论是否命中、被闪避或被格挡都算已射出这一发；
//只有两种装填方式：弹量耗尽后继续攻击会原地装填（本回合无伤害），
//或在武器动作中主动装填，耗时按武器的紧急装填两倍计算。
public final class ShotgunMechanic {

	//命中附加异常状态的持续时间（回合）
	private static final float DEBUFF_DURATION = 3f;
	//击退距离（格）
	private static final int KICKBACK_DISTANCE = 1;
	//巨羚号角生效时的攻击延迟倍率
	private static final float HORN_DELAY_FACTOR = 0.333f;

	private ShotgunMechanic(){}

	//仅带 SG 词条且配置了弹量上限的武器适用
	public static boolean isShotgun( Weapon wep ){
		return wep != null && wep.hasTag( KindOfWeapon.Tag.SG ) && wep.magSize() > 0;
	}

	//把装备栏中的武器转成霰弹枪，不适用时返回 null
	public static Weapon of( KindOfWeapon wep ){
		if (!(wep instanceof Weapon)) return null;
		Weapon w = (Weapon) wep;
		return isShotgun( w ) ? w : null;
	}

	//当前弹量（弹量未初始化或越界时按满弹处理）
	public static int ammo( Weapon wep ){
		if (wep.ammo < 0 || wep.ammo > wep.magSize()){
			wep.ammo = wep.magSize();
		}
		return wep.ammo;
	}

	//弹量是否已耗尽（下一次攻击将改为原地装填）
	public static boolean needsReload( Weapon wep ){
		return isShotgun( wep ) && wep.consumesAmmo() && ammo( wep ) <= 0;
	}

	//消耗一发弹量（每次攻击结算时调用；在命中判定之前调用，闪避/格挡同样消耗）
	public static void consume( Weapon wep ){
		if (!isShotgun( wep ) || !wep.consumesAmmo()) return;
		wep.ammo = Math.max( 0, ammo( wep ) - 1 );
		wep.updateQuickslot();
	}

	//齐射：消耗当前全部弹量，每发弹量结算一次伤害，结束后补满弹量
	public static boolean volley( Hero hero, Weapon wep, Char enemy ){
		int shots = ammo( wep );
		if (shots <= 0) return false;

		wep.ammo = 0;
		wep.updateQuickslot();

		boolean hit = false;
		for (int i = 0; i < shots && enemy != null && enemy.isAlive(); i++){
			if (hero.attack( enemy, attackDamageFactor( wep ), 0f, 1f )){
				hit = true;
			}
		}

		wep.ammo = wep.magSize();
		wep.updateQuickslot();
		GLog.i( Messages.get( ShotgunMechanic.class, "volley_reload", wep.name() ) );
		return hit;
	}

	//弹量耗尽时的原地装填：补满弹量，返回本次动作的攻击延迟倍率
	public static float reload( Hero hero, Weapon wep, Char enemy ){
		wep.ammo = wep.magSize();
		wep.updateQuickslot();
		GLog.i( Messages.get( ShotgunMechanic.class, "reloading", wep.name() ) );

		//部分霰弹枪装弹期间仍可打出弱化一击（如温彻斯特M1897）
		if (wep.reloadAttackFactor() > 0 && enemy != null && enemy.isAlive()){
			wep.reloadShot = true;
			try {
				hero.attack( enemy, wep.reloadAttackFactor(), 0f, 1f );
			} finally {
				wep.reloadShot = false;
			}
		}
		return wep.reloadMultiplier();
	}

	//本次攻击的伤害倍率：巨羚号角生效中时依次为 1.5/2/2.5 倍
	public static float attackDamageFactor( Weapon wep ){
		if (wep == null || wep.hornCharges <= 0) return 1f;
		switch (wep.hornCharges){
			case 3:  return 1.5f;
			case 2:  return 2f;
			default: return 2.5f;
		}
	}

	//本次攻击的攻击延迟倍率：巨羚号角生效中为 0.333 倍
	public static float attackDelayFactor( Weapon wep ){
		return (wep != null && wep.hornCharges > 0) ? HORN_DELAY_FACTOR : 1f;
	}

	//攻击结算后递减号角充能，用尽时立即装弹
	public static void afterAttack( Weapon wep ){
		if (wep == null || wep.hornCharges <= 0) return;
		wep.hornCharges--;
		if (wep.hornCharges == 0){
			wep.ammo = wep.magSize();
			wep.updateQuickslot();
			GLog.p( Messages.get( ShotgunMechanic.class, "horn_reload" ) );
		}
	}

	//命中结算：按概率击退目标，并附加流血/迟缓/易伤之一
	public static int onHit( Char attacker, Char defender, Weapon wep, int damage ){
		if (!(attacker instanceof Hero) || !isShotgun( wep )) return damage;
		if (defender == null || defender == attacker) return damage;

		float chance = wep.reloadShot ? wep.reloadAttackKickback() : wep.kickbackChance();
		if (chance <= 0f || Random.Float() >= chance) return damage;

		//击退：沿攻击者→目标方向再推一格（复用 Elastic 附魔的弹道延伸写法）
		Ballistica trajectory = new Ballistica( attacker.pos, defender.pos, Ballistica.STOP_TARGET );
		trajectory = new Ballistica( trajectory.collisionPos,
				trajectory.path.get( trajectory.path.size()-1 ), Ballistica.PROJECTILE );
		WandOfBlastWave.throwChar( defender, trajectory, KICKBACK_DISTANCE, true, false );

		//装弹期间的弱化一击不附加异常状态
		if (wep.reloadShot) return damage;

		int roll = Random.Int( 3 );
		if (roll == 0){
			Buff.affect( defender, Bleeding.class ).set( Math.max( 1, damage / 3f ) );
		} else if (roll == 1){
			Buff.prolong( defender, Cripple.class, DEBUFF_DURATION );
		} else {
			Buff.prolong( defender, Vulnerable.class, DEBUFF_DURATION );
		}
		if (defender.sprite != null){
			defender.sprite.showStatus( CharSprite.NEGATIVE,
					Messages.get( ShotgunMechanic.class, "debuff_" + roll ) );
		}
		return damage;
	}
}
