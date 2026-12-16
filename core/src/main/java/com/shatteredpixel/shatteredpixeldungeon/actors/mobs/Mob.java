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
import com.shatteredpixel.shatteredpixeldungeon.Badges;
import com.shatteredpixel.shatteredpixeldungeon.Challenges;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.Statistics;
import com.shatteredpixel.shatteredpixeldungeon.journal.CatalogProperty;
import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Adrenaline;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.AllyBuff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Amok;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.ChampionEnemy;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Charm;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Corruption;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Dread;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Hunger;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Preparation;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Sleep;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.SoulMark;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Terror;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Talent;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.herotalent.MageTalent;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.herotalent.RogueTalent;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.herotalent.WarriorTalent;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.abilities.ArmorAbility;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.DirectableAlly;
import com.shatteredpixel.shatteredpixeldungeon.effects.CellEmitter;
import com.shatteredpixel.shatteredpixeldungeon.effects.Speck;
import com.shatteredpixel.shatteredpixeldungeon.effects.Surprise;
import com.shatteredpixel.shatteredpixeldungeon.effects.Wound;
import com.shatteredpixel.shatteredpixeldungeon.effects.particles.ShadowParticle;
import com.shatteredpixel.shatteredpixeldungeon.items.DandelionOwner.CardSelector;
import com.shatteredpixel.shatteredpixeldungeon.items.Generator;
import com.shatteredpixel.shatteredpixeldungeon.items.AutoIdentify;
import com.shatteredpixel.shatteredpixeldungeon.items.Gold;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.LloydsBeacon;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.MasterThievesArmband;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.TalismanOfForesight;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.TimekeepersHourglass;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.Ring;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfWealth;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.exotic.ExoticPotion;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.exotic.ExoticScroll;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.ExoticCrystals;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.ShardOfOblivion;
import com.shatteredpixel.shatteredpixeldungeon.items.stones.StoneOfAggression;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.Wand;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.SpiritBow;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Lucky;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.MissileWeapon;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.darts.Dart;
import com.shatteredpixel.shatteredpixeldungeon.journal.Catalog;
import com.shatteredpixel.shatteredpixeldungeon.journal.IdentifyKnowledge;
import com.shatteredpixel.shatteredpixeldungeon.journal.Notes;
import com.shatteredpixel.shatteredpixeldungeon.levels.Level;
import com.shatteredpixel.shatteredpixeldungeon.levels.features.Chasm;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.Trap;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.plants.Swiftthistle;
import com.shatteredpixel.shatteredpixeldungeon.sprites.CharSprite;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.watabou.noosa.audio.Sample;
import com.watabou.utils.Bundle;
import com.watabou.utils.PathFinder;
import com.watabou.utils.PointF;
import com.watabou.utils.Random;
import com.watabou.utils.Reflection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedList;

public abstract class Mob extends Char implements MobDamage, CatalogProperty {

	{
		actPriority = MOB_PRIO;
		
		alignment = Alignment.ENEMY;
	}
	
	private static final String	TXT_DIED	= "You hear something died in the distance";
	public boolean haveToBleed() {
		return true;
	}
	protected static final String TXT_NOTICE1	= "?!";
	protected static final String TXT_RAGE		= "#$%^";
	protected static final String TXT_EXP		= "%+dEXP";

	public AiState SLEEPING     = new Sleeping();
	public AiState HUNTING		= new Hunting();
	public AiState WANDERING	= new Wandering();
	public AiState INVESTIGATING= new Investigating();
	public AiState FLEEING		= new Fleeing();
	public AiState PASSIVE		= new Passive();
	public AiState state = SLEEPING;

	//金库“潜行玩法”状态（对应 4.0 的 StealthGameplay AI，仅金库怪物启用）：
	//怪物只在自己房间的固定巡逻点间移动，且按朝向/距离的锥形视野发现玩家，不会追出房间
	protected boolean usingStealthGamePlay;
	//首次发现玩家当回合的警觉概率更低
	private int investigatingTurns;
	//巡逻点与当前下标（由金库房间在生成怪物时写入）
	private int wanderPosIdx;
	private int[] wanderPositions;
	//上一次移动前的位置，用于潜行时的朝向判定
	protected int previousPos = -1;
	
	public Class<? extends CharSprite> spriteClass;

	//敌对阵营：同一阵营互不攻击，不同阵营相遇时会互相攻击；NONE 表示中立（保持原版只打玩家的行为）
	public enum Faction{
		NONE,
		PARA_DEUS,      //帕拉蒂斯
		REGULAR_ARMY,   //正规军
		SANGVIS_FERRI   //铁血工造
	}
	public Faction faction = Faction.NONE;
	
	public int target = -1;
	
	public int defenseSkill = 0;
	
	public int EXP = 1;
	public int maxLvl = Hero.MAX_LEVEL;

	public boolean enemySeen;
	protected boolean alerted = false;

	//玩家方是否参与过对该怪的伤害输出（直接攻击/盟友/法杖/职业技能/物品道具）；
	// 全程未参与时，死亡不结算经验、不计入击杀、图鉴不记录（阵营互斗击杀不给玩家白送收益）
	private boolean heroDamaged = false;

	protected static final float TIME_TO_WAKE_UP = 1f;
	
