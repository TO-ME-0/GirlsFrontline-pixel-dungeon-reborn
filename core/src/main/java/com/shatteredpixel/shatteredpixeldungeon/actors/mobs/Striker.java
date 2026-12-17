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

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.items.food.Food;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.StrikerSprite;
import com.shatteredpixel.shatteredpixeldungeon.ui.BuffIndicator;
import com.watabou.noosa.Image;
import com.watabou.noosa.audio.Sample;
import com.watabou.utils.Bundle;
import com.watabou.utils.Random;

public class Striker extends Mob {
	
	{
		spriteClass = StrikerSprite.class;
		faction = Faction.SANGVIS_FERRI;
		
		HP = HT = 70;
		defenseSkill = 30;
		
		EXP = 11;
		maxLvl = 21;
		
		loot = new Food();
		lootChance = 0.083f;

		properties.add(Property.UNDEAD);
	}
	
	@Override
	public int damageRoll() {
		return Random.NormalIntRange( 12, 25 );
	}
	
	@Override
	public int attackSkill( Char target ) {
		return 30;
	}
	
	@Override
	public float attackDelay() {
		return 0.333f;
	}
	
	@Override
	public int drRoll() {
		return Random.NormalIntRange(0, 2);
	}
	
	protected float focusCooldown = 0;
	
	//进入战斗（被惊动）后的前 8 个游戏回合内，攻击无视目标 10 点护甲
	public static final int ARMOR_PIERCE_TURNS = 8;
	public static final int ARMOR_PIERCE_AMOUNT = 10;
	protected int armorPierceTurns = 0;
	//上一回合是否已处于战斗状态，用于侦测“刚进入战斗”
	private boolean wasHunting = false;
	//破甲窗口整场只开一次：脱战再进战不会重新获得破甲
	private boolean pierceTriggered = false;
	
	@Override
	protected boolean act() {
		//首次进入战斗状态时开启破甲窗口（本回合的攻击即可生效），之后不再触发
		if (!pierceTriggered && !wasHunting && state == HUNTING) {
			armorPierceTurns = ARMOR_PIERCE_TURNS;
			pierceTriggered = true;
		}
		wasHunting = state == HUNTING;
		
		boolean result = super.act();
		
		//按游戏回合递减破甲剩余回合数
		if (armorPierceTurns > 0) armorPierceTurns--;
		
		if (buff(Focus.class) == null && state == HUNTING && focusCooldown <= 0) {
			Buff.affect( this, Focus.class );
		}
		return result;
	}
	
	//破甲只作用于护甲减免，不影响闪避与格挡判定
	@Override
	public int armorPierce() {
		return armorPierceTurns > 0 ? ARMOR_PIERCE_AMOUNT : 0;
	}
	
	@Override
    public void spend( float time) {
		focusCooldown -= time;
		super.spend( time );
	}
	@Override
	public void spendAttack(float time) {
		focusCooldown -= time;
		super.spendAttack(time);
	}
	@Override
	public void spendWait(float time){
		focusCooldown -= time;
		super.spendWait(time);
	}
	@Override
	public void spendMove(float time) {
		focusCooldown -= time;
		super.spendMove(time);
	}
	@Override
	public void spendAll(float time) {
		focusCooldown -= time;
		super.spendAll(time);
	}
	@Override
	public void move( int step, boolean travelling) {
		// moving reduces cooldown by an additional 0.67, giving a total reduction of 1.67f.
		// basically monks will become focused notably faster if you kite them.
		if (travelling) focusCooldown -= 0.67f;
		super.move( step, travelling);
	}
	
	@Override
	public String defenseVerb() {
		Focus f = buff(Focus.class);
		if (f == null) {
			return super.defenseVerb();
		} else {
			f.detach();
			if (sprite != null && sprite.visible) {
				Sample.INSTANCE.play(Assets.Sounds.HIT_PARRY, 1, Random.Float(0.96f, 1.05f));
			}
			focusCooldown = Random.NormalFloat( 6, 7 );
			return Messages.get(this, "parried");
		}
	}
	
	private static String FOCUS_COOLDOWN = "focus_cooldown";
	private static String ARMOR_PIERCE_LEFT = "armor_pierce_left";
	private static String WAS_HUNTING = "was_hunting";
	private static String PIERCE_TRIGGERED = "pierce_triggered";
	
	@Override
	public void storeInBundle( Bundle bundle ) {
		super.storeInBundle( bundle );
		bundle.put( FOCUS_COOLDOWN, focusCooldown );
		bundle.put( ARMOR_PIERCE_LEFT, armorPierceTurns );
		bundle.put( WAS_HUNTING, wasHunting );
		bundle.put( PIERCE_TRIGGERED, pierceTriggered );
	}
	
	@Override
	public void restoreFromBundle( Bundle bundle ) {
		super.restoreFromBundle( bundle );
		focusCooldown = bundle.getFloat( FOCUS_COOLDOWN );
		armorPierceTurns = bundle.getInt( ARMOR_PIERCE_LEFT );
		wasHunting = bundle.getBoolean( WAS_HUNTING );
		pierceTriggered = bundle.getBoolean( PIERCE_TRIGGERED );
	}
	
	public static class Focus extends Buff {
		
		{
			type = buffType.POSITIVE;
			announced = true;
		}
		
		@Override
		public int icon() {
			return BuffIndicator.MIND_VISION;
		}

		@Override
		public void tintIcon(Image icon) {
			icon.hardlight(0.25f, 1.5f, 1f);
		}

		@Override
		public String toString() {
			return Messages.get(this, "name");
		}
		
		@Override
		public String desc() {
			return Messages.get(this, "desc");
		}
	}
}
