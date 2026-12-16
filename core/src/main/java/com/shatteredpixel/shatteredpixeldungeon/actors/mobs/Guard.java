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
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Amok;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Barrier;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.GuardShieldRetaliation;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Terror;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.items.AutoIdentify;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.KindOfWeapon;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfHealing;
import com.shatteredpixel.shatteredpixeldungeon.journal.IdentifyKnowledge;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.GuardSprite;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.watabou.utils.Bundle;
import com.watabou.utils.Random;

public class Guard extends Mob {

	{
		spriteClass = GuardSprite.class;
		faction = Faction.SANGVIS_FERRI;

		HP = HT = 300;
		EXP = 15;
		defenseSkill = 5;
		baseSpeed = 0.8f;
		maxLvl = 28;

        loot = new PotionOfHealing();
        lootChance = 0.5f;
	}

	@Override
	public int damageRoll() {
		return Random.NormalIntRange( 5, 15 );
	}

	@Override
	public int attackSkill( Char target ) {
		return 15;
	}

	@Override
	public int drRoll() {
		return Random.NormalIntRange(0, 5);
	}
	private int hitsToDisarm = 0;

	//护盾量：首次被攻击时剩余生命的 20%
	public static final float SHIELD_HP_FACTOR = 0.2f;
	//是否已经触发过护盾（只触发一次）
	protected boolean shieldTriggered = false;

	@Override
	public int defenseProc( Char enemy, int damage ) {
		//首次被攻击命中：获得相当于当前剩余生命 20% 的护盾，
		//并记录 10 回合后对当初攻击它的目标的必中反击（伤害等于护盾值）
		if (!shieldTriggered && damage > 0 && enemy != null && isAlive()) {
			shieldTriggered = true;
			int shield = Math.round( HP * SHIELD_HP_FACTOR );
			//复用项目已有的护盾/屏障机制
			Buff.affect( this, Barrier.class ).setShield( shield );
			Buff.affect( this, GuardShieldRetaliation.class ).setGuardShield( shield, enemy );
		}

		return super.defenseProc( enemy, damage );
	}

	@Override
	public int attackProc( Char enemy, int damage ) {
		damage = super.attackProc( enemy, damage );

		if (enemy == Dungeon.hero()) {

			Hero hero = Dungeon.hero();
			KindOfWeapon weapon = hero.belongings.weapon;

			if (weapon != null  && !weapon.cursed) {
				if (hitsToDisarm == 0) hitsToDisarm = Random.NormalIntRange(4, 8);

				if (--hitsToDisarm == 0) {
					hero.belongings.weapon = null;
					Dungeon.quickslot.convertToPlaceholder(weapon);
					Item.updateQuickslot();
					Dungeon.level.drop(weapon, hero.pos).sprite.drop();
					GLog.w(Messages.get(this, "disarm", weapon.name()));
				}
			}
		}

		return damage;
	}

	{
		immunities.add( Amok.class );
		immunities.add( Terror.class );
	}

    @Override
    public Item createLoot(){
        Dungeon.LimitedDrops.GUARD_HP.used();
        Item item = super.createLoot();
        //铁血卫士固定分支必掉治疗：实例级线索，看见掉落物即激活
        AutoIdentify.tagSingle(item, Dungeon.curFloorCode(), IdentifyKnowledge.Origin.MOB, "固定掉落的治疗药水。");
        return item;
    }
	@Override
	public float lootChance() {
		return super.lootChance() * (9F - Dungeon.LimitedDrops.GUARD_HP.count()) / 9F;
	}

	private static String DISARMHITS = "hitsToDisarm";
	private static String SHIELD_TRIGGERED = "shieldTriggered";

	@Override
	public void storeInBundle(Bundle bundle) {
		super.storeInBundle(bundle);
		bundle.put(DISARMHITS, hitsToDisarm);
		bundle.put(SHIELD_TRIGGERED, shieldTriggered);
	}

	@Override
	public void restoreFromBundle(Bundle bundle) {
		super.restoreFromBundle(bundle);
		hitsToDisarm = bundle.getInt(DISARMHITS);
		shieldTriggered = bundle.getBoolean(SHIELD_TRIGGERED);
	}
}
