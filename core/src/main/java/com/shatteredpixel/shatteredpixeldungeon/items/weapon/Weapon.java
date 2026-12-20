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


import com.shatteredpixel.shatteredpixeldungeon.Badges;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Berserk;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.DandelionOwner.VHS_Hack;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.EquipLevelUp;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.MagicImmune;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Talent;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.herotalent.GSH18Talent;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.herotalent.HuntressTalent;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.herotalent.WarriorTalent;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.herotalent.Type561Talent;
import com.shatteredpixel.shatteredpixeldungeon.items.DandelionOwner.CardCalculator;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.KindOfWeapon;
import com.shatteredpixel.shatteredpixeldungeon.items.bags.Bag;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfFuror;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfKing;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.ParchmentScrap;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.ShardOfOblivion;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.curses.Annoying;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.curses.Barbed;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.curses.Displacing;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.curses.Exhausting;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.curses.Fragile;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.curses.Friendly;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.curses.Polarized;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.curses.Sacrificial;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.curses.Wayward;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Blazing;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Blocking;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Blooming;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Chilling;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Corrupting;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Elastic;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Grim;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Kinetic;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Lucky;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Projecting;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Rend;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Shocking;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Unstable;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Vampiric;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.MissileWeapon;
import com.shatteredpixel.shatteredpixeldungeon.journal.Catalog;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.CharSprite;
import com.shatteredpixel.shatteredpixeldungeon.effects.FocusSpark;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndStartGame;
import com.watabou.noosa.particles.Emitter;
import com.watabou.utils.Bundlable;
import com.watabou.utils.Bundle;
import com.shatteredpixel.shatteredpixeldungeon.utils.Rng;
import com.watabou.utils.Random;
import com.watabou.utils.Reflection;

import java.util.ArrayList;
import java.util.Arrays;

abstract public class Weapon extends KindOfWeapon {

	public float    ACC = 1f;	// Accuracy modifier
	public float	DLY	= 1f;	// Speed modifier
	public int      RCH = 1;    // Reach modifier (only applies to melee hits)
    public int DEF = 0;
    public int DEFUPGRADE = 0;
	public int tier;
	public boolean UpdatedTierToLevel = false;

	public Item clone(Item item){
		Weapon weapon = (Weapon) item;
		super.clone(weapon);
		enchant(weapon.enchantment);
		augment = weapon.augment;
		masteryPotionBonus = weapon.masteryPotionBonus;
		curseInfusionBonus = weapon.curseInfusionBonus;
		enchantHardened = weapon.enchantHardened;
		return this;
	}
	@Override
	public void update(){
		super.update();
		if (Dungeon.isGameMode(WndStartGame.GameMode.IDENTIFY)){
			if (!UpdatedTierToLevel){
				boolean hasEnchant = enchantment != null;
				boolean curse = cursed;
				UpdatedTierToLevel = true;
				int workingTier = tier - 1;
				if (workingTier > 0) {
					upgrade(hasEnchant);
					workingTier--;
				}
				while (workingTier > 0){
					if (workingTier >= Random.Int(3)+1 )
						upgrade(hasEnchant);
					workingTier -= 3;
				}
				cursed = curse;
				if (this instanceof MissileWeapon && Random.Int(4) == 0)
					enchant();
			}
			tier = 10;
			while (STRReq() > Dungeon.hero().STR())
				tier--;
		}
	}

	protected boolean hasSameEnchant(Weapon item){
		if (enchantment == null && item.enchantment == null)
			return true;
		if (enchantment != null && item.enchantment != null)
			return enchantment.getClass() == item.enchantment.getClass();
		return false;
	}
	public enum Augment {
		SPEED   (0.7f, 0.6667f),
		DAMAGE  (1.5f, 1.6667f),
		NONE	(1.0f, 1.0000f);

		private float damageFactor;
		private float delayFactor;

		Augment(float dmg, float dly){
			damageFactor = dmg;
			delayFactor = dly;
		}

		public int damageFactor(int dmg){
			return Math.round(dmg * damageFactor);
		}

		public float delayFactor(float dly){
			return dly * delayFactor;
		}
	}
	
	public Augment augment = Augment.NONE;