	private static final String STATE	= "state";
	private static final String SEEN	= "seen";
	private static final String TARGET	= "target";
	private static final String MAX_LVL	= "max_lvl";
	private static final String HERO_DAMAGED = "hero_damaged";
	private static final String USING_STEALTH = "using_stealth";
	private static final String INVEST_TURNS = "invest_turns";
	private static final String WANDER_POSITIONS = "wander_positions";
	private static final String WANDER_POS_IDX = "wander_pos_idx";
	@Override
	public void storeInBundle( Bundle bundle ) {
		
		super.storeInBundle( bundle );

		storeState(bundle);
		bundle.put( SEEN, enemySeen );
		bundle.put( TARGET, target );
		bundle.put( MAX_LVL, maxLvl );
		bundle.put( HERO_DAMAGED, heroDamaged );

		bundle.put( USING_STEALTH, usingStealthGamePlay );
		if (usingStealthGamePlay){
			bundle.put(INVEST_TURNS, investigatingTurns);
			if (wanderPositions != null){
				bundle.put(WANDER_POSITIONS, wanderPositions);
				bundle.put(WANDER_POS_IDX, wanderPosIdx);
			}
		}
	}
	@Override
	public void restoreFromBundle( Bundle bundle ) {
		
		super.restoreFromBundle( bundle );

		//必须在还原 state 之前切到潜行 AI，否则读档后怪物又退回普通追猎逻辑
		if (bundle.getBoolean(USING_STEALTH)) {
			activateStealthGameplayBehaviour();

			investigatingTurns = bundle.getInt(INVEST_TURNS);
			if (bundle.contains(WANDER_POSITIONS)) {
				wanderPositions = bundle.getIntArray(WANDER_POSITIONS);
				wanderPosIdx = bundle.getInt(WANDER_POS_IDX);
			}
		}

		state = restoreState(bundle.getString( STATE ));

		enemySeen = bundle.getBoolean( SEEN );

		target = bundle.getInt( TARGET );

		if (bundle.contains(MAX_LVL)) maxLvl = bundle.getInt(MAX_LVL);
		if (bundle.contains(HERO_DAMAGED)) heroDamaged = bundle.getBoolean(HERO_DAMAGED);
	}
	protected void storeState( Bundle bundle ){
		if (state == SLEEPING)
			bundle.put( STATE, Sleeping.TAG );
		else if (state == WANDERING)
			bundle.put( STATE, Wandering.TAG );
		else if (state == INVESTIGATING)
			bundle.put( STATE, Investigating.TAG );
		else if (state == HUNTING)
			bundle.put( STATE, Hunting.TAG );
		else if (state == FLEEING)
			bundle.put( STATE, Fleeing.TAG );
		else if (state == PASSIVE)
			bundle.put( STATE, Passive.TAG );
	}
	protected AiState restoreState( String state ){
		switch (state){
			case Sleeping.TAG: default:
				return SLEEPING;
			case Wandering.TAG:
				return WANDERING;
			case Investigating.TAG:
				return INVESTIGATING;
			case Hunting.TAG:
				return HUNTING;
			case Fleeing.TAG:
				return FLEEING;
			case Passive.TAG:
				return PASSIVE;
		}
	}
	@Override
    public CharSprite sprite() {
		return Reflection.newInstance(spriteClass);
	}
	public Notes.Landmark landmark(){
		return null;
	}
	
	@Override
	protected boolean act() {
		
		super.act();
		
		boolean justAlerted = alerted;
		alerted = false;
		
		if (justAlerted){
			sprite.showAlert();
		} else {
			sprite.hideAlert();
			sprite.hideLost();
		}
		
		if (paralysed > 0) {
			enemySeen = false;
			spendWait( TICK );
			return true;
		}

		if (buff(Terror.class) != null || buff(Dread.class) != null ){
			state = FLEEING;
		}
		
		enemy = chooseEnemy();
		
		boolean enemyInFOV = enemy != null && enemy.isAlive() && fieldOfView[enemy.pos] && enemy.invisible <= 0;

		return state.act( enemyInFOV, justAlerted );
	}
	
	//FIXME this is sort of a band-aid correction for allies needing more intelligent behaviour
	protected boolean intelligentAlly = false;
	
	protected Char chooseEnemy() {

		Dread dread = buff( Dread.class );
		if (dread != null) {
			Char source = (Char)Actor.findById( dread.object );
			if (source != null) {
				return source;
			}
		}

		Terror terror = buff( Terror.class );
		if (terror != null) {
			Char source = (Char)Actor.findById( terror.object );
			if (source != null) {
				return source;
			}
		}
		
		//if we are an alert enemy, auto-hunt a target that is affected by aggression, even another enemy
		if (alignment == Alignment.ENEMY && state != PASSIVE && state != SLEEPING) {
			if (enemy != null && enemy.buff(StoneOfAggression.Aggression.class) != null){
				state = HUNTING;
				return enemy;
			}
			for (Char ch : Actor.chars()) {
				if (ch != this && fieldOfView[ch.pos] &&
						ch.buff(StoneOfAggression.Aggression.class) != null) {
					state = HUNTING;
					return ch;
				}
			}
		}

		//find a new enemy if..
		boolean newEnemy = false;
		//we have no enemy, or the current one is dead/missing
		if ( enemy == null || !enemy.isAlive() || !Actor.chars().contains(enemy) || state == WANDERING) {
			newEnemy = true;
		//We are amoked and current enemy is the hero
		} else if (buff( Amok.class ) != null && enemy == Dungeon.hero()) {
			newEnemy = true;
		//We are charmed and current enemy is what charmed us
		} else if (buff(Charm.class) != null && buff(Charm.class).object == enemy.id()) {
			newEnemy = true;
		}

		//additionally, if we are an ally, find a new enemy if...
		if (!newEnemy && alignment == Alignment.ALLY){
			//current enemy is also an ally
			if (enemy.alignment == Alignment.ALLY){
				newEnemy = true;
			//current enemy is invulnerable
			} else if (enemy.isInvulnerable(getClass())){
				newEnemy = true;
			}
		}

		if ( newEnemy ) {

			HashSet<Char> enemies = new HashSet<>();

			//if we are amoked...
			if ( buff(Amok.class) != null) {
				//try to find an enemy mob to attack first.
				for (Mob mob : Dungeon.level.mobs)
					if (mob.alignment == Alignment.ENEMY && mob != this
							&& fieldOfView[mob.pos] && mob.invisible <= 0) {
						enemies.add(mob);
					}
				
				if (enemies.isEmpty()) {
					//try to find ally mobs to attack second.
					for (Mob mob : Dungeon.level.mobs)
						if (mob.alignment == Alignment.ALLY && mob != this
								&& fieldOfView[mob.pos] && mob.invisible <= 0) {
							enemies.add(mob);
						}
					
					if (enemies.isEmpty()) {
						//try to find the hero third
						if (fieldOfView[Dungeon.hero().pos] && Dungeon.hero().invisible <= 0) {
							enemies.add(Dungeon.hero());
						}
					}
				}
				
			//if we are an ally...
			} else if ( alignment == Alignment.ALLY ) {
				//look for hostile mobs to attack
				for (Mob mob : Dungeon.level.mobs)
					if (mob.alignment == Alignment.ENEMY && fieldOfView[mob.pos]
							&& mob.invisible <= 0 && !mob.isInvulnerable(getClass()))
						//intelligent allies do not target mobs which are passive, wandering, or asleep
						if (!intelligentAlly ||
								(mob.state != mob.SLEEPING && mob.state != mob.PASSIVE && mob.state != mob.WANDERING)) {
							enemies.add(mob);
						}
				
			//if we are an enemy...
			} else if (alignment == Alignment.ENEMY) {
				//look for ally mobs to attack
				for (Mob mob : Dungeon.level.mobs)
					if (mob.alignment == Alignment.ALLY && fieldOfView[mob.pos] && mob.invisible <= 0)
						enemies.add(mob);

				//阵营互斗：属于某一阵营的怪物，会把不同阵营的怪物也视为敌人
				if (faction != Faction.NONE) {
					for (Mob mob : Dungeon.level.mobs)
						if (mob != this && mob.faction != Faction.NONE && mob.faction != faction
								&& mob.isAlive() && mob.alignment == Alignment.ENEMY
								&& fieldOfView[mob.pos] && mob.invisible <= 0)
							enemies.add(mob);
				}

				//and look for the hero
				if (fieldOfView[Dungeon.hero().pos] && Dungeon.hero().invisible <= 0) {
					enemies.add(Dungeon.hero());
				}
				
			}

			//do not target anything that's charming us
			Charm charm = buff( Charm.class );
			if (charm != null){
				Char source = (Char)Actor.findById( charm.object );
				if (source != null && enemies.contains(source) && enemies.size() > 1){
					enemies.remove(source);
				}
			}

			//neutral characters in particular do not choose enemies.
			if (enemies.isEmpty()){
				return null;
			} else {
				//go after the closest potential enemy, preferring the hero if two are equidistant
				Char closest = null;
				for (Char curr : enemies){
					if (closest == null
							|| Dungeon.level.distance(pos, curr.pos) < Dungeon.level.distance(pos, closest.pos)
							|| Dungeon.level.distance(pos, curr.pos) == Dungeon.level.distance(pos, closest.pos) && curr == Dungeon.hero()){
						closest = curr;
					}
				}
				return closest;
			}

		} else
			return enemy;
	}
	
