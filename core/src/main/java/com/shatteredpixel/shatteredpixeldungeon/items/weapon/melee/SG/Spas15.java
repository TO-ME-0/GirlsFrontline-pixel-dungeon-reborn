package com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.SG;

import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Barkskin;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Barrier;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Weapon;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;

import java.util.ArrayList;

public class Spas15 extends ShotGun {

	{
		image = ItemSpriteSheet.SPAS15;

		tier = 5;
		tag = Tag.SG;
		DLY = 0.8f;
		ACC = 2f;
		DEF = 3;
		DEFUPGRADE = 2;
	}

	@Override
	public float minBaseDmg(){
		return 5;
	}

	@Override
	public float maxBaseDmg(){
		return 25;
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
				resonance( hero );
			}
		}
	}

	//音籁共鸣：获得当前总防御（护甲、武器、增益）2倍的护盾，至少2点
	private void resonance( Hero hero ){
		int totalDefense = 0;

		if (hero.belongings.armor() != null){
			totalDefense += hero.belongings.armor().DRMax();
		}
		if (hero.belongings.weapon() != null){
			totalDefense += hero.belongings.weapon().defenseFactor( hero );
		}
		Barkskin bark = hero.buff( Barkskin.class );
		if (bark != null){
			totalDefense += bark.level();
		}

		int shield = Math.max( 2, totalDefense * 2 );
		Buff.affect( hero, Barrier.class ).setShield( shield );

		GLog.p( Messages.get( this, "resonance", totalDefense, shield ) );
		hero.spendAndNext( Actor.TICK );
		updateQuickslot();
	}
}
