package com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.SG;

import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Weapon;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.watabou.utils.Bundle;

import java.util.ArrayList;

public class Spas12 extends ShotGun {

	//荆棘护盾：下次射击附带当前护盾值100%的伤害
	private boolean thornShieldReady = false;

	{
		image = ItemSpriteSheet.SPAS12;

		tier = 4;
		tag = Tag.SG;
		ACC = 2f;
	}

	@Override
	public float minBaseDmg(){
		return 4;
	}

	@Override
	public float maxBaseDmg(){
		return 20;
	}

	@Override
	public float minUpgrade(int lvl){
		return lvl;
	}

	@Override
	public float maxUpgrade(int lvl){
		return lvl * 5f;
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
	public float consumeShotBonus( Hero hero ){
		if (!thornShieldReady) return 0f;

		thornShieldReady = false;
		updateQuickslot();
		int bonus = hero.shielding();
		if (bonus > 0){
			GLog.p( Messages.get( this, "thorn_hit", bonus ) );
		}
		return bonus;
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
			} else if (thornShieldReady) {
				GLog.i( Messages.get( this, "thorn_ready_already" ) );
			} else {
				thornShieldReady = true;
				GLog.p( Messages.get( this, "thorn_ready" ) );
				hero.spendAndNext( Actor.TICK );
				updateQuickslot();
			}
		}
	}

	@Override
	public String status(){
		String status = super.status();
		return thornShieldReady ? status + Messages.get( this, "status_thorn" ) : status;
	}

	private static final String THORN_READY = "spas12_thorn_ready";

	@Override
	public void storeInBundle( Bundle bundle ) {
		super.storeInBundle( bundle );
		bundle.put( THORN_READY, thornShieldReady );
	}

	@Override
	public void restoreFromBundle( Bundle bundle ) {
		super.restoreFromBundle( bundle );
		thornShieldReady = bundle.getBoolean( THORN_READY );
	}
}