	@Override
	public void add( Buff buff ) {
		super.add( buff );
		if (buff instanceof Amok || buff instanceof AllyBuff) {
			state = HUNTING;
		} else if (buff instanceof Terror || buff instanceof Dread) {
			state = FLEEING;
		} else if (buff instanceof Sleep) {
			state = SLEEPING;
			postpone( Sleep.SWS );
		}
	}
	
	@Override
	public void remove( Buff buff ) {
		super.remove( buff );
		if ((buff instanceof Terror && buff(Dread.class) == null)
				|| (buff instanceof Dread && buff(Terror.class) == null)) {
			if (enemySeen) {
                sprite.showStatus(CharSprite.NEGATIVE, Messages.get(this, "rage"));
				if (getClass() != RatXMAS.class)
					state = HUNTING;
            } else {
				if (getClass() != RatXMAS.class)
					state = WANDERING;
            }
		}
	}
	
	protected boolean canAttack( Char enemy ) {
		if (Dungeon.level.adjacent( pos, enemy.pos )){
			return true;
		}
		for (ChampionEnemy buff : buffs(ChampionEnemy.class)){
			if (buff.canAttackWithExtraReach( enemy )){
				return true;
			}
		}
		return false;
	}
	
	protected boolean getCloser( int target ) {
		
		if (rooted || target == pos) {
			return false;
		}

		int step = -1;

		if (Dungeon.level.adjacent( pos, target )) {

			path = null;

			if (Actor.findChar( target ) == null
					&& (Dungeon.level.passable[target] || (flying && Dungeon.level.avoid[target]) || isExtraPassable(target))
					&& (!Char.hasProp(this, Char.Property.LARGE) || Dungeon.level.openSpace[target])
					&& Dungeon.level.canStep( pos, target )) {
				step = target;
			}

		} else {

			boolean newPath = false;
			//scrap the current path if it's empty, no longer connects to the current location
			//or if it's extremely inefficient and checking again may result in a much better path
			if (path == null || path.isEmpty()
					|| !Dungeon.level.adjacent(pos, path.getFirst())
					|| path.size() > 2*Dungeon.level.distance(pos, target))
				newPath = true;
			else if (path.getLast() != target) {
				//if the new target is adjacent to the end of the path, adjust for that
				//rather than scrapping the whole path.
				if (Dungeon.level.adjacent(target, path.getLast())) {
					int last = path.removeLast();

					if (path.isEmpty()) {

						//shorten for a closer one
						if (Dungeon.level.adjacent(target, pos)) {
							path.add(target);
						//extend the path for a further target
						} else {
							path.add(last);
							path.add(target);
						}

					} else {
						//if the new target is simply 1 earlier in the path shorten the path
						if (path.getLast() == target) {

						//if the new target is closer/same, need to modify end of path
						} else if (Dungeon.level.adjacent(target, path.getLast())) {
							path.add(target);

						//if the new target is further away, need to extend the path
						} else {
							path.add(last);
							path.add(target);
						}
					}

				} else {
					newPath = true;
				}

				//路径缩短/延长/拼接产生的新末端转移需校验单向，非法则重算
				if (!newPath && !path.isEmpty() && path.getLast() == target) {
					int prev = path.size() >= 2 ? path.get(path.size() - 2) : pos;
					if (!Dungeon.level.canStep( prev, target )) {
						newPath = true;
					}
				}

			}

			//checks if the next cell along the current path can be stepped into
			if (!newPath) {
				int nextCell = path.removeFirst();
				if ((!Dungeon.level.passable[nextCell] && !isExtraPassable(nextCell))
						|| (!flying && Dungeon.level.avoid[nextCell])
						|| (Char.hasProp(this, Char.Property.LARGE) && !Dungeon.level.openSpace[nextCell])
						|| Actor.findChar(nextCell) != null
						|| !Dungeon.level.canStep( pos, nextCell )) {

					newPath = true;
					//If the next cell on the path can't be moved into, see if there is another cell that could replace it
					if (!path.isEmpty()) {
						for (int i : PathFinder.NEIGHBOURS8()) {
							if (Dungeon.level.adjacent(pos, nextCell + i) && Dungeon.level.adjacent(nextCell + i, path.getFirst())) {
								if ((Dungeon.level.passable[nextCell+i] || isExtraPassable(nextCell+i))
										&& (flying || !Dungeon.level.avoid[nextCell+i])
										&& (!Char.hasProp(this, Char.Property.LARGE) || Dungeon.level.openSpace[nextCell+i])
										&& Actor.findChar(nextCell+i) == null
										&& Dungeon.level.canStep( pos, nextCell+i )
										&& Dungeon.level.canStep( nextCell+i, path.getFirst() )){
									path.addFirst(nextCell+i);
									newPath = false;
									break;
								}
							}
						}
					}
				} else {
					path.addFirst(nextCell);
				}
			}

			//generate a new path
			if (newPath) {
				//If we aren't hunting, always take a full path
				LinkedList<Integer> full = Dungeon.findPath(this, target, Dungeon.level.passable, fieldOfView, true);
				if (state != HUNTING){
					path = full;
				} else {
					//otherwise, check if other characters are forcing us to take a very slow route
					// and don't try to go around them yet in response, basically assume their blockage is temporary
					LinkedList<Integer> ignoreChars = Dungeon.findPath(this, target, Dungeon.level.passable, fieldOfView, false);
					if (ignoreChars != null && (full == null || full.size() > 2*ignoreChars.size())){
						//check if first cell of shorter path is valid. If it is, use new shorter path. Otherwise do nothing and wait.
						path = ignoreChars;
						if ((!Dungeon.level.passable[ignoreChars.getFirst()] && !isExtraPassable(ignoreChars.getFirst()))
								|| (!flying && Dungeon.level.avoid[ignoreChars.getFirst()])
								|| (Char.hasProp(this, Char.Property.LARGE) && !Dungeon.level.openSpace[ignoreChars.getFirst()])
								|| Actor.findChar(ignoreChars.getFirst()) != null) {
							return false;
						}
					} else {
						path = full;
					}
				}
			}

			if (path != null) {
				step = path.removeFirst();
			} else {
				return false;
			}
		}
		if (step != -1) {
			move( step );
			return true;
		} else {
			return false;
		}
	}
	
