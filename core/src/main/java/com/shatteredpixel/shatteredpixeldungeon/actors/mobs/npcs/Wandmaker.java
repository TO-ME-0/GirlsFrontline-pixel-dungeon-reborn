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

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.Dungeons;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.items.DandelionOwner.CardSelector;
import com.shatteredpixel.shatteredpixeldungeon.items.Generator;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.quest.CeremonialCandle;
import com.shatteredpixel.shatteredpixeldungeon.items.quest.CorpseDust;
import com.shatteredpixel.shatteredpixeldungeon.items.quest.Embers;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.Wand;
import com.shatteredpixel.shatteredpixeldungeon.journal.Notes;
import com.shatteredpixel.shatteredpixeldungeon.levels.Level;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.Room;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.special.MassGraveRoom;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.special.RotGardenRoom;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.standard.RitualSiteRoom;
import com.shatteredpixel.shatteredpixeldungeon.plants.Rotberry;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.WandmakerSprite;
import com.shatteredpixel.shatteredpixeldungeon.ui.dialog.quest.M16A1_Plot_L1;
import com.shatteredpixel.shatteredpixeldungeon.ui.dialog.quest.M16A1_Plot_L2;
import com.shatteredpixel.shatteredpixeldungeon.ui.dialog.quest.M16A1_Plot_L3;
import com.shatteredpixel.shatteredpixeldungeon.utils.diglog.Plot;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndDialog;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndWandmaker;
import com.watabou.noosa.Game;
import com.watabou.utils.Bundle;
import com.watabou.utils.Callback;
import com.watabou.utils.Point;
import com.shatteredpixel.shatteredpixeldungeon.utils.Rng;
import com.watabou.utils.Random;

import java.util.ArrayList;

public class Wandmaker extends NPC {

	{
		spriteClass = WandmakerSprite.class;

		properties.add(Property.IMMOVABLE);
	}

	@Override
	public Notes.Landmark landmark() {
		return Notes.Landmark.WANDMAKER;
	}

	@Override
	protected boolean act() {
		if (Dungeon.level.heroFOV[pos] && Quest.cur().wand1 != null){
			Notes.add( Notes.Landmark.WANDMAKER );
		}
		return super.act();
	}
	
	@Override
	public int defenseSkill( Char enemy ) {
		return INFINITE_EVASION;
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
		sprite.turnTo( pos, Dungeon.hero().pos );

		if (c != Dungeon.hero()){
			return true;
		}

		if (Quest.cur().given) {
			
			Item item;
			switch (Quest.cur().type) {
				case 1:
				default:
					item = Dungeon.hero().belongings.getItem(CorpseDust.class);
					break;
				case 2:
					item = Dungeon.hero().belongings.getItem(Embers.class);
					break;
				case 3:
					item = Dungeon.hero().belongings.getItem(Rotberry.Seed.class);
					break;
			}

			if (item != null) {
				Game.runOnRenderThread(new Callback() {
					@Override
					public void call() {
						GameScene.show( new WndWandmaker( Wandmaker.this, item ) );
					}
				});
			} else {
				Plot msg;
				switch(Quest.cur().type){
					case 1: default:
						msg = new M16A1_Plot_L1.End();
						break;
					case 2:
						msg = new M16A1_Plot_L2.End();
						break;
					case 3:
						msg = new M16A1_Plot_L3.End();
						break;
				}
				Game.runOnRenderThread(new Callback() {
					@Override
					public void call() {
						GameScene.show(new WndDialog(msg));
					}
				});
			}
			
		} else {


			Plot dialog;
			switch (Quest.cur().type){
				default:
				case 1:
					dialog = new M16A1_Plot_L1();
					break;
				case 2:
					dialog = new M16A1_Plot_L2();
					break;
				case 3:
					dialog = new M16A1_Plot_L3();
					break;
			}
			
			Game.runOnRenderThread(new Callback() {
				@Override
				public void call() {
					GameScene.show(new WndDialog(dialog));
				}
			});

			Quest.cur().given = true;
			Notes.add( Notes.Landmark.WANDMAKER );
		}

		return true;
	}
	
	public static class Quest {

		public static Quest cur() {
			return Dungeons.cur().wandmakerQuest;
		}
		public static void store( Bundle bundle ) {
			Dungeons.MAIN().wandmakerQuest.storeInBundle( bundle );
		}
		public static void restore( Bundle bundle ) {
			Dungeons.MAIN().wandmakerQuest.restoreFromBundle( bundle );
		}
		public static void reset() {
			cur().resetAll();
		}
		private int type;
        public int type(){
            return type;
        }
		// 1 = corpse dust quest
		// 2 = elemental embers quest
		// 3 = rotberry quest
		
		public boolean spawned;
		
		private boolean given;
		