	//磁轨加速弹已永久贴附（实现见 BeamFocuser / BeamFocusAttack）
	public boolean beamFocused = false;
	//射线攻击模式开关（贴附后默认为射线模式，可由更换弹夹按钮切换）
	public boolean beamRayMode = true;

	//迁移 3.3.8：鉴定所需使用次数改为可覆写方法，近战默认 20，投武覆写为 10
	protected int usesToID(){
		return 20;
	}
	protected float usesLeftToID = usesToID();
	protected float availableUsesToID = usesToID()/2f;
	
	public Enchantment enchantment;
	//附魔硬化：铁匠硬化服务，升级时按 +6 起的概率仅失去硬化而保留附魔（照搬 3.3.8）
	public boolean enchantHardened = false;
	public boolean curseInfusionBonus = false;
	public boolean masteryPotionBonus = false;
	public int enchantmentProc( Char attacker, Char defender, int damage ){
		if (enchantment == null)
			return damage;
		if (attacker.buff(MagicImmune.class) != null)
			return damage;
		VHS_Hack hack = attacker.buff(VHS_Hack.class);
		if (hack != null && hack.againstEnchant())
			return damage;
		return enchantment.proc( this, attacker, defender, damage );
	}
	//破甲：装备后英雄攻击无视的护甲点数，默认 0；特殊武器可覆写（如 M99）
	public int armorPierce(){
		return 0;
	}

	//是否消耗弹量，默认消耗；部分武器在满足条件后可无限射击（如 Fostech Origin-12）
	public boolean consumesAmmo(){
		return true;
	}

	//下一次射击附带的额外伤害，返回 0 表示无；调用后视为已消耗（如 SPAS-12 的荆棘护盾）
	public float consumeShotBonus( Hero hero ){
		return 0f;
	}

	//齐射模式：攻击消耗全部弹量，并按弹量数结算多次伤害（如 Colt 防卫者 MK1）
	public boolean volleyAttack(){
		return false;
	}

	//齐射后的装填延迟倍率
	public float volleyReloadMultiplier(){
		return 4f;
	}

	//击杀钩子：武器可从击杀中积累资源（如 Fostech Origin-12 的活跃度）
	public void onKill( Hero hero, Char enemy ){
	}

	//===== 霰弹枪（SG 词条）弹量机制，实现见 ShotgunMechanic =====
	//主动装填动作：消耗一回合补满弹量（弹量耗尽后攻击也会触发原地装填）
	public static final String AC_RELOAD = "RELOAD";
	//当前弹量，-1 表示尚未初始化（首次读取时按满弹处理）
	public int ammo = -1;
	//巨羚号角剩余的强化射击次数（3/2/1，0 表示未生效）
	public int hornCharges = 0;
	//本次攻击是否为"装弹期间打出的弱化一击"，不参与弹量消耗与异常附加
	public boolean reloadShot = false;

	//弹量上限，返回 0 表示该武器不使用弹量机制
	public int magSize(){
		return 0;
	}
	//命中后的击退概率
	public float kickbackChance(){
		return 0f;
	}
	//装弹耗时（攻击延迟/后摇的倍数）
	public float reloadMultiplier(){
		return 2f;
	}
	//装弹期间打出的弱化一击伤害倍率，返回 0 表示装弹期间无法攻击
	public float reloadAttackFactor(){
		return 0f;
	}
	//装弹期间弱化一击的击退概率
	public float reloadAttackKickback(){
		return kickbackChance();
	}

	//快捷栏/背包中显示当前弹量（仅霰弹枪）
	@Override
	public String status(){
		if (ShotgunMechanic.isShotgun(this)){
			return ShotgunMechanic.ammo(this) + "/" + magSize();
		}
		return super.status();
	}

