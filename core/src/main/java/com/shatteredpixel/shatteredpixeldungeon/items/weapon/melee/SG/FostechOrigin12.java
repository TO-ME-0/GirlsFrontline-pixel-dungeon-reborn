package com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.SG;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.watabou.utils.Bundle;

public class FostechOrigin12 extends ShotGun {

	//临界星爆：连续击杀积累活跃度，每层提供1点穿甲，20层后不再消耗弹量
	private static final int MAX_ACTIVITY = 20;
	private static final float KILL_INTERVAL = 10f;

	private int activity = 0;
	private float lastKillTime = -1f;

	{
		image = ItemSpriteSheet.FOSTECH_ORIGIN12;

		tier = 5;
		tag = Tag.SG;
		DLY = 0.8f;
		ACC = 2f;
		RCH = 2;
	}

	@Override
	public float minBaseDmg(){
		return 5;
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
		return lvl * 6f;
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
		return 2f;
	}

	@Override
	public int armorPierce(){
		return activity;
	}

	@Override
	public boolean consumesAmmo(){
		return activity < MAX_ACTIVITY;
	}

	@Override
	public void onKill( Hero hero, Char enemy ){
		float now = Actor.now();

		if (lastKillTime >= 0f && now - lastKillTime < KILL_INTERVAL && activity < MAX_ACTIVITY){
			activity++;
			if (activity >= MAX_ACTIVITY){
				GLog.p( Messages.get( this, "activity_max" ) );
			} else {
				GLog.p( Messages.get( this, "activity_gain", activity ) );
			}
			updateQuickslot();
		}

		lastKillTime = now;
	}

	//换层时清空英雄身上所有 Origin-12 的活跃度（含背包中的）
	public static void clearAllActivity(){
		Hero hero = Dungeon.hero();
		if (hero == null) return;

		for (Item item : hero.belongings){
			if (item instanceof FostechOrigin12){
				FostechOrigin12 weapon = (FostechOrigin12)item;
				weapon.activity = 0;
				weapon.lastKillTime = -1f;
				weapon.updateQuickslot();
			}
		}
	}

	@Override
	public String status(){
		if (activity >= MAX_ACTIVITY){
			return Messages.get( this, "status_max" );
		}
		String status = super.status();
		return activity > 0 ? status + " A" + activity : status;
	}

	private static final String ACTIVITY = "origin12_activity";
	private static final String LAST_KILL_TIME = "origin12_last_kill_time";

	@Override
	public void storeInBundle( Bundle bundle ) {
		super.storeInBundle( bundle );
		bundle.put( ACTIVITY, activity );
		bundle.put( LAST_KILL_TIME, lastKillTime );
	}

	@Override
	public void restoreFromBundle( Bundle bundle ) {
		super.restoreFromBundle( bundle );
		activity = bundle.getInt( ACTIVITY );
		lastKillTime = bundle.contains( LAST_KILL_TIME ) ? bundle.getFloat( LAST_KILL_TIME ) : -1f;
	}
}