		public Wand wand1;
		public Wand wand2;
		
		private void resetAll() {
			spawned = false;
			type = 0;

			wand1 = null;
			wand2 = null;
		}
		
		private static final String NODE		= "wandmaker";
		
		private static final String SPAWNED		= "spawned";
		private static final String TYPE		= "type";
		private static final String GIVEN		= "given";
		private static final String WAND1		= "wand1";
		private static final String WAND2		= "wand2";

		private static final String RITUALPOS	= "ritualpos";
		
		private void storeInBundle( Bundle bundle ) {
			
			Bundle node = new Bundle();
			
			node.put( SPAWNED, spawned );

			if (wand1 != null) {
				node.put( WAND1, wand1 );
				node.put( WAND2, wand2 );
			}
			
			if (spawned) {
				
				node.put( TYPE, type );
				
				node.put( GIVEN, given );
				

				if (type == 2){
					node.put( RITUALPOS, CeremonialCandle.ritualPos );
				}

			}
			
			bundle.put( NODE, node );
		}
		
		private void restoreFromBundle( Bundle bundle ) {

			Bundle node = bundle.getBundle( NODE );
			if (node.isNull()) {
				resetAll();
				return;
			}

			//奖励已在 init 预生成，与 spawn 无关，未 spawn 时同样保留，不能走 reset 清掉
			wand1 = null;
			wand2 = null;
			if (node.contains(WAND1)) {
				wand1 = (Wand)node.get( WAND1 );
				wand2 = (Wand)node.get( WAND2 );
			}

			spawned = node.getBoolean( SPAWNED );

			if (spawned) {

				type = node.getInt(TYPE);
				
				given = node.getBoolean( GIVEN );

				if (type == 2){
					CeremonialCandle.ritualPos = node.getInt( RITUALPOS );
				}

			} else {
				//未 spawn：只清 transient 状态
				type = 0;
				given = false;
			}
		}
		
		private boolean questRoomSpawned;
		
		public void spawnWandmaker( Level level, Room room ) {
			if (questRoomSpawned) {
				
				questRoomSpawned = false;
				
				Wandmaker npc = new Wandmaker();
				boolean validPos;
				//Do not spawn wandmaker on the entrance, a trap, or in front of a door.
				do {
					validPos = true;
					npc.pos = level.pointToCell(room.random());
					if (npc.pos == level.entrance){
						validPos = false;
					}
					for (Point door : room.connected.values()){
						if (level.trueDistance( npc.pos, level.pointToCell( door ) ) <= 1){
							validPos = false;
						}
					}
					if (level.traps.get(npc.pos) != null){
						validPos = false;
					}
				} while (!validPos);
				level.mobs.add( npc );

				spawned = true;

				given = false;

				//奖励已在 init 预生成则直接使用，否则（旧存档/读档缺失）现场补生成
				genReward();

			}
		}

		//任务奖励预生成：以独立子种子在存档创建（init）时定型奖励，不消耗主随机流，
		//查种器因此在 init 阶段即可读取奖励内容提前剪枝
		public void genReward() {
			if (wand1 != null) return;
			//子种子异或常量（ASCII "WAND"），保证与其他任务的奖励流互不相同
			try (Rng.Scope s = Rng.substream( Dungeon.seed() ^ 0x57414E44L )) {
				wand1 = (Wand) Generator.random(Generator.Category.WAND);
				wand1.cursed = false;
				wand1.upgrade();

				do {
					wand2 = (Wand) Generator.random(Generator.Category.WAND);
				} while (wand2.getClass().equals(wand1.getClass()));
				wand2.cursed = false;
				wand2.upgrade();
			}
		}
		
		public ArrayList<Room> spawnRoom( ArrayList<Room> rooms) {
			questRoomSpawned = false;
			if (!spawned && (type != 0 || (Dungeon.depth() > 6 && Random.Int( 10 - Dungeon.depth() ) == 0))) {
				
				// decide between 1,2, or 3 for quest type.
				if (type == 0) type = Random.Int(3)+1;
				
				switch (type){
					case 1: default:
						rooms.add(new MassGraveRoom());
						break;
					case 2:
						rooms.add(new RitualSiteRoom());
						break;
					case 3:
						rooms.add(new RotGardenRoom());
						break;
				}
		
				questRoomSpawned = true;
				//任务房间已在 initRooms 阶段确定：立即定型奖励并标记已生成，
				//使查种模式（跳过 build/绘制）也能读取杖匠奖励
				spawned = true;
				genReward();
				
			}
			return rooms;
		}
		
		public void complete() {
			wand1 = null;
			wand2 = null;
			if (Dungeon.isSearch()) return;

			CardSelector.INSTANCE().coolDown(1000);
			Notes.remove( Notes.Landmark.WANDMAKER );
		}
	}
}
