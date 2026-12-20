package com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.SG;

import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Weapon;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.watabou.utils.Bundle;

import java.util.ArrayList;

public class ColtDefenderMK1 extends ShotGun {

	//齐射模式：开启后每次攻击消耗全部弹量，弹量数即伤害段数
	private boolean volleyMode = false;

	{
		image = ItemSpriteSheet.COLT_DEFENDER_MK1;

		tier = 4;
		tag = Tag.SG;
		DLY = 0.8f;
		ACC = 2f;
	}

	@Override
	public float minBaseDmg(){
		return 3;
	}

	@Override
	public float maxBaseDmg(){
		return 12;
	}

	@Override
	public float minUpgrade(int lvl){
		return lvl;
	}

	@Override
	public float maxUpgrade(int lvl){
		return lvl * 4f;
	}

	@Override
	public int magSize(){
		return 8;
	}

	@Override
	public float kickbackChance(){
		return 0.05f;
	}

	@Override
	public float reloadMultiplier(){
		return 3f;
	}

	@Override
	public boolean volleyAttack(){
		return volleyMode;
	}

	@Override
	public float volleyReloadMultiplier(){
		return 4f;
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
			} else {
				volleyMode = !volleyMode;
				GLog.p( Messages.get( this, volleyMode ? "volley_on" : "volley_off" ) );
				hero.spendAndNext( Actor.TICK );
				updateQuickslot();
			}
		}
	}

	@Override
	public String status(){
		String status = super.status();
		return volleyMode ? status + Messages.get( this, "status_volley" ) : status;
	}

	private static final String VOLLEY_MODE = "colt_volley_mode";

	@Override
	public void storeInBundle( Bundle bundle ) {
		super.storeInBundle( bundle );
		bundle.put( VOLLEY_MODE, volleyMode );
	}

	@Override
	public void restoreFromBundle( Bundle bundle ) {
		super.restoreFromBundle( bundle );
		volleyMode = bundle.getBoolean( VOLLEY_MODE );
	}
}
