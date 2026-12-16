package com.shatteredpixel.shatteredpixeldungeon.actors.mobs;

import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.sprites.RipperSprite;
import com.watabou.utils.Random;

public class Ripper extends Mob {

    {
        spriteClass = RipperSprite.class;
        faction = Faction.REGULAR_ARMY;

        HP = HT = 30;
        defenseSkill = 10;

        EXP = 7;
        maxLvl = 15;
    }

    @Override
    public int damageRoll() {
        return Random.NormalIntRange( 5, 7 );
    }

    @Override
    public int attackSkill( Char target ) {
        return 18;
    }

    @Override
    public int drRoll() {
        return Random.NormalIntRange(0, 5);
    }

    @Override
    public float attackDelay() {
        return 0.5f;
    }

    //追加攻击的伤害倍率：命中后追加一次 0.5 倍伤害
    public static final float EXTRA_HIT_MULTI = 0.5f;

    //追加攻击正在进行中，避免 attackProc 在追加攻击里再次触发追加
    private boolean extraHitInProgress = false;

    @Override
    public int attackProc(Char enemy, int damage) {
        damage = super.attackProc(enemy, damage);

        //命中后追加一次 0.5 倍伤害：走同一套命中判定与伤害计算，目标已死亡则不追加
        if (!extraHitInProgress && enemy != null && enemy.isAlive()) {
            extraHitInProgress = true;
            attack(enemy, EXTRA_HIT_MULTI, 0f, 1f);
            extraHitInProgress = false;
        }

        return damage;
    }

    @Override
    public void damage(int dmg, Object src) {
        super.damage(dmg, src);

        int initialDefenceSkill = 10;

        if (isAlive()) {
            defenseSkill = initialDefenceSkill + ((HT-HP) / 3);
        }
    }
}