	protected boolean getFurther( int target ) {
		if (rooted || target == pos) {
			return false;
		}
		
		int step = Dungeon.flee( this, target, Dungeon.level.passable, fieldOfView, true );
		if (step != -1) {
			move( step );
			return true;
		} else {
			return false;
		}
	}

	//特殊怪物可覆写：在寻路时把额外地形视为可通行（如矿洞水晶簇）
	public void modifyPassable( boolean[] passable ) {
	}

	//特殊怪物可覆写：直接移动判定时该格是否可进入（与 modifyPassable 保持一致）
	protected boolean isExtraPassable( int cell ) {
		return false;
	}

	@Override
	public void updateSpriteState() {
		super.updateSpriteState();
		if (Dungeon.hero().buff(TimekeepersHourglass.timeFreeze.class) != null
				|| Dungeon.hero().buff(Swiftthistle.TimeBubble.class) != null)
			sprite.add( CharSprite.State.PARALYSED );
	}
	
	public float attackDelay() {
		float delay = 1f;
		if ( buff(Adrenaline.class) != null) delay /= 1.5f;
		return delay;
	}
	
	protected boolean doAttack( Char enemy ) {
		
		if (sprite != null && (sprite.visible || enemy.sprite.visible)) {
			sprite.attack( enemy.pos );
			return false;
			
		} else {
			attack( enemy );
			spendAttack( attackDelay() );
			return true;
		}
	}
	
	@Override
	public void onAttackComplete() {
		attack( enemy );
		spendAttack( attackDelay() );
		super.onAttackComplete();
	}
	
	@Override
	public int defenseSkill( Char enemy ) {
		if ( !surprisedBy(enemy)
				&& paralysed == 0
				&& !(alignment == Alignment.ALLY && enemy == Dungeon.hero())) {
			return this.defenseSkill;
		} else {
			return 0;
		}
	}
	
	protected boolean hitWithRanged = false;
	
	@Override
	public int defenseProc( Char enemy, int damage ) {
		
		if (enemy instanceof Hero
				&& ((Hero) enemy).belongings.weapon() instanceof MissileWeapon
				&& !hitWithRanged){
			hitWithRanged = true;
			Statistics.thrownAssists++;
			Badges.validateHuntressUnlock();
		}
		
		if (surprisedBy(enemy)) {
			Statistics.sneakAttacks++;
			Badges.validateRogueUnlock();
			//TODO this is somewhat messy, it would be nicer to not have to manually handle delays here
			// playing the strong hit sound might work best as another property of weapon?
			if (Dungeon.hero().belongings.weapon() instanceof SpiritBow.SpiritArrow
				|| Dungeon.hero().belongings.weapon() instanceof Dart){
				Sample.INSTANCE.playDelayed(Assets.Sounds.HIT_STRONG, 0.125f);
			} else {
				Sample.INSTANCE.play(Assets.Sounds.HIT_STRONG);
			}
			if (enemy.buff(Preparation.class) != null) {
				Wound.hit(this);
			} else {
				Surprise.hit(this);
			}
		}

		//if attacked by something else than current target, and that thing is closer, switch targets
		if (this.enemy == null
				|| (enemy != this.enemy && (Dungeon.level.distance(pos, enemy.pos) < Dungeon.level.distance(pos, this.enemy.pos)))) {
			aggro(enemy);
			target = enemy.pos;
		}

		if (buff(SoulMark.class) != null) {
			int restoration = Math.min(damage, HP+shielding());
			
			//physical damage that doesn't come from the hero is less effective
			// 法师（G11）术士·噬魂衰减/转饥饿系数（实现见 MageTalent）
			if (enemy != Dungeon.hero()){
				restoration = Math.round(restoration * MageTalent.soulSiphonFactor(Dungeon.hero()));
			}
			if (restoration > 0) {
				Buff.affect(Dungeon.hero(), Hunger.class).affectHunger(restoration*MageTalent.soulEaterHungerFactor(Dungeon.hero()));
				Dungeon.hero().HP = (int) Math.ceil(Math.min(Dungeon.hero().HT, Dungeon.hero().HP + (restoration * 0.4f)));
				Dungeon.hero().sprite.emitter().burst(Speck.factory(Speck.HEALING), 1);
			}
		}

		return damage;
	}

	public final boolean surprisedBy( Char enemy ){
		return surprisedBy( enemy, true);
	}

	public boolean surprisedBy( Char enemy, boolean attacking ){
		return enemy == Dungeon.hero()
				&& (enemy.invisible > 0 || !enemySeen)
				&& (!attacking || ((Hero)enemy).canSurpriseAttack());
	}

	public void aggro( Char ch ) {
		enemy = ch;
		if (state != PASSIVE){
			state = HUNTING;
		}
	}

	//英雄点击该怪时应当走交互（true）还是攻击（false）
	public boolean heroShouldInteract(){
		return alignment != Alignment.ENEMY && buff(Amok.class) == null;
	}

	public boolean isTargeting( Char ch){
		return enemy == ch;
	}

