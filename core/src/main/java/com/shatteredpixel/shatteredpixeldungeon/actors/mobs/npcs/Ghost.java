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

package com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs;

//import static com.shatteredpixel.shatteredpixeldungeon.Dungeon.ExtractSummoned;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.Dungeons;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.FetidRat;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.JaegerTrickster;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.GreatCrab;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Mob;
import com.shatteredpixel.shatteredpixeldungeon.effects.CellEmitter;
import com.shatteredpixel.shatteredpixeldungeon.effects.Speck;
import com.shatteredpixel.shatteredpixeldungeon.items.DandelionOwner.CardSelector;
import com.shatteredpixel.shatteredpixeldungeon.items.Generator;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.LeatherArmor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.MailArmor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.PlateArmor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.ScaleArmor;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.ParchmentScrap;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Weapon;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.MeleeWeapon;
import com.shatteredpixel.shatteredpixeldungeon.journal.Notes;
import com.shatteredpixel.shatteredpixeldungeon.levels.SewerLevel;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.GhostSprite;
import com.shatteredpixel.shatteredpixeldungeon.ui.dialog.quest.STAR15_Plot_L1;
import com.shatteredpixel.shatteredpixeldungeon.ui.dialog.quest.STAR15_Plot_L2;
import com.shatteredpixel.shatteredpixeldungeon.ui.dialog.quest.STAR15_Plot_L3;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.shatteredpixel.shatteredpixeldungeon.utils.diglog.Plot;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndDialog;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndSadGhost;
import com.watabou.noosa.Game;
import com.watabou.noosa.audio.Sample;
import com.watabou.utils.Bundle;
import com.watabou.utils.Callback;
import com.shatteredpixel.shatteredpixeldungeon.utils.Rng;
import com.watabou.utils.Random;
import com.watabou.utils.Reflection;

public class Ghost extends NPC {

	{
		spriteClass = GhostSprite.class;
		
		flying = true;
		state = WANDERING;
//        if(!ExtractSummoned){
//            loot = new ExtractUpgrade();
//        }
        //提取升级是否加入掉落物
//        if(!(Challenges.activeChallenges() > 0)){
//            lootChance = 1f;
//        }else {
//            lootChance = 0;
//        }
        //有无挑时NPC物品生成概率差分
	}

	@Override
	public Notes.Landmark landmark() {
		return Notes.Landmark.GHOST;
	}
	@Override
	protected boolean act() {
		if (Quest.cur().processed()) {
			target = Dungeon.hero().pos;
		}
		if (Dungeon.level.heroFOV[pos] && !Quest.cur().completed()){
			Notes.add( Notes.Landmark.GHOST );
		}
		return super.act();
	}

	@Override
	public int defenseSkill( Char enemy ) {
		return INFINITE_EVASION;
	}
	
	@Override
	public float speed() {
		return Quest.cur().processed() ? 2f : 0.5f;
	}
	
	@Override
	protected Char chooseEnemy() {
		return null;
	}
	
	@Override
	public void damage( int dmg, Object src ) {
	}
	
	@Override
	public void add( Buff buff ) {
	}
	
	@Override
	public boolean reset() {
		return true;
	}
	