	@Override
	public int proc( Char attacker, Char defender, int damage ) {

		damage = enchantmentProc(attacker, defender, damage);

		//迁移 3.3.8：投武无父且用掉最后一件时不进行鉴定（没有可鉴定的东西了）
		if (this instanceof MissileWeapon
				&& ((MissileWeapon) this).durabilityLeft() <= ((MissileWeapon) this).durabilityPerUse()
				&& ((MissileWeapon) this).getParent() == null){
			return damage;
		}

		if (!levelKnown && attacker == Dungeon.hero()) {
			float uses = Math.min( availableUsesToID, Talent.itemIDSpeedFactor(Dungeon.hero(), this) );
			availableUsesToID -= uses;
			usesLeftToID -= uses;
			if (usesLeftToID <= 0) {
				if (ShardOfOblivion.passiveIDDisabled()){
					//迁移 3.3.8：遗忘碎片禁用被动鉴定时，达到阈值提示"可手动鉴定"
					if (usesLeftToID > -1){
						GLog.p(Messages.get(ShardOfOblivion.class, "identify_ready"), name());
					}
					setIDReady();
				} else {
					identify();
					GLog.p( Messages.get(Weapon.class, "identify") );
					Badges.validateItemLevelAquired( this );
				}
			}
		}

		//霰弹枪（SG 词条）：命中后按概率击退目标，并附加流血/迟缓/易伤之一
		damage = ShotgunMechanic.onHit(attacker, defender, this, damage);

		return damage;
	}
	
	public void onHeroGainExp( float levelPercent, Hero hero ){
		levelPercent *= Talent.itemIDSpeedFactor(hero, this);
		if (!levelKnown && (isEquipped(hero) || this instanceof MissileWeapon) && availableUsesToID <= usesToID()/2f) {
			//gains enough uses to ID over 0.5 levels
			availableUsesToID = Math.min(usesToID()/2f, availableUsesToID + levelPercent * usesToID());
		}
	}
	
	private static final String USES_LEFT_TO_ID = "uses_left_to_id";
	private static final String AVAILABLE_USES  = "available_uses";
	private static final String ENCHANTMENT	    = "enchantment";
	private static final String ENCHANT_HARDENED = "enchant_hardened";
	private static final String CURSE_INFUSION_BONUS = "curse_infusion_bonus";
	private static final String MASTERY_POTION_BONUS = "mastery_potion_bonus";
	private static final String AUGMENT	        = "augment";
	private static final String BEAM_FOCUSED    = "beam_focused";
	private static final String BEAM_RAY_MODE   = "beam_ray_mode";
	private static final String TierThisRun		= "TierThisRun";
	private static final String FirstUpdateTier	= "FirstUpdateTier";
	private static final String SHOTGUN_AMMO		= "shotgun_ammo";
	private static final String HORN_CHARGES		= "horn_charges";

	@Override
	public void storeInBundle( Bundle bundle ) {
		super.storeInBundle( bundle );
		bundle.put( USES_LEFT_TO_ID, usesLeftToID );
		bundle.put( AVAILABLE_USES, availableUsesToID );
		bundle.put( ENCHANTMENT, enchantment );
		bundle.put( ENCHANT_HARDENED, enchantHardened );
		bundle.put( CURSE_INFUSION_BONUS, curseInfusionBonus );
		bundle.put( MASTERY_POTION_BONUS, masteryPotionBonus );
		bundle.put( AUGMENT, augment );
		bundle.put( BEAM_FOCUSED, beamFocused );
		bundle.put( BEAM_RAY_MODE, beamRayMode );
		bundle.put( FirstUpdateTier, UpdatedTierToLevel);
		bundle.put( TierThisRun, tier);
		bundle.put( SHOTGUN_AMMO, ammo );
		bundle.put( HORN_CHARGES, hornCharges );
	}

	@Override
	public void restoreFromBundle( Bundle bundle ) {
		super.restoreFromBundle( bundle );
		usesLeftToID = bundle.getFloat( USES_LEFT_TO_ID );
		availableUsesToID = bundle.getFloat( AVAILABLE_USES );
		enchantment = (Enchantment)bundle.get( ENCHANTMENT );
		enchantHardened = bundle.getBoolean( ENCHANT_HARDENED );
		curseInfusionBonus = bundle.getBoolean( CURSE_INFUSION_BONUS );
		masteryPotionBonus = bundle.getBoolean( MASTERY_POTION_BONUS );

		augment = bundle.getEnum(AUGMENT, Augment.class);
		beamFocused = bundle.getBoolean( BEAM_FOCUSED );
		//旧档无此键时默认为射线模式（与贴附后原行为一致）
		beamRayMode = bundle.contains( BEAM_RAY_MODE ) ? bundle.getBoolean( BEAM_RAY_MODE ) : true;
		UpdatedTierToLevel = bundle.getBoolean( FirstUpdateTier );
		if (bundle.contains( TierThisRun ))
			tier = bundle.getInt( TierThisRun );
		//旧档无弹量相关键时保持未初始化，首次读取时按满弹处理
		ammo = bundle.contains( SHOTGUN_AMMO ) ? bundle.getInt( SHOTGUN_AMMO ) : -1;
		hornCharges = bundle.getInt( HORN_CHARGES );
	}
	