	@Override
	public void damage( int dmg, Object src ) {

		//记录玩家方参与：除怪物(MobDamage)造成的伤害外，其余来源（环境、陷阱、物品、Buff、友方等）都算玩家方参与
		if (dmg > 0 && !heroDamaged) {
			if (src instanceof Char && (((Char) src).alignment == Alignment.ALLY || ((Char) src).alignment == Alignment.NEUTRAL)) {
				heroDamaged = true;
			} else if (!(src instanceof MobDamage)) {
				heroDamaged = true;
			}
		}

		if (!isInvulnerable(src.getClass())) {
			if (state == SLEEPING) {
				state = WANDERING;
			}
			if (!(src instanceof Corruption) && state != FLEEING) {
				if (state != HUNTING) {
					alerted = true;
					//assume the hero is hitting us in these common cases
					if (src instanceof Wand || src instanceof ArmorAbility) {
						aggro(Dungeon.hero());
						target = Dungeon.hero().pos;
					}
				}
			}
		}
		
		super.damage( dmg, src );
	}
	
	
	@Override
	public void destroy() {

		if (landmark() != null) {
			Notes.remove( landmark() );
		}
		super.destroy();
		
		Dungeon.level.mobs.remove( this );
		
		if (Dungeon.hero().isAlive()) {
			
			//只有玩家方参与过输出的敌怪死亡才结算：经验、击杀统计、图鉴记录
			if (alignment == Alignment.ENEMY && heroDamaged) {
				Statistics.enemiesSlain++;
				Badges.validateMonstersSlain();
				Statistics.qualifiedForNoKilling = false;
				Bestiary.setSeen(getClass());
				Bestiary.countEncounter(getClass());
				int exp = Dungeon.hero().lvl <= maxLvl ? EXP : 0;
				if (exp > 0) {
					Dungeon.hero().sprite.showStatus(CharSprite.POSITIVE, Messages.get(this, "exp", Hero.expGain(Dungeon.hero(), exp)));
				}
				Dungeon.hero().earnExp(exp, getClass());
			}
		}
	}
	
	@Override
	public void die( Object cause ) {
        if(properties().contains(Property.BOSS)){
            LloydsBeacon beacon = Dungeon.hero().belongings.getItem(LloydsBeacon.class);
            if (beacon != null && beacon.level() < beacon.levelCap) {
                beacon.upgrade();
				Catalog.countUses(LloydsBeacon.class, beacon.level() == 3 ? 4 : 3);
                GLog.p( Messages.get(LloydsBeacon.class, "levelUp") );
            }
			CardSelector.INSTANCE().coolDown(2000);
        }
		if (cause == Chasm.class){
			//50% chance to round up, 50% to round down
			if (EXP % 2 == 1) EXP += Random.Int(2);
			EXP /= 2;
		}
//        if(alignment == Alignment.NEUTRAL){
//            rollToDropLoot();
//        }
        //使离场NPC进行掉落判断

		if (alignment == Alignment.ENEMY){
			rollToDropLoot();

			// 战士（UMP45）致命势能：击杀后下次动作瞬发（实现见 WarriorTalent）
			if (cause == Dungeon.hero()){
				WarriorTalent.onMobSlain(Dungeon.hero(), cause, this);
			}
		}

		if (Dungeon.hero().isAlive() && !Dungeon.level.heroFOV[pos]) {
			GLog.i( Messages.get(this, "died") );
		}

		boolean soulMarked = buff(SoulMark.class) != null;

		super.die( cause );

		if (!(this instanceof Wraith)
				&& soulMarked
				&& MageTalent.rollNecromancerWraith(Dungeon.hero())) {
			Wraith w = Wraith.spawnAt(pos);
			if (w != null) {
				Buff.affect(w, Corruption.class);
				if (Dungeon.level.heroFOV[pos]) {
					CellEmitter.get(pos).burst(ShadowParticle.CURSE, 6);
					Sample.INSTANCE.play(Assets.Sounds.CURSED);
				}
			}
		}
	}

	@Override
    public void MustDie( Object cause ){
        this.die(cause);
    }
	public float lootChance(){
		float lootChance = this.lootChance;

		float dropBonus = RingOfWealth.dropChanceMultiplier( Dungeon.hero() );

		//遗忘碎片饰品：提升未鉴定装备/武器的怪物掉率（实现见 ShardOfOblivion），按基准做加性叠加
		dropBonus += ShardOfOblivion.lootChanceMultiplier()-1f;

		return lootChance * dropBonus;
	}
	public boolean doDrop(){
		return Dungeon.hero().lvl <= maxLvl + 2 + Dungeon.LimitedDrops.DropLevel.count();
	}

	public void rollToDropLoot(){
		if (!doDrop()) return;

		MasterThievesArmband.StolenTracker stolen = buff(MasterThievesArmband.StolenTracker.class);
		if (stolen == null || !stolen.itemWasStolen()) {
			if (Random.Float() < lootChance()) {
				Item loot = createLoot();
				if (loot != null) {
					Dungeon.level.drop(loot, pos).sprite.drop();
				}
			}
		}
		Lucky.LuckProc lucky = buff(Lucky.LuckProc.class);
		RingOfWealth.Wealth wealth = Dungeon.hero().buff(RingOfWealth.Wealth.class);
		//ring of wealth logic
		if (wealth != null) {
			int rolls = 1;
			if (properties.contains(Property.BOSS)) rolls = 15;
			else if (properties.contains(Property.MINIBOSS)) rolls = 5;
			Ring type = wealth.ring();
			if ( lucky != null )
				type = null;
			ArrayList<Item> bonus = RingOfWealth.tryForBonusDrop(Dungeon.hero(), rolls, type);
			if (!bonus.isEmpty()) {
				for (Item b : bonus) Dungeon.level.drop(b, pos).sprite.drop();
				if (bonus.size() > 1 || lucky != null && lucky.doDrop())
					type = wealth.ring();
				RingOfWealth.showFlareForBonusDrop(sprite, type, "以闪光掉落物个数超过两个判断为财富瞄准镜。");
			}
		}
		
		//lucky enchant logic
		if (lucky != null && lucky.doDrop()){
			Dungeon.level.drop(Lucky.genLoot(), pos).sprite.drop();
			Lucky.showFlare(sprite);
		}

		//soul eater talent（法师G11术士·噬魂，实现见 MageTalent）
		if (buff(SoulMark.class) != null && MageTalent.rollSoulEater(Dungeon.hero())){
			Talent.onFoodEaten(Dungeon.hero(), 0, null);
		}

		//bounty hunter talent（盗贼UMP9赏金猎人，实现见 RogueTalent）
		RogueTalent.rollBountyGold(Dungeon.hero(), pos);

	}
	
