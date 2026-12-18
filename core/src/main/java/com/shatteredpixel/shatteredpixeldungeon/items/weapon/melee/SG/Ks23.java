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

package com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.SG;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Blindness;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.SensorJam;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Weapon;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.scenes.CellSelector;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;

import java.util.ArrayList;

public class Ks23 extends ShotGun {

	//闪光弹：致盲与精准降级的持续时间（回合）
	private static final float FLASH_DURATION = 3f;

	{
		image = ItemSpriteSheet.KS23;

		tier = 3;
		tag = Tag.SG;
		ACC = 2f; //17.5% boost to accuracy

		BASE_COOLDOWN_TURNS = 150;
		defaultAction = AC_SKILL;
	}

	@Override
	public int magSize(){
		return 4;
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
				GameScene.selectCell( flashSelector );
			}
		}
	}

	//闪光弹：选取射程内一个敌人，必定使其环境感知模块损坏并大幅降低精准
	private final CellSelector.Listener flashSelector = new CellSelector.Listener() {
		@Override
		public void onSelect( Integer target ) {
			if (target == null) return;

			Hero hero = Dungeon.hero();
			Ks23 gun = (Ks23) curItem;
			Char enemy = Actor.findChar( target );

			if (enemy == null || enemy.alignment == Char.Alignment.ALLY || !enemy.isAlive()) {
				GLog.w( Messages.get( gun, "no_target" ) );
				return;
			}
			if (Dungeon.level.distance( hero.pos, target ) > gun.reachFactor( hero )) {
				GLog.w( Messages.get( gun, "target_too_far" ) );
				return;
			}

			Buff.prolong( enemy, Blindness.class, FLASH_DURATION );
			Buff.prolong( enemy, SensorJam.class, FLASH_DURATION );
			if (enemy.sprite != null) {
				enemy.sprite.flash();
			}
			GLog.p( Messages.get( gun, "flash_success", enemy.name() ) );

			hero.spendAndNext( Actor.TICK );
			coolDownLeft = BASE_COOLDOWN_TURNS;
			updateQuickslot();
		}

		@Override
		public String prompt() {
			return Messages.get( Ks23.class, "select_target" );
		}
	};
}