	@Override
	public void reset() {
		super.reset();
		usesLeftToID = usesToID();
		availableUsesToID = usesToID()/2f;
	}

	//迁移 3.3.8：鉴定进度已达标（可在遗忘碎片下令被动鉴定就绪）
	public void setIDReady(){
		usesLeftToID = -1;
	}

	public boolean readyToIdentify(){
		return !isIdentified() && usesLeftToID <= 0;
	}

	@Override
	public boolean collect(Bag container) {
		if(super.collect(container)){
			if (Dungeon.hero() != null && Dungeon.hero().isAlive() && isIdentified() && enchantment != null){
				Catalog.setSeen(enchantment.getClass());
			}
			return true;
		} else {
			return false;
		}
	}

	@Override
	public Item identify(boolean byHero) {
		if (enchantment != null && byHero && Dungeon.hero() != null && Dungeon.hero().isAlive()){
			Catalog.setSeen(enchantment.getClass());
		}
		return super.identify(byHero);
	}

	//磁轨加速弹：贴附后为武器增加"更换弹夹"按钮（实现委托至 BeamFocusAttack）
	@Override
	public ArrayList<String> actions( Hero hero ) {
		ArrayList<String> actions = super.actions( hero );
		BeamFocusAttack.addActions( actions, this );
		//SG 霰弹枪：装备且未满弹时，可主动消耗一回合（装填）补满弹量
		if (ShotgunMechanic.isShotgun(this) && isEquipped(hero) && consumesAmmo()
				&& ShotgunMechanic.ammo(this) < magSize()){
			actions.add( AC_RELOAD );
		}
		return actions;
	}

	@Override
	public void execute( Hero hero, String action ) {
		super.execute( hero, action );
		BeamFocusAttack.executeAction( this, hero, action );

		if (action.equals( AC_RELOAD )){
			manualReload( hero );
		}
	}

	//主动装填：消耗一回合补满弹量；弹量不会随时间自动回复
	private void manualReload( Hero hero ){
		if (!ShotgunMechanic.isShotgun(this)) return;
		if (!isEquipped(hero)){
			GLog.w( Messages.get( Weapon.class, "not_equipped" ) );
			return;
		}
		if (ShotgunMechanic.ammo(this) >= magSize()){
			GLog.i( Messages.get( Weapon.class, "reload_full" ) );
			return;
		}

		ammo = magSize();
		updateQuickslot();
		if (hero.sprite != null){
			hero.sprite.showStatus( CharSprite.POSITIVE, Messages.get( Weapon.class, "reload_done", name() ) );
			hero.sprite.operate( hero.pos );
		}
		//主动装填耗时是战斗中弹尽紧急装填的两倍
		float emergencyReloadDelay = hero.attackDelay() * reloadMultiplier();
		hero.spendAndNext( emergencyReloadDelay * 2f );
	}

	@Override
	public float accuracyFactor( Char owner ) {
		
		int encumbrance = 0;
		
		if( owner instanceof Hero ){
			encumbrance = STRReq() - ((Hero)owner).STR();
		}

		if (hasEnchant(Wayward.class, owner))
			encumbrance = Math.max(2, encumbrance+2);

		float ACC = this.ACC;

		return encumbrance > 0 ? (float)(ACC / Math.pow( 1.5, encumbrance )) : ACC;
	}
	