	protected Object loot = null;
	protected float lootChance = 0;
	
	@SuppressWarnings("unchecked")
	public Item createLoot() {
		Item item;
		if (loot instanceof Generator.Category) {

			//随机池掉落不登记线索
			item = Generator.random( (Generator.Category)loot );

		} else if (loot instanceof Class<?>) {
			//奇异水晶饰品：怪物掉落消耗品时概率升级为奇异消耗品（实现见 ExoticCrystals）
			if (ExoticPotion.regToExo.containsKey(loot)){
				if (Random.Float() < ExoticCrystals.consumableExoticChance()){
					item = Generator.random(ExoticPotion.regToExo.get(loot));
					//指定类掉落（含异变）：实例级线索，看见掉落物即激活
					AutoIdentify.tagSingle(item, Dungeon.curFloorCode(), IdentifyKnowledge.Origin.MOB, Messages.get(this, "name") + "掉落的道具。");
					return item;
				}
			} else if (ExoticScroll.regToExo.containsKey(loot)){
				if (Random.Float() < ExoticCrystals.consumableExoticChance()){
					item = Generator.random(ExoticScroll.regToExo.get(loot));
					AutoIdentify.tagSingle(item, Dungeon.curFloorCode(), IdentifyKnowledge.Origin.MOB, Messages.get(this, "name") + "掉落的道具。");
					return item;
				}
			}

			item = Generator.random( (Class<? extends Item>)loot );
			//指定类掉落：实例级线索，看见掉落物即激活
			AutoIdentify.tagSingle(item, Dungeon.curFloorCode(), IdentifyKnowledge.Origin.MOB, Messages.get(this, "name") + "掉落的道具。");

		} else {

			item = (Item)loot;
			//指定实例掉落：实例级线索，看见掉落物即激活
			AutoIdentify.tagSingle(item, Dungeon.curFloorCode(), IdentifyKnowledge.Origin.MOB, Messages.get(this, "name") + "掉落的道具。");

		}
		return item;
	}

	//how many mobs this one should count as when determining spawning totals
	public float spawningWeight(){
		return 1;
	}
	
	public boolean reset() {
		return false;
	}
	
	public void beckon( int cell ) {

		if(!properties.contains(Property.BOSS)){
			notice();
		}

		if (state != HUNTING && state != FLEEING) {
			state = WANDERING;
		}
		target = cell;
	}

	public String description() {
		return Messages.get(this, "desc");
	}

	@Override
	public String info(){
		String desc = description();

		for (Buff b : buffs(ChampionEnemy.class)){
			if(!(b instanceof ChampionEnemy.AllyToRestartOK)){
				desc += "\n\n_" + Messages.titleCase(b.toString()) + "_\n" + b.desc();
			}

		}

		return desc;
	}
	
	public void notice() {
		sprite.showAlert();
	}
	
	public void yell( String str ) {
		GLog.newLine();
		GLog.n( "%s: \"%s\" ", Messages.titleCase(name()), str );
	}

    public void yellGood(String str ) {
        GLog.newLine();
        GLog.p( "%s: \"%s\" ", Messages.titleCase(name()), str );
    }
    public void yellNormal(String str ) {
        GLog.newLine();
        GLog.w( "%s: \"%s\" ", Messages.titleCase(name()), str );
    }

	//returns true when a mob sees the hero, and is currently targeting them.
	public boolean focusingHero() {
		return enemySeen && (target == Dungeon.hero().pos);
	}

	public interface AiState {
		boolean act( boolean enemyInFOV, boolean justAlerted );
	}

	protected class Sleeping implements AiState {

		public static final String TAG	= "SLEEPING";

		@Override
		public boolean act( boolean enemyInFOV, boolean justAlerted ) {

			//debuffs cause mobs to wake as well
			for (Buff b : buffs()){
				if (b.type == Buff.buffType.NEGATIVE){
					awaken(enemyInFOV);
					//若因目标不可达等原因无法醒来，仍需推进时间，
					//否则该 actor 会以 0 时间被反复调度，导致回合永久卡死
					if (state == SLEEPING){
						spend( TICK );
					}
					return true;
				}
			}

			if (enemyInFOV) {

				float chance = detectionChance(enemy);

				// 盗贼（UMP9）无声步伐：距离足够远时无法察觉潜行英雄（实现见 RogueTalent）
				if (enemy instanceof Hero && RogueTalent.silentStepsConceals((Hero) enemy, Dungeon.level.distance(pos, enemy.pos))) {
					chance = 0;
				}

				if (Random.Float() < chance) {
					awaken(enemyInFOV);
					//同上：未成功醒来时必须消耗时间
					if (state == SLEEPING){
						spend( TICK );
					}
					return true;
				}

			}

			enemySeen = false;
			spend( TICK );

			return true;
		}

		//默认概率为 1/(距离 + 潜行值)
		protected float detectionChance( Char enemy ){
			return 1 / (distance( enemy ) + enemy.stealth());
		}

		protected void awaken( boolean enemyInFOV ){
			if (enemyInFOV) {
				enemySeen = true;
				notice();
				state = HUNTING;
				target = enemy.pos;
			} else {
				notice();
				state = WANDERING;
				target = ((Wandering)WANDERING).randomDestination();
			}

			if (alignment == Alignment.ENEMY && Dungeon.isChallenged(Challenges.SWARM_INTELLIGENCE)) {
				for (Mob mob : Dungeon.level.mobs) {
					if (mob.paralysed <= 0
							&& Dungeon.level.distance(pos, mob.pos) <= 8
							&& mob.state != mob.HUNTING) {
						mob.beckon(target);
					}
				}
			}
			spend(TIME_TO_WAKE_UP);
		}
	}

	protected class Wandering implements AiState {

		public static final String TAG	= "WANDERING";

		@Override
		public boolean act( boolean enemyInFOV, boolean justAlerted ) {
			if (enemyInFOV && (justAlerted || Random.Float() < detectionChance(enemy))) {

				return noticeEnemy();

			} else {

				return continueWandering();

			}
		}

		//默认概率为 1/(距离/2 + 潜行值)
		protected float detectionChance( Char enemy ){
			return 1 / (distance( enemy ) / 2f + enemy.stealth());
		}