	@Override
	public boolean interact(Char c) {
		sprite.turnTo( pos, c.pos );
		
		Sample.INSTANCE.play( Assets.Sounds.GHOST );

		if (c != Dungeon.hero()){
			return super.interact(c);
		}
		
		if (Quest.cur().given) {
			if (Quest.cur().weapon != null) {
				if (Quest.cur().processed) {
					Game.runOnRenderThread(new Callback() {
						@Override
						public void call() {
							GameScene.show(new WndSadGhost(Ghost.this, Quest.cur().type));
						}
					});
				} else {
					Game.runOnRenderThread(new Callback() {
						@Override
						public void call() {
							switch (Quest.cur().type) {
								case 1:
								default:
									GameScene.show(new WndDialog(new STAR15_Plot_L1.End()));
									break;
								case 2:
									GameScene.show(new WndDialog(new STAR15_Plot_L2.End()));
									break;
								case 3:
									GameScene.show(new WndDialog(new STAR15_Plot_L3.End()));
									break;
							}
						}
					});

					int newPos = -1;
					for (int i = 0; i < 10; i++) {
						newPos = Dungeon.level.randomRespawnCell( this );
						if (newPos != -1) {
							break;
						}
					}
					if (newPos != -1) {

						CellEmitter.get(pos).start(Speck.factory(Speck.LIGHT), 0.2f, 3);
						pos = newPos;
						sprite.place(pos);
						sprite.visible = Dungeon.level.heroFOV[pos];
					}
				}
			}
		} else {
			Mob questBoss;
			Plot txt_quest;
			switch (Quest.cur().type){
				case 1: default:
					questBoss = new FetidRat();
					txt_quest = new STAR15_Plot_L1();
					break;
				case 2:
					questBoss = new JaegerTrickster();
					txt_quest = new STAR15_Plot_L2();
					break;
				case 3:
					questBoss = new GreatCrab();
					txt_quest = new STAR15_Plot_L3();
					break;
			}

			questBoss.pos = Dungeon.level.randomRespawnCell( this );

			if (questBoss.pos != -1) {
				GameScene.add(questBoss);
				Quest.cur().given = true;
				Notes.add( Notes.Landmark.GHOST );
				Game.runOnRenderThread(new Callback() {
					@Override
					public void call() {
						GameScene.show(new WndDialog(txt_quest));
						if (Dungeon.level != null) {
							Dungeon.level.playLevelMusic();
						}
					}
				});
			}

		}

		return true;
	}

	public static class Quest {
		public static Quest cur() {
			return Dungeons.cur().ghostQuest;
		}
		public static void store( Bundle bundle ) {
			Dungeons.MAIN().ghostQuest.storeInBundle( bundle );
		}
		public static void restore( Bundle bundle ) {
			Dungeons.MAIN().ghostQuest.restoreFromBundle( bundle );
		}
		public static void reset() {
			cur().resetAll();
		}
		public boolean active(){
			return spawned && given && !processed && depth == Dungeon.depth();
		}
		public boolean spawned;

		private int type;

		private boolean given;
		public boolean processed;
		
		private int depth;
		
		public Weapon weapon;
		public Armor armor;
		public Weapon.Enchantment enchant;
		public Armor.Glyph glyph;
		
		private void resetAll() {
			spawned = false;
			
			weapon = null;
			armor = null;
			enchant = null;
			glyph = null;
		}
		
		private static final String NODE		= "sadGhost";
		
		private static final String SPAWNED		= "spawned";
		private static final String TYPE        = "type";
		private static final String GIVEN		= "given";
		private static final String PROCESSED	= "processed";
		private static final String DEPTH		= "depth";
		private static final String WEAPON		= "weapon";
		private static final String ARMOR		= "armor";
		private static final String ENCHANT		= "enchant";
		private static final String GLYPH		= "glyph";
		
		private void storeInBundle( Bundle bundle ) {
			
			Bundle node = new Bundle();
			
			node.put( SPAWNED, spawned );

			//奖励已在 init 预生成，与 spawn 无关，未 spawn 时必须同样入档
			node.put( WEAPON, weapon );
			node.put( ARMOR, armor );
			if (enchant != null) {
				node.put(ENCHANT, enchant);
				node.put(GLYPH, glyph);
			}
			
			if (spawned) {
				
				node.put( TYPE, type );
				
				node.put( GIVEN, given );
				node.put( DEPTH, depth );
				node.put( PROCESSED, processed );
			}
			
			bundle.put( NODE, node );
		}
		
		private void restoreFromBundle( Bundle bundle ) {
			
			Bundle node = bundle.getBundle( NODE );

			if (node.isNull()) {
				resetAll();
				return;
			}

			spawned = node.getBoolean( SPAWNED );

			//奖励与 spawn 无关，未 spawn 时同样保留，不能走 reset 清掉
			weapon	= (Weapon)node.get( WEAPON );
			armor	= (Armor)node.get( ARMOR );
			enchant = null;
			glyph   = null;
			if (node.contains(ENCHANT)) {
				enchant = (Weapon.Enchantment) node.get(ENCHANT);
				glyph   = (Armor.Glyph) node.get(GLYPH);
			}

			if (spawned) {
				type = node.getInt(TYPE);
				given	= node.getBoolean( GIVEN );
				processed = node.getBoolean( PROCESSED );

				depth	= node.getInt( DEPTH );
			} else {
				//未 spawn：只清 transient 状态
				type = 0;
				given = false;
				processed = false;
				depth = 0;
			}
		}
		