	@Override
	public float delayFactor( Char owner ) {
		float delay = delayFuror(owner);
		if (owner instanceof Hero)
			return CardCalculator.cardDelayFactor((Hero) owner, delay, this);
		return delay;
	}
	public float delayFuror( Char owner ){
		float baseDelay = baseDelay(owner) * (1f/speedMultiplier(owner));
		if(baseDelay<2F)
			//攻速小于2回合，返回常态值，无论是基础攻速还是受一次狂怒增益后的攻速
			return baseDelay;

		if((1f/speedMultiplier(owner))>1F)
			//攻速乘数大于1时，即诅咒时，返回常态值
			return baseDelay;

		//受狂怒影响后攻速仍大于2回合，额外吃一倍狂怒戒指收益
		//吃两倍狂怒收益小于2回合时，设置为2回合
		//吃两倍狂怒后仍大于2回合，则返回两倍狂怒收益的攻速
		return Math.max(2, baseDelay* (1f/speedMultiplier(owner)));
	}
	protected float baseDelay( Char owner ){
		float delay = augment.delayFactor(DLY);
		if (owner instanceof Hero) {
			int encumbrance = STRReq() - ((Hero)owner).STR();
			if (encumbrance > 0){
				delay *= Math.pow( 1.2, encumbrance );
			}
			int str = Math.max(0, baseSTRReq() - ((Hero) owner).STR());
			String cause = "";
			if (owner.wholeTime())
				cause = "以完整回合盘初步判断武器等级。";
			else if (encumbrance <= 0)
				cause = "以没有超力惩罚初步判断武器等级。";
			if (owner.wholeTime() || encumbrance <= 0)
				guessLevel(STRNeed(str - Math.max(0, encumbrance)), cause);
		}

		return delay;
	}
	protected float speedMultiplier(Char owner ){
		return RingOfFuror.attackSpeedMultiplier(owner);
	}
	public int reach(Char owner){
		int reach = RCH;
		if (hasEnchant(Projecting.class, owner))
			reach++;
		return reach;
	}
	@Override
	public int reachFactor(Char owner) {
		int reach = reach(owner);
		// GSH18天赋：漫画之心/元气一餐射程加成（实现见 GSH18Talent）
		if (owner instanceof Hero) {
			reach += GSH18Talent.reachBonus((Hero) owner, tier);
		}
		
		return reach;
	}

    public int defenseFactor( Char owner ) {
        return DEF+DEFUPGRADE*buffedLvl();
    }

	public int STRReq(){
		return STRReq(true);
	}

	private int baseSTRReq(){
		int req = STRReq(0);
		if (masteryPotionBonus){
			req -= 2;
		}
		return req;
	}
	public int STRReq(boolean onUse){
		int lvl ;
		if (isIdentified() || onUse)
			lvl = level();
        else {
			lvl = TextGuessingLevel();
		}
		int req = STRReq(lvl);
		if (Dungeon.hero() != null && isEquipped(Dungeon.hero()))
			req += RingOfKing.updateMultiplier(Dungeon.hero());
		if (masteryPotionBonus){
			req -= 2;
		}
		return req;
	}

	public abstract int STRReq(int lvl);

	protected static int STRReq(int tier, int lvl){
		lvl = Math.max(0, lvl);

		//strength req decreases at +1,+3,+6,+10,etc.
		return (8 + tier * 2) - (int)(Math.sqrt(8 * lvl + 1) - 1)/2;
	}

	@Override
	public int level() {
		int level = super.level();
		if (curseInfusionBonus) level += 1 + level/6;
		return level;
	}
	
	//overrides as other things can equip these
	@Override
	public int buffedLvl( int lvl ) {
        int level = super.buffedLvl(lvl);
		if (isEquipped( Dungeon.hero() )){
            // 56-1式天赋：火线补给T4-2电解糖分（实现见 Type561Talent）
            level += Type561Talent.weaponLevelBonus(Dungeon.hero());
			level += RingOfKing.updateMultiplier(Dungeon.hero());
			// GSH18天赋：伴星同调——未来之星副武器有效等级向主武器看齐（实现见 GSH18Talent）
			level += GSH18Talent.companionStarSyncBonus(Dungeon.hero(), this);
		}
        return level;
	}
	
	@Override
	public Item upgrade() {
		return upgrade(false);
	}
	