		//游荡目标点：默认全层随机（潜行玩法下会改为房间内的固定巡逻点）
		protected int randomDestination(){
			return Dungeon.level.randomDestination( Mob.this );
		}
		
		protected boolean noticeEnemy(){
			enemySeen = true;
			
			notice();
			alerted = true;
			state = HUNTING;
			target = enemy.pos;
			
			if (alignment == Alignment.ENEMY && Dungeon.isChallenged( Challenges.SWARM_INTELLIGENCE )) {
				for (Mob mob : Dungeon.level.mobs) {
					if (mob.paralysed <= 0
							&& Dungeon.level.distance(pos, mob.pos) <= 8
							&& mob.state != mob.HUNTING) {
						mob.beckon( target );
					}
				}
			}
			
			return true;
		}
		
		protected boolean continueWandering(){
			enemySeen = false;
			
			int oldPos = pos;
			if (target != -1 && getCloser( target )) {
				spendMove( 1 / speed() );
				return moveSprite( oldPos, pos );
			} else {
				target = randomDestination();
				spendMove( TICK );
			}
			
			return true;
		}
		
	}

	//本质上是“更积极的游荡”：目标位置会像狩猎一样跟随敌人更新，
	// 但走到最后已知位置附近（1 格内）就会放弃——金库潜行玩法专用
	protected class Investigating extends Wandering {

		public static final String TAG	= "INVESTIGATING";

		@Override
		public boolean act(boolean enemyInFOV, boolean justAlerted) {
			if (enemyInFOV){
				target = enemy.pos;
			} else {
				//在到达最后已知位置“之前”就丢失目标
				if (Dungeon.level.distance(pos, target) <= 1){
					sprite.showLost();
					state = WANDERING;
					target = randomDestination();
					spend( TICK );
					return true;
				}
			}
			return super.act(enemyInFOV, justAlerted);
		}
	}

	protected class Hunting implements AiState {

		public static final String TAG	= "HUNTING";

		//prevents rare infinite loop cases
		private boolean recursing = false;

		@Override
		public boolean act( boolean enemyInFOV, boolean justAlerted ) {
			enemySeen = enemyInFOV;
			if (enemyInFOV && !isCharmedBy( enemy ) && canAttack( enemy )) {

				target = enemy.pos;
				return doAttack( enemy );

			} else {

				if (enemyInFOV) {
					target = enemy.pos;
				} else if (enemy == null) {
					sprite.showLost();
					state = WANDERING;
					target = ((Wandering)WANDERING).randomDestination();
					spendMove( TICK );
					return true;
				}
				
				int oldPos = pos;
				if (target != -1 && getCloser( target )) {
					
					spendMove( 1 / speed() );
					return moveSprite( oldPos,  pos );

				} else {

					//if moving towards an enemy isn't possible, try to switch targets to another enemy that is closer
					//unless we have already done that and still can't move toward them, then move on.
					if (!recursing) {
						Char oldEnemy = enemy;
						enemy = null;
						enemy = chooseEnemy();
						if (enemy != null && enemy != oldEnemy) {
							recursing = true;
							boolean result = act(enemyInFOV, justAlerted);
							recursing = false;
							return result;
						}
					}

					spendAll( TICK );
					if (!enemyInFOV) {
						sprite.showLost();
						state = WANDERING;
						target = ((Wandering)WANDERING).randomDestination();
					}
					return true;
				}
			}
		}
	}

	//FIXME this works fairly well but is coded poorly. Should refactor
	protected class Fleeing implements AiState {

		public static final String TAG	= "FLEEING";

		@Override
		public boolean act( boolean enemyInFOV, boolean justAlerted ) {
			enemySeen = enemyInFOV;
			//loses target when 0-dist rolls a 6 or greater.
			if (enemy == null || !enemyInFOV && 1 + Random.Int(Dungeon.level.distance(pos, target)) >= 6){
				target = -1;
			
			//if enemy isn't in FOV, keep running from their previous position.
			} else if (enemyInFOV) {
				target = enemy.pos;
			}

			int oldPos = pos;
			if (target != -1 && getFurther( target )) {

				spendMove( 1 / speed() );
				return moveSprite( oldPos, pos );

			} else {

				spendMove( TICK );
				nowhereToRun();

				return true;
			}
		}

		protected void nowhereToRun() {
		}
	}

	protected class Passive implements AiState {

		public static final String TAG	= "PASSIVE";

		@Override
		public boolean act( boolean enemyInFOV, boolean justAlerted ) {
			enemySeen = enemyInFOV;
			spendMove( TICK );
			return true;
		}
	}

	// ===== 金库潜行玩法（对应 4.0 的 StealthGameplay AI）=====
	//由金库怪物在构造时调用，切换为“房间固定巡逻点 + 朝向锥形视野”的潜行行为：
	//怪物不会主动追出房间，发现玩家后先进入调查（走到最后已知位置附近就放弃）
	public void activateStealthGameplayBehaviour(){
		if (!usingStealthGamePlay) {
			usingStealthGamePlay = true;

			AiState oldInvestigating = INVESTIGATING;
			INVESTIGATING = new StealthGameplayInvestigating();
			if (state == oldInvestigating) {
				state = INVESTIGATING;
			}

			AiState oldWander = WANDERING;
			WANDERING = new StealthGameplayWandering();
			if (state == oldWander) {
				state = WANDERING;
			}

			AiState oldSleep = SLEEPING;
			SLEEPING = new StealthGameplaySleeping();
			if (state == oldSleep){
				state = SLEEPING;
			}
		}
	}

	public void setupStealthGameplayWanderPositions(int[] wanderPositions, int startingIdx){
		this.wanderPositions = wanderPositions;
		wanderPosIdx = startingIdx;
	}

	//发现玩家后转为调查状态，并让玩家知晓已被发现（即使怪物不在视野内）
	//4.0 此处还会显示 “?” 图标，reborn 无 Investigate 表情资源，故省略该视觉表现
	protected void noticeInvestigate(){
		alerted = false;
		state = INVESTIGATING;
		investigatingTurns = 0;
		if (!Dungeon.level.heroFOV[pos]){
			Buff.affect(Dungeon.hero(), TalismanOfForesight.CharAwareness.class, 1f).charID = id();
		}
	}

	protected class StealthGameplayInvestigating extends Investigating {

		@Override
		public boolean act(boolean enemyInFOV, boolean justAlerted) {
			if (enemyInFOV){
				investigatingTurns++;
			} else {
				investigatingTurns = 0;
			}
			return super.act(enemyInFOV, justAlerted);
		}