		public Ghost pendingGhost;

		//预生成：只决定是否出现并创建实例，不依赖地图/坐标
		public void prepareSpawn( SewerLevel level ) {
			if (!spawned && Dungeon.depth() > 1 && Random.Int( 5 - Dungeon.depth() ) == 0) {

				pendingGhost = new Ghost();
				level.addMobToCreate(pendingGhost);

				spawned = true;
				//dungeon depth determines type of quest.
				//depth2=fetid rat, 3=gnoll trickster, 4=great crab
				type = Dungeon.depth()-1;

				given = false;
				processed = false;
				depth = Dungeon.depth();

				//奖励已在 init 预生成则直接使用，否则（旧存档/读档缺失）现场补生成
				genReward();

			}
		}

		//落位：build 之后才能确定坐标
		public void placeSpawn( SewerLevel level ) {
			if (pendingGhost != null) {
				do {
					pendingGhost.pos = level.randomRespawnCell( pendingGhost );
				} while (pendingGhost.pos == -1);
				level.mobs.add( pendingGhost );

				pendingGhost = null;
			}
		}

		public void spawn( SewerLevel level ) {
			prepareSpawn( level );
			placeSpawn( level );
		}

		//任务奖励预生成：以独立子种子在存档创建（init）时定型奖励，不消耗主随机流，
		//查种器因此在 init 阶段即可读取奖励内容提前剪枝
		public void genReward() {
			if (weapon != null) return;
			//子种子异或常量（ASCII "GHOST"），保证与其他任务的奖励流互不相同
			try (Rng.Scope s = Rng.substream( Dungeon.seed() ^ 0x47484F5354L )) {
				//50%:tier2, 30%:tier3, 15%:tier4, 5%:tier5
				switch (Random.chances(new float[]{0, 0, 10, 6, 3, 1})){
					default:
					case 2: armor = new LeatherArmor(); break;
					case 3: armor = new MailArmor();    break;
					case 4: armor = new ScaleArmor();   break;
					case 5: armor = new PlateArmor();   break;
				}
				//50%:tier2, 30%:tier3, 15%:tier4, 5%:tier5
				int wepTier = Random.chances(new float[]{0, 0, 10, 6, 3, 1});
				Generator.Category c = Generator.wepTiers[wepTier - 1];
				weapon = (MeleeWeapon) Reflection.newInstance(c.classes[Random.chances(c.probs())]);

				//50%:+0, 30%:+1, 15%:+2, 5%:+3
				float itemLevelRoll = Random.Float();
				int itemLevel;
				if (itemLevelRoll < 0.5f){
					itemLevel = 0;
				} else if (itemLevelRoll < 0.8f){
					itemLevel = 1;
				} else if (itemLevelRoll < 0.95f){
					itemLevel = 2;
				} else {
					itemLevel = 3;
				}
				weapon.upgrade(itemLevel);
				armor.upgrade(itemLevel);
				weapon.resetGuessingLevel();
				armor.resetGuessingLevel();

				// 20% base chance to be enchanted, stored separately so status isn't revealed early
				//we generate first so that the outcome doesn't affect the number of RNG rolls
				enchant = Weapon.Enchantment.random();
				glyph = Armor.Glyph.random();

				float enchantRoll = Random.Float();
				if (enchantRoll > 0.2f * ParchmentScrap.enchantChanceMultiplier()){
					enchant = null;
					glyph = null;
				}
			}
		}
		
		public void process() {
			if (spawned && given && !processed && (depth == Dungeon.depth())) {
				GLog.n( Messages.get(Ghost.class, "find_me") );
				Sample.INSTANCE.play( Assets.Sounds.GHOST );
				processed = true;
			}
		}
		
		public void complete() {
			weapon = null;
			armor = null;
			if (Dungeon.isSearch()) return;
			CardSelector.INSTANCE().coolDown(1000);
			
			Notes.remove( Notes.Landmark.GHOST );
		}

		public boolean processed(){
			return spawned && processed;
		}
		
		public boolean completed(){
			return processed() && weapon == null && armor == null;
		}
	}
}