	public Item upgrade(boolean enchant ) {

		if (enchant){
			if (enchantment == null){
				enchant(Enchantment.random());
			}
		} else if (enchantment != null) {
			//硬化后：从 +6 起按 10/20/40/80/100% 概率失去硬化（附魔保留）
			if (enchantHardened){
				if (level() >= 6 && Random.Float(10) < Math.pow(2, level()-6)){
					enchantHardened = false;
				}
			//诅咒附魔仍为固定 1/3 概率移除
			} else if (hasCurseEnchant()){
				if (Random.Int(3) == 0) enchant(null);
			//未硬化：从 +4 起按 10/20/40/80/100% 概率丢失附魔
			} else if (level() >= 4 && Random.Float(10) < Math.pow(2, level()-4)){
				enchant(null);
			}
		}
		
		cursed = false;
		
		return super.upgrade();
	}

	@Override
	public String name() {
		if (enchantment == null)
			return super.name();
		if (cursedKnown || !enchantment.curse() || Dungeon.isGameMode(WndStartGame.GameMode.IDENTIFY))
			return enchantment.name( super.name() );
		return super.name();
	}
	protected float enchantChance	= 1F;
	protected float cursedChance	= 1F;
	@Override
	public Item random() {
		//+0: 75% (3/4)
		//+1: 20% (4/20)
		//+2: 5%  (1/20)
		int n = 0;
		if (Random.Int(4) == 0) {
			n++;
			if (Random.Int(5) == 0) {
				n++;
			}
		}
		level(n);

		//we use a separate RNG here so that variance due to things like parchment scrap
		//does not affect levelgen
		try (Rng.Scope s = Rng.nextSubstream()) {

			//30% chance to be cursed
			//10% chance to be enchanted
			//羊皮纸碎片饰品：改变诅咒/附魔出现概率（实现见 ParchmentScrap）
			float effectRoll = Random.Float();
			if (effectRoll < 0.3F * cursedChance * ParchmentScrap.curseChanceMultiplier()) {
				enchant(Enchantment.randomCurse());
				cursed = true;
			} else if (effectRoll >= (1F - 0.1F * enchantChance * ParchmentScrap.enchantChanceMultiplier())){
				enchant();
			}

		}

		return this;
	}
	
	public Weapon enchant( Enchantment ench ) {
		if (ench == null || !ench.curse()) curseInfusionBonus = false;
		enchantment = ench;
		updateQuickslot();
		if (ench != null && isIdentified() && Dungeon.hero() != null
				&& Dungeon.hero().isAlive() && Dungeon.hero().belongings.contains(this)){
			Catalog.setSeen(ench.getClass());
		}
		return this;
	}

	public Weapon enchant() {

		Class<? extends Enchantment> oldEnchantment = enchantment != null ? enchantment.getClass() : null;
		Enchantment ench = Enchantment.random( oldEnchantment );

		return enchant( ench );
	}

	public boolean hasEnchant(Class<?extends Enchantment> type, Char owner) {
		if (enchantment == null)
			return false;
		if (owner.buff(MagicImmune.class) != null)
			return false;
		VHS_Hack hack = owner.buff(VHS_Hack.class);
		if (hack != null && hack.againstEnchant())
			return false;
		return enchantment.getClass() == type;
	}
	
	//these are not used to process specific enchant effects, so magic immune doesn't affect them
	public boolean hasGoodEnchant(){
		return enchantment != null && !enchantment.curse();
	}

	public boolean hasCurseEnchant(){
		return enchantment != null && enchantment.curse();
	}

	@Override
	public ItemSprite.Glowing glowing() {
		return enchantment != null && (cursedKnown || !enchantment.curse()) ? enchantment.glowing() : null;
	}

	@Override
	public Emitter emitter() {
		//磁轨加速弹已贴附且处于射线模式：贴图上闪烁蓝白色光粒（仿战士纹章的 RED_LIGHT）
		if (!beamFocused || !beamRayMode) return super.emitter();
		Emitter emitter = new Emitter();
		emitter.pos( ItemSpriteSheet.film.width(image)/2f + 2f, ItemSpriteSheet.film.height(image)/3f );
		emitter.fillTarget = false;
		emitter.pour( FocusSpark.FACTORY, 0.6f );
		return emitter;
	}