		//基础概率为 1/(距离/2 + 潜行值)，但刚发现玩家的那一回合概率更低
		@Override
		protected float detectionChance( Char enemy ){
			float chance = 1 / (distance( enemy ) / 2f + enemy.stealth());
			if (investigatingTurns == 1 && chance <= 1){
				chance -= 0.33f;
			}
			return chance;
		}
	}

	//潜行游荡：只在房间预置的巡逻点间往返，并按朝向锥形视野发现玩家
	protected class StealthGameplayWandering extends Wandering {

		@Override
		protected float detectionChance( Char enemy ){
			//未移动或刚被放置时，按普通睡眠概率感知
			if (previousPos == -1 || !Dungeon.level.adjacent(pos, previousPos)){
				return 1 / (distance( enemy ) + enemy.stealth());
			}

			float movementDir = PointF.angle(Dungeon.level.cellToPoint(previousPos), Dungeon.level.cellToPoint(pos))/PointF.G2R;
			float enemyDir = PointF.angle(Dungeon.level.cellToPoint(pos), Dungeon.level.cellToPoint(enemy.pos))/PointF.G2R;
			//位于移动方向 75° 视野锥且 6 格内：普通游荡概率
			if (Math.abs(enemyDir - movementDir) <= 37.5f && Dungeon.level.distance(pos, enemy.pos) <= 6){
				return 1 / (distance( enemy ) / 2f + enemy.stealth());
			//位于移动方向 150° 视野锥内：普通睡眠概率
			} else if (Math.abs(enemyDir - movementDir) <= 75f){
				return 1 / (distance( enemy ) + enemy.stealth());
			//其余方向：极低概率，3 格以外基本发现不了
			} else {
				float chance = 1 / (float)Math.pow((distance( enemy ) + enemy.stealth()), 3);
				if (chance < 0.1f){
					return 0;
				} else {
					return chance;
				}
			}
		}

		@Override
		protected boolean noticeEnemy() {
			//沿用基础逻辑（含群智联动），再改为调查状态
			super.noticeEnemy();
			noticeInvestigate();
			spend(TICK);
			return true;
		}

		@Override
		protected boolean continueWandering(){
			//记录移动前的位置，供朝向判定使用
			previousPos = pos;
			return super.continueWandering();
		}

		@Override
		protected int randomDestination() {
			//没有巡逻点信息时原地待命
			if (wanderPositions == null){
				wanderPositions = new int[1];
				wanderPositions[0] = pos;
			}

			int wanderPos = wanderPositions[wanderPosIdx];
			if (wanderPos == pos) {
				if (wanderPositions.length > 1) {
					wanderPosIdx++;
					if (wanderPosIdx == wanderPositions.length) {
						wanderPosIdx = 0;
					}
					wanderPos = wanderPositions[wanderPosIdx];
				} else {
					//重置，表示怪物原地环顾
					previousPos = pos;
					sprite.idle();
				}
			}
			return wanderPos;
		}
	}

	//潜行睡眠：发现概率为 1/(距离 + 潜行值)^2，低于 10% 直接视为发现不了
	protected class StealthGameplaySleeping extends Sleeping {

		@Override
		public boolean act(boolean enemyInFOV, boolean justAlerted) {
			if (wanderPositions == null){
				wanderPositions = new int[1];
				wanderPositions[0] = pos;
			}
			return super.act(enemyInFOV, justAlerted);
		}

		@Override
		protected void awaken(boolean enemyInFOV) {
			super.awaken(enemyInFOV);
			//原本会直接进入追猎，潜行玩法下改为先调查
			if (state == HUNTING){
				noticeInvestigate();
			}
		}

		@Override
		protected float detectionChance( Char enemy ){
			float chance = 1 / (float)Math.pow((distance( enemy ) + enemy.stealth()), 2);
			if (chance < 0.1f){
				return 0;
			} else {
				return chance;
			}
		}
	}
	
	
	private static ArrayList<Mob> heldAllies = new ArrayList<>();

	public static void holdAllies( Level level ){
		holdAllies(level, Dungeon.hero().pos);
	}

	public static void holdAllies( Level level, int holdFromPos ){
		heldAllies.clear();
		for (Mob mob : level.mobs.toArray( new Mob[0] )) {
			//preserve directable allies no matter where they are
			if (mob instanceof DirectableAlly) {
				((DirectableAlly) mob).clearDefensingPos();
				level.mobs.remove( mob );
				heldAllies.add(mob);
				
			//preserve intelligent allies if they are near the hero
			} else if (mob.alignment == Alignment.ALLY
					&& mob.intelligentAlly
					&& mob.canHeld(Dungeon.level, holdFromPos)){
				level.mobs.remove( mob );
				heldAllies.add(mob);
			}
		}
	}
	public boolean canHeld( Level level, int holdFromPos ){
		return level.distance(holdFromPos, pos) <= 5;
	}
	public static void restoreAllies( Level level, int pos ){
		restoreAllies(level, pos, -1);
	}

	public static void restoreAllies( Level level, int pos, int gravitatePos ){
		if (!heldAllies.isEmpty()){
			
			ArrayList<Integer> candidatePositions = new ArrayList<>();
			for (int i : PathFinder.NEIGHBOURS8()) {
				if (!Dungeon.level.solid[i+pos] && level.findMob(i+pos) == null){
					candidatePositions.add(i+pos);
				}
			}

			//gravitate pos sets a preferred location for allies to be closer to
			if (gravitatePos == -1) {
				Collections.shuffle(candidatePositions);
			} else {
				Collections.sort(candidatePositions, new Comparator<Integer>() {
					@Override
					public int compare(Integer t1, Integer t2) {
						return Dungeon.level.distance(gravitatePos, t1) -
								Dungeon.level.distance(gravitatePos, t2);
					}
				});
			}
			
			for (Mob ally : heldAllies) {
				level.mobs.add(ally);
				ally.state = ally.WANDERING;
				
				if (!candidatePositions.isEmpty()){
					ally.pos = candidatePositions.remove(0);
				} else {
					ally.pos = pos;
				}
				if (ally.sprite != null) ally.sprite.place(ally.pos);

				if (ally.fieldOfView == null || ally.fieldOfView.length != level.length()){
					ally.fieldOfView = new boolean[level.length()];
				}
				Dungeon.level.updateFieldOfView( ally, ally.fieldOfView );
				
			}
		}
		heldAllies.clear();
	}
	
	public static void clearHeldAllies(){
		heldAllies.clear();
	}
}

