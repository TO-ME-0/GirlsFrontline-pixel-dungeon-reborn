package com.shatteredpixel.shatteredpixeldungeon.items.armor;

import com.shatteredpixel.shatteredpixeldungeon.Challenges;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.herotalent.WarriorTalent;
import com.watabou.utils.Random;

//B系列防弹插板基类：抵挡伤害额外判定，代价是移动速度与闪避下降
public abstract class BArmor extends Armor {

	//各阶初始抵挡上限与每级成长（B1 0-1/+1，B2 0-2/+2，B3 0-3/+2，B4 0-4/+3）
	private static final int[] DR_BASE = {1, 2, 3, 4};
	private static final int[] DR_GROWTH = {1, 2, 2, 3};
	//额外判定最多3次，减益上限30%
	private static final int MAX_EXTRA_ROLLS = 3;

	public BArmor( int tier ) {
		super( tier );
	}

	//基础额外判定1次，每升5级再增加1次
	public int extraDefenseRolls() {
		return Math.min(MAX_EXTRA_ROLLS, 1 + buffedLvl() / 5);
	}

	//每多一次额外判定，移动速度与闪避降低10%
	public float mobilityFactor() {
		return 1f - 0.1f * extraDefenseRolls();
	}

	@Override
	public int DRMax( int lvl ) {
		if (Dungeon.isChallenged(Challenges.NO_ARMOR)){
			return super.DRMax(lvl);
		}
		int idx = Math.max(0, Math.min(DR_BASE.length - 1, tier - 1));
		return Math.max(0, DR_BASE[idx] + DR_GROWTH[idx] * lvl + augment.defenseFactor(lvl));
	}

	@Override
	public int DRMin( int lvl ) {
		if (Dungeon.isChallenged(Challenges.NO_ARMOR)){
			return super.DRMin(lvl);
		}
		return 0;
	}

	//抵挡伤害额外判定：基础判定与额外判定合计取最优结果
	@Override
	public int drRoll( Char owner ) {
		int armDr = 0;
		int rolls = 1 + extraDefenseRolls();
		for (int i = 0; i < rolls; i++){
			armDr = Math.max(armDr, Random.NormalIntRange(DRMin(), DRMax()));
		}
		if (owner instanceof Hero) {
			Hero hero = (Hero) owner;
			if (hero.STR() < STRReq())
				armDr -= 2 * (STRReq() - hero.STR());
		}
		if (outside != null)
			armDr = Math.min(armDr, WarriorTalent.secondArmorCap());
		int dr = Math.max(0, armDr);
		if (inside != null) dr += inside.drRoll(owner);
		return dr;
	}

	@Override
	public float evasionFactor( Char owner, float evasion ) {
		return super.evasionFactor(owner, evasion) * mobilityFactor();
	}

	@Override
	public float speedFactor( Char owner, float speed ) {
		return super.speedFactor(owner, speed) * mobilityFactor();
	}
}