	public static abstract class Enchantment implements Bundlable {
		
		public static final Class<?>[] common = new Class<?>[]{
				Blazing.class, Chilling.class, Kinetic.class, Shocking.class};
		
		public static final Class<?>[] uncommon = new Class<?>[]{
				Blocking.class, Blooming.class, Elastic.class,
				Lucky.class, Projecting.class, Unstable.class, Rend.class};
		
		public static final Class<?>[] rare = new Class<?>[]{
				Corrupting.class, Grim.class, Vampiric.class};
		
		private static final float[] typeChances = new float[]{
				50, //12.5% each
				40, //6.67% each
				10  //3.33% each
		};
		
		public static final Class<?>[] curses = new Class<?>[]{
				Annoying.class, Displacing.class, Exhausting.class, Fragile.class,
				Sacrificial.class, Wayward.class, Polarized.class, Friendly.class,
				Barbed.class
		};
		
			
		public abstract int proc( Weapon weapon, Char attacker, Char defender, int damage );

		protected float procChanceMultiplier( Char attacker ){
			float multi = 1f;
			if (attacker instanceof Hero){
				// 战士（UMP45）怒能催化 + 冲击波痕（实现见 WarriorTalent）
				multi += WarriorTalent.enchantProcChanceBonus((Hero) attacker);
				// 女猎（隼）幽魂之刃T4（实现见 HuntressTalent）
				multi += HuntressTalent.spiritBladesEnchantBonus(attacker);
			}
			return multi;
		}

		public String name() {
			if (!curse())
				return name( Messages.get(this, "enchant"));
			else
				return name( Messages.get(Item.class, "curse"));
		}

		public String name( String weaponName ) {
			return Messages.get(this, "name", weaponName);
		}

		public String desc() {
			return Messages.get(this, "desc");
		}

		public boolean curse() {
			return false;
		}

		@Override
		public void restoreFromBundle( Bundle bundle ) {
		}

		@Override
		public void storeInBundle( Bundle bundle ) {
		}
		
		public abstract ItemSprite.Glowing glowing();

		@SafeVarargs
        public static Enchantment random(Class<? extends Enchantment> ... toIgnore ) {
			switch(Random.chances(typeChances)){
				case 0: default:
					return randomCommon( toIgnore );
				case 1:
					return randomUncommon( toIgnore );
				case 2:
					return randomRare( toIgnore );
			}
		}

        @SafeVarargs
        public static Enchantment randomCommon(Class<? extends Enchantment> ... toIgnore ) {
			ArrayList<Class<?>> enchants = new ArrayList<>(Arrays.asList(common));
			enchants.removeAll(Arrays.asList(toIgnore));
			if (enchants.isEmpty()) {
				return random();
			} else {
				return (Enchantment) Reflection.newInstance(Random.element(enchants));
			}
		}

        @SafeVarargs
        public static Enchantment randomUncommon(Class<? extends Enchantment> ... toIgnore ) {
			ArrayList<Class<?>> enchants = new ArrayList<>(Arrays.asList(uncommon));
			enchants.removeAll(Arrays.asList(toIgnore));
			if (enchants.isEmpty()) {
				return random();
			} else {
				return (Enchantment) Reflection.newInstance(Random.element(enchants));
			}
		}

		@SafeVarargs
        public static Enchantment randomRare(Class<? extends Enchantment> ... toIgnore ) {
			ArrayList<Class<?>> enchants = new ArrayList<>(Arrays.asList(rare));
			enchants.removeAll(Arrays.asList(toIgnore));
			if (enchants.isEmpty()) {
				return random();
			} else {
				return (Enchantment) Reflection.newInstance(Random.element(enchants));
			}
		}

		@SafeVarargs
        public static Enchantment randomCurse(Class<? extends Enchantment> ... toIgnore ){
			ArrayList<Class<?>> enchants = new ArrayList<>(Arrays.asList(curses));
			enchants.removeAll(Arrays.asList(toIgnore));
			if (enchants.isEmpty()) {
				return random();
			} else {
				return (Enchantment) Reflection.newInstance(Random.element(enchants));
			}
		}
		
	}
}
