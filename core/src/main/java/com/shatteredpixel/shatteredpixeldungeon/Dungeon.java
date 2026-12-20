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

package com.shatteredpixel.shatteredpixeldungeon;

import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.items.Amulet;
import com.shatteredpixel.shatteredpixeldungeon.utils.Rng;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Amok;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Awareness;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Hunger;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Light;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.FestivalCakeBuff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.MagicalSight;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.MindVision;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.RevealedArea;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Talent;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.herotalent.HK416Talent;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.herotalent.HuntressTalent;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.herotalent.Type561Talent;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.abilities.huntress.SpiritHawk;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Mob;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.Blacksmith;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.Ghost;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.Imp;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.Wandmaker;
import com.shatteredpixel.shatteredpixeldungeon.custom.daynight.DayNightMode;
import com.shatteredpixel.shatteredpixeldungeon.effects.TargetedCell;
import com.shatteredpixel.shatteredpixeldungeon.items.DandelionOwner.Card;
import com.shatteredpixel.shatteredpixeldungeon.items.Generator;
import com.shatteredpixel.shatteredpixeldungeon.items.Heap;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.TalismanOfForesight;
import com.shatteredpixel.shatteredpixeldungeon.items.food.Food;
import com.shatteredpixel.shatteredpixeldungeon.items.food.SaltyZongzi;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.Potion;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.Ring;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.Scroll;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfRegrowth;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfWarding;
import com.shatteredpixel.shatteredpixeldungeon.items.ColorItem;
import com.shatteredpixel.shatteredpixeldungeon.journal.Notes;
import com.shatteredpixel.shatteredpixeldungeon.levels.CavesBossLevel;
import com.shatteredpixel.shatteredpixeldungeon.levels.CavesLevel;
import com.shatteredpixel.shatteredpixeldungeon.levels.CityBossLevel;
import com.shatteredpixel.shatteredpixeldungeon.levels.CityLevel;
import com.shatteredpixel.shatteredpixeldungeon.levels.DeadEndLevel;
import com.shatteredpixel.shatteredpixeldungeon.levels.CoffeeRoom;
import com.shatteredpixel.shatteredpixeldungeon.levels.Workshop;
import com.shatteredpixel.shatteredpixeldungeon.levels.DeepCaveBossLevel;
import com.shatteredpixel.shatteredpixeldungeon.levels.DeepCaveLevel;
import com.shatteredpixel.shatteredpixeldungeon.levels.HallsBossLevel;
import com.shatteredpixel.shatteredpixeldungeon.levels.HallsLevel;
import com.shatteredpixel.shatteredpixeldungeon.levels.LastLevel;
import com.shatteredpixel.shatteredpixeldungeon.levels.LastShopLevel;
import com.shatteredpixel.shatteredpixeldungeon.levels.Level;
import com.shatteredpixel.shatteredpixeldungeon.levels.MiningLevel;
import com.shatteredpixel.shatteredpixeldungeon.levels.PrisonBossLevel;
import com.shatteredpixel.shatteredpixeldungeon.levels.PrisonLevel;
import com.shatteredpixel.shatteredpixeldungeon.levels.RabbitBossLevel;
import com.shatteredpixel.shatteredpixeldungeon.levels.Room404;
import com.shatteredpixel.shatteredpixeldungeon.levels.SewerBossLevel;
import com.shatteredpixel.shatteredpixeldungeon.levels.VaultLevel;
import com.shatteredpixel.shatteredpixeldungeon.levels.SewerLevel;
import com.shatteredpixel.shatteredpixeldungeon.levels.ZeroLevel;
import com.shatteredpixel.shatteredpixeldungeon.levels.ZeroLevelSub;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.secret.SecretRoom;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.special.SpecialRoom;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.ui.QuickSlotButton;
import com.shatteredpixel.shatteredpixeldungeon.ui.Toolbar;
import com.shatteredpixel.shatteredpixeldungeon.utils.BArray;
import com.shatteredpixel.shatteredpixeldungeon.utils.DungeonSeed;
import com.shatteredpixel.shatteredpixeldungeon.utils.Gregorian;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndResurrect;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndStartGame;
import com.watabou.noosa.Game;
import com.watabou.utils.Bundle;
import com.watabou.utils.FileUtils;
import com.watabou.utils.PathFinder;
import com.watabou.utils.Random;
import com.watabou.utils.Reflection;
import com.watabou.utils.SparseArray;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.HashSet;
import java.util.LinkedList;

public class Dungeon {

	//当前线程的生成上下文（主游戏为 MAIN，查种 worker 为其私有实例）
	//仅限 State 实现方与类内部使用；外部一律走静态门面
	private static Dungeons cur() {
		return Dungeons.cur();
	}

	//当前上下文英雄的静态简写：生成链与非生成链代码统一走此入口，
	//由 Dungeons.cur() 自动在主上下文/查种 worker 上下文间路由
	public static Hero hero() {
		return cur().hero;
	}

	public static void hero( Hero hero ) {
		cur().hero = hero;
	}

	//查种上下文标记：生成链中用于区分主世界与查种 worker 的全局开关
	public static boolean isSearch() {
		return cur().isSearch;
	}

	//一键进入查种上下文：本线程此后 Dungeons/Random/PathFinder 全部走独立实例，
	//与游戏主线程及其它查种 worker 完全隔离。每个 worker 启动时调用一次。
	public static void enterSearchContext() {
		Dungeons.enterSearchContext();
		Random.enterSearchContext();
		PathFinder.enterSearchContext();
	}

	//一键退出查种上下文，释放本线程的 ThreadLocal 引用。
	public static void exitSearchContext() {
        Dungeons.exitSearchContext();
        Random.exitSearchContext();
		PathFinder.exitSearchContext();
	}

	public static boolean trinketCataNeeded() {
		return depth() < 5 && !LimitedDrops.TRINKET_CATA.dropped() && Random.Int(4-depth()) == 0;
	}

	public static boolean enchantNeeded() {
		if (LimitedDrops.STONE_ENCHANT.dropped())
			return false;
		if (depth() < 5)
			return false;
		if (depth() < 10)
			return Random.Int(14 - depth()) == 0;
		if (depth() < 15)
			return Random.Int(15 - depth()) == 0;
		return false;
	}
	public static boolean intuitionNeeded() {
		return depth() < 5 && !LimitedDrops.STONE_Intuition.dropped() && Random.Int(3-depth()) == 0;
	}

	//enum of items which have limited spawns, records how many have spawned
	//could all be their own separate numbers, but this allows iterating, much nicer for bundling/initializing.
	public static enum LimitedDrops {
		//limited world drops
		STRENGTH_POTIONS,
		UPGRADE_SCROLLS,
		ARCANE_STYLI,
		TRINKET_CATA,
		STONE_ENCHANT,
		STONE_Intuition,

        LaboratoryRoom,
        FairyRoom,
        DropLevel,

		//Health potion sources
		//enemies
        CYCLOPS_HP,
		GUARD_HP,
		SWARM_HP,
		NECRO_HP,
        FACTORY_HP,
		BAT_HP,
		WARLOCK_HP,
		//Demon spawners are already limited in their spawnrate, no need to limit their health drops
		//alchemy
		COOKING_HP,
		BLANDFRUIT_SEED,

		//Other limited enemy drops
		SLIME_WEP,
		SKELE_WEP,
        XMAS_GIFT,
        XMAS_SUGAR,
		THEIF_MISC,
		GUARD_ARM,
		SHAMAN_WAND,
		DM200_EQUIP,
		GOLEM_EQUIP,

		//containers
		VELVET_POUCH,
		SCROLL_HOLDER,
		POTION_BANDOLIER,
		MAGICAL_HOLSTER;

		public int count(){
			return Dungeons.cur().limitedDrops[ordinal()];
		}

		//for items which can only be dropped once, should directly access count otherwise.
		public boolean dropped(){
			return count() != 0;
		}
		public void drop(){
			cur().limitedDrops[ordinal()] = 1;
		}
        public void lost(){
			cur().limitedDrops[ordinal()] = 0;
        }
        public void used(){
			cur().limitedDrops[ordinal()]++;
        }

		public static void reset(){
			Arrays.fill(cur().limitedDrops, 0);
		}

		public static void store( Bundle bundle ){
			int[] arr = Dungeons.MAIN().limitedDrops;
			for (LimitedDrops lim : values()){
				bundle.put(lim.name(), arr[lim.ordinal()]);
			}
		}

		public static void restore( Bundle bundle ){
			int[] arr = Dungeons.MAIN().limitedDrops;
			for (LimitedDrops lim : values()){
				if (bundle.contains(lim.name())){
					arr[lim.ordinal()] = bundle.getInt(lim.name());
				} else {
					arr[lim.ordinal()] = 0;
				}

			}
            if (version < 656){
				arr[LaboratoryRoom.ordinal()] = Statistics.deepestFloor / 5;
                if (Statistics.deepestFloor%5 != 0 &&
                        Statistics.deepestFloor%5 >= (seed()%3 + 2))
					arr[LaboratoryRoom.ordinal()]++;
				arr[FairyRoom.ordinal()] = (Statistics.deepestFloor + 1) / 5;
            }
		}

	}

	public static int challenges;
    public static int mobRan;
    public static boolean ArmorLock;
    public static boolean ArtifactLock;
    public static boolean WandLock;
    public static void resetTest(){
        mobRan = 2;
        ArmorLock = false;
        ArtifactLock = false;
        WandLock = false;
    }

    public static void resetGenerator(){
        boolean hasZongziTalent = Dungeon.hero().hasTalentB(Talent.Type56One_FOOD) || Dungeon.hero().hasTalentB(Talent.BETTER_FOOD);
        for (int j = 0; j < Generator.Category.FOOD.classes.length; j++) {
            if (Generator.Category.FOOD.classes[j] == Food.class )
				Generator.Category.FOOD.probs()[j] = hasZongziTalent ? 2 : 4;
            else if( Generator.Category.FOOD.classes[j] == SaltyZongzi.class)
				Generator.Category.FOOD.probs()[j] = hasZongziTalent ? 2 : 0;
            else if (Food.Pastys.class.isAssignableFrom(Generator.Category.FOOD.classes[j]))
                Generator.Category.FOOD.probs()[j] = Generator.HolidayDiff(Generator.Category.FOOD.classes[j]);
        }
    }
	public static Level level;
    static final Calendar calendar = Calendar.getInstance();
    public static boolean isXMAS(){
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);
        if(month == Calendar.DECEMBER && day >= 24 && day <= 27){
            return true;
        } else if (isGameMode(WndStartGame.GameMode.CHRISTMAS)) {
			return true;
		} else {
            return false;
        }
    }
	public static final HashSet<Class<? extends ColorItem>> guessType = new HashSet<>() ;

	public static QuickSlot quickslot = new QuickSlot();

	public static int gold;
	public static int energy;

	public static HashSet<Integer> chapters;

	public static SparseArray<ArrayList<Item>> droppedItems;
	public static SparseArray<ArrayList<Item>> portedItems;

	public static int version;
	public static int branch;
	public static long GameMode;
    public static String customSeedText = "";
	public static void init(String seedCode){
		init(seedCode, SPDSettings.challenges());
	}

    public static void init(String seedCode,int paramChallenges) {
        resetTest();
		guessType.clear();
		version = Game.versionCode;
		challenges = paramChallenges;
		//全局圣诞节彩蛋开关（0层营地FNC对话切换）：所有新开的存档（含0层基地）生效
		if (SPDSettings.xmasEgg()){
			GameMode |= (long) Math.pow(2, WndStartGame.GameMode.CHRISTMAS.code());
		}
		if (isGameMode(WndStartGame.GameMode.IDENTIFY)){
			if (Challenges.activeChallenges() < 4
					&& !isChallenged(Challenges.NO_FOOD))
				challenges += Challenges.NO_FOOD;
			if (Challenges.activeChallenges() < 4
					&& !isChallenged(Challenges.NO_HEALING))
				challenges += Challenges.NO_HEALING;
			if (Challenges.activeChallenges() < 4
					&& !isChallenged(Challenges.NO_HERBALISM))
				challenges += Challenges.NO_HERBALISM;
			if (Challenges.activeChallenges() < 4
					&& !isChallenged(Challenges.CHAMPION_ENEMIES))
				challenges += Challenges.CHAMPION_ENEMIES;
		}
		Game.Seed = seed();
		Game.Challenges = challenges;
		Game.GameMode = GameMode;
		Actor.resetNextID();

		//清空上一局残留的跳下确认状态，避免新局点虚空时未经询问直接跳下
		com.shatteredpixel.shatteredpixeldungeon.levels.features.Chasm.resetJumpConfirmed();

		// 快捷栏必须在 hero 生成前清空：initHero 内部会 setSlot 写入初始物品
		// （各职业的石弹/法杖/斗篷等），若清空发生在其后会把刚写入的槽位全部抹掉
		quickslot.reset();
		QuickSlotButton.reset();

		// 简易 init 已在上面统一了种子解析/三 init/任务重置/hero 生成
		cur().init(seedCode);
		customSeedText = (seedCode == null) ? "" : seedCode;
		Game.Seed = seed();

		// 添加农历节日检测
		Gregorian.LunarCheckDate();
		
		Statistics.reset();
		DayNightMode.reset();
		Notes.reset();

		gold = 0;
		energy = 0;
		droppedItems = new SparseArray<>();
		portedItems = new SparseArray<>();

		Card.CardPoint.reset();

		chapters = new HashSet<>();

		Badges.reset();

        Buff.affect(hero(), Hunger.class).satisfy(1000);
	}

	public static boolean isGameMode(WndStartGame.GameMode mode){
		return (GameMode & (long) Math.pow(2, mode.code())) != 0;
	}

	public static boolean isChallenged( int mask ) {
		return (challenges & mask) != 0;
	}
	
	private static Level createLevel(Class<? extends Level> levelCls, int levelDepth, int levelBranch){
		Dungeon.level = null;
		Actor.clear();

		Game.Seed = seed();
		Game.Challenges = challenges;
		Game.GameMode = GameMode;

        depth(levelDepth);
        branch(levelBranch);
		if (branch() == 0 && depth() > Statistics.deepestFloor) {
			Statistics.deepestFloor = levelDepth;

            Statistics.completedWithNoKilling = Statistics.qualifiedForNoKilling;
		}
		if (levelBranch > Statistics.deepestSub)
			Statistics.deepestSub = levelBranch;
		Level level = Reflection.newInstance(levelCls);
		assert level != null;

		//建关期专用：主线程建完后立即清空，运行期一律读静态 Dungeon.level
		cur().level = level;
		level.create(levelDepth,levelBranch);
		cur().level = null;
		if (branch() == 0)
			Statistics.qualifiedForNoKilling = !bossLevel();
		return level;
	}
    private static Class<? extends Level> newZeroLevel(int branch){
        switch (branch){
            default: return DeadEndLevel.class;
            case 0: return ZeroLevel.class;
            case 1: return ZeroLevelSub.class;
            case 2: return Room404.class;
            case 3: return CoffeeRoom.class;
            case 4: return Workshop.class;
        }
    }
    private static Class<? extends Level> newSubLevel(int depth, int branch){
		if (branch != 1)
			return DeadEndLevel.class;

        switch(depth){
            default:return DeadEndLevel.class;
            case 10:return RabbitBossLevel.class;
            //铁匠任务矿洞子层：对应洞窟主层 12~14
            case 12: case 13: case 14:return MiningLevel.class;
            //小恶魔任务金库子层：对应城市主层 17~19
            case 17: case 18: case 19:return VaultLevel.class;
            case 25:return LastShopLevel.class;
        }
    }
	public static Class<? extends Level> getNewLevel (int depth, int branch) {
		if (depth == 0)
			return newZeroLevel(branch);
		if (branch > 0)
			return newSubLevel(depth, branch);

        switch (depth) {
            case 1: case 2: case 3: case 4: return SewerLevel.class;
            case 6: case 7: case 8: case 9: return PrisonLevel.class;
            case 11: case 12: case 13: case 14: return CavesLevel.class;
            case 16: case 17: case 18: case 19: return CityLevel.class;
            case 21: case 22: case 23: case 24: return DeepCaveLevel.class;
            case 26: case 27: case 28: case 29: return HallsLevel.class;
            case 5: return SewerBossLevel.class;
            case 10: return PrisonBossLevel.class;
            case 15: return CavesBossLevel.class;
            case 20: return CityBossLevel.class;
            case 25: return DeepCaveBossLevel.class;
            case 30: return HallsBossLevel.class;
            case 31: return LastLevel.class;
            default: return DeadEndLevel.class;
        }
	}
	public static Level newLevel(int depth, int branch){
        return createLevel(getNewLevel(depth, branch), depth, branch);
    }

	public static int depth(){
		return cur().depth;
	}

	public static void depth( int depth ){
		cur().depth = depth;
	}

	public static long seed(){
		return cur().seed;
	}

	public static void seed( long seed ){
		cur().seed = seed;
	}

	public static int branch(){
		return cur().branch;
	}

	public static void branch( int branch ){
		cur().branch = branch;
	}

	public static int mobsToChampion(){
		return cur().mobsToChampion;
	}

	public static void mobsToChampion( int mobsToChampion ){
		cur().mobsToChampion = mobsToChampion;
	}

	public static Level curLevel(){
		return cur().level;
	}

	public static int floorCode(int depth, int branch){ return depth + 1000*branch; }
	public static int curFloorCode(){ return floorCode(depth(), branch()); }

	public static long seedToCreate(){
		return seedForDepth(depth(), branch());
	}

    public static long seedCurLevel(){
        return seedForDepth(depth(), branch());
    }
    public static long seedCurLevel(Level level){
        return seedForDepth(level.levelDepth, level.branch);
    }
	public static long seedForDepth(int depth,int branch){
		try (Rng.Scope s = Rng.substream(seed(), depth + 30 * branch)) {
			return Random.Long();
		}
	}
	
	public static boolean shopOnLevel() {
		return depth() == 6 || depth() == 11 || depth() == 16;
	}
	
	public static boolean bossLevel() {
		return bossLevel( depth() );
	}
	
	public static boolean bossLevel( int depth ) {
		return depth == 5 || depth == 10 || depth == 15 || depth == 20 || depth == 25 || depth == 30;
	}
	
	public static void switchLevel( final Level level, int pos ) {

		//切层时清理旧场景的目标标记，避免随新楼层一起被保存/显示
		TargetedCell.clear();

		if (pos == -2){
			pos = level.exit;
		} else if (pos < 0 || pos >= level.length() || (!level.passable[pos] && !level.avoid[pos])){
			pos = level.entrance;
		}
		
		PathFinder.setMapSize(level.width(), level.height());

        branch=level.branch;
        depth(level.levelDepth);
        branch(level.branch);
		Dungeon.level = level;
		Mob.restoreAllies( level, pos );
		Actor.init();

		level.addRespawner();

		hero().pos = pos;
		
		for(Mob m : level.mobs){
			if (m.pos == hero().pos){
				//displace mob
				for(int i : PathFinder.NEIGHBOURS8()){
					if (Actor.findChar(m.pos+i) == null && level.passable[m.pos + i]){
						m.pos += i;
						break;
					}
				}
			}
		}
		
		Light light = hero().buff( Light.class );
		int baseViewDistance = DayNightMode.effectiveViewDistance( level.viewDistance );
		hero().viewDistance = light == null ? baseViewDistance : Math.max( Light.DISTANCE, baseViewDistance );
		
		hero().curAction = hero().lastAction = null;
		observe();
		try {
			saveAll();
		} catch (IOException e) {
			GirlsFrontlinePixelDungeon.reportException(e);
			/*This only catches IO errors. Yes, this means things can go wrong, and they can go wrong catastrophically.
			But when they do the user will get a nice 'report this issue' dialogue, and I can fix the bug.*/
		}
	}

	public static void dropToChasm( Item item ) {
		//金库是独立分支层但 depth 与主层相同：裂隙里的物品若按 depth+1 转存，
		//会被带到下一主层，从而绕过金库“只能带出一件物品”的限制。
		//改为落在英雄附近的实地上，既不凭空销毁，也不会漏出金库
		if (Dungeon.level instanceof VaultLevel) {
			if (Dungeon.hero() != null) {
				Level lvl = Dungeon.level;
				int origin = Dungeon.hero().pos;
				int land = -1;
				if (lvl.passable[origin] && !lvl.pit[origin]) {
					land = origin;
				} else {
					for (int n : PathFinder.NEIGHBOURS8()) {
						int c = origin + n;
						if (lvl.insideMap(c) && lvl.passable[c] && !lvl.pit[c]) {
							land = c;
							break;
						}
					}
				}
				if (land != -1) {
					lvl.drop(item, land);
				}
			}
			return;
		}
		int depth = depth() + 1;
		ArrayList<Item> dropped = Dungeon.droppedItems.get( depth );
		if (dropped == null) {
			Dungeon.droppedItems.put( depth, dropped = new ArrayList<>() );
		}
		dropped.add( item );
	}

	public static boolean posNeeded() {
		//2 POS each floor set
		int posLeftThisSet = 2 - (LimitedDrops.STRENGTH_POTIONS.count() - (depth() / 5) * 2);
		if (posLeftThisSet <= 0) return false;

		int floorThisSet = (depth() % 5);

		//pos drops every two floors, (numbers 1-2, and 3-4) with a 50% chance for the earlier one each time.
		int targetPOSLeft = 2 - floorThisSet/2;
		if (floorThisSet % 2 == 1 && Random.Int(2) == 0) targetPOSLeft --;

		if (targetPOSLeft < posLeftThisSet) return true;
		else return false;

	}
	
	public static boolean souNeeded() {
		int souLeftThisSet;
		//3 SOU each floor set, 1.5 (rounded) on forbidden runes challenge
		if (isChallenged(Challenges.NO_SCROLLS)){
			souLeftThisSet = Math.round(1.5f - (LimitedDrops.UPGRADE_SCROLLS.count() - (depth() / 5) * 1.5f));
		} else {
			souLeftThisSet = 3 - (LimitedDrops.UPGRADE_SCROLLS.count() - (depth() / 5) * 3);
		}
		if (souLeftThisSet <= 0) return false;

		int floorThisSet = (depth() % 5);
		//chance is floors left / scrolls left
		return Random.Int(5 - floorThisSet) < souLeftThisSet;
	}
	
	public static boolean asNeeded() {
		//1 AS each floor set
		int asLeftThisSet = 1 - (LimitedDrops.ARCANE_STYLI.count() - (depth() / 5));
		if (asLeftThisSet <= 0) return false;

		int floorThisSet = (depth() % 5);
		//chance is floors left / scrolls left
		return Random.Int(5 - floorThisSet) < asLeftThisSet;
	}

	public static boolean interFloorTeleportAllowed(int targetDepth, int targetBranch){
		if (Dungeon.level.locked)
			return false;
		if (targetDepth != Dungeon.level.levelDepth || targetBranch != Dungeon.level.branch) {
			//矿洞不允许非正常途径出去
			if (Dungeon.level instanceof MiningLevel)
				return false;
			//宝库同理
			if (Dungeon.level instanceof VaultLevel)
				return false;
			//宝库不准再进去。
			if (getNewLevel(targetDepth, targetBranch) == VaultLevel.class)
				return false;
		}
		return true;
    }
    private static final String LEVEL_ID        = "level_id";
	private static final String VERSION		    = "version";
	private static final String SEED		    = "seed";
    private static final String SEED_CODE        = "seed_code";
	private static final String CHALLENGES	    = "challenges";
	private static final String MOBS_TO_CHAMPION= "mobs_to_champion";
	private static final String HERO		    = "hero";
	private static final String DEPTH		    = "depth";
	private static final String BRANCH		    = "branch";
	private static final String GOLD		    = "gold";
	private static final String ENERGY		    = "energy";
	private static final String BATTERY		    = "battery";
	private static final String DROPPED         = "dropped%d";
	private static final String PORTED          = "ported%d";
	public static final String LEVEL		    = "level";
	private static final String LIMDROPS        = "limited_drops";
	private static final String CHAPTERS	    = "chapters";
	private static final String QUESTS		    = "quests";
	private static final String BADGES		    = "badges";
    private static final String NOTESAVEA       = "NOTESAVEA";
    private static final String NOTESAVEB       = "NOTESAVEB";
    private static final String LOCKXMAS       = "LOCKXMAS";
	private static final String GAME_MODE		= "Game_Mode";
	public static final String GuessType		= "Guess_Type";
	private static final String SWAPPED_QUICK_SLOTS = "swapped_quick_slots";
	public static void saveGame( int save ) {
		try {
			Bundle bundle = new Bundle();


			version = Game.versionCode;
			bundle.put( VERSION, version );
			bundle.put( SEED, seed() );
            bundle.put( SEED_CODE, customSeedText);
			bundle.put( CHALLENGES, challenges );
			bundle.put( MOBS_TO_CHAMPION, mobsToChampion() );
			bundle.put( HERO, hero() );
			bundle.put( DEPTH, depth() );
			bundle.put( BRANCH, branch() );
			bundle.put( GAME_MODE, GameMode);
			//持久化主副武器快捷栏切换状态（Toolbar.swappedQuickSlots 为静态全局变量，不保存则读档后丢失）
			bundle.put( SWAPPED_QUICK_SLOTS, Toolbar.swappedQuickSlots );

			bundle.put(GuessType, guessType.toArray(new Class[0]));

            bundle.put( GOLD, gold );
			bundle.put( ENERGY, energy );
			for (int d : droppedItems.keyArray()) {
				bundle.put(Messages.format(DROPPED, d), droppedItems.get(d));
			}
			
			for (int p : portedItems.keyArray()){
				bundle.put(Messages.format(PORTED, p), portedItems.get(p));
			}

			quickslot.storePlaceholders( bundle );

			Bundle limDrops = new Bundle();
			LimitedDrops.store( limDrops );
			bundle.put ( LIMDROPS, limDrops );
			Card.CardPoint.store( bundle );
			
			int count = 0;
			int ids[] = new int[chapters.size()];
			for (Integer id : chapters) {
				ids[count++] = id;
			}
			bundle.put( CHAPTERS, ids );
			
			Bundle quests = new Bundle();
			Ghost		.Quest.store( quests );
			Wandmaker	.Quest.store( quests );
			Blacksmith	.Quest.store( quests );
			Imp			.Quest.store( quests );
			bundle.put( QUESTS, quests );
			
			SpecialRoom.store( bundle );
			SecretRoom.store( bundle );
			
			Statistics.storeInBundle( bundle );
			Notes.storeInBundle( bundle );
			Generator.store( bundle );
			
			Scroll.save( bundle );
			Potion.save( bundle );
			Ring.save( bundle );

			Actor.storeNextID( bundle );

			//持久化活动目标标记（位置、颜色与到期时间）
			TargetedCell.store( bundle );
			
			Bundle badges = new Bundle();
			Badges.saveLocal( badges );
			bundle.put( BADGES, badges );

			FileUtils.bundleToFile( GamesInProgress.gameFile(save), bundle);
			
		} catch (IOException e) {
			GamesInProgress.setUnknown( save );
			GirlsFrontlinePixelDungeon.reportException(e);
		}
	}
	
	public static void saveLevel( int save ) throws IOException {
		Bundle bundle = new Bundle();
		bundle.put( LEVEL, level );
        if(level!=null&&level.FirstSave){//mark
            level.FirstSave = false;
            FileUtils.bundleToFile(GamesInProgress.depthFile(save,level.levelDepth, level.branch, true), bundle);
        }
        FileUtils.bundleToFile(GamesInProgress.depthFile(save,level.levelDepth, level.branch, false), bundle);
    }
	
	public static void saveAll() throws IOException {
		if (hero() != null && (hero().isAlive() || WndResurrect.instance != null)) {

			Actor.fixTime();
			saveGame( GamesInProgress.curSlot );
			saveLevel( GamesInProgress.curSlot );

			GamesInProgress.set( GamesInProgress.curSlot, depth(), challenges, hero() );
		}
	}

	public static void loadGame( int save, boolean fullLoad ) throws IOException {
        resetTest();
		Bundle bundle = FileUtils.bundleFromFile( GamesInProgress.gameFile( save ) );

		//读档时同样刷新农历节日状态，否则中秋等节日需开新局才生效
		Gregorian.LunarCheckDate();

		branch = bundle.contains( BRANCH ) ? bundle.getInt( BRANCH ) : bundle.getInt( LEVEL_ID )/1000;

		version = bundle.getInt( VERSION );
		seed(bundle.contains( SEED ) ? bundle.getLong( SEED ) : DungeonSeed.randomSeed());
		Game.Seed = seed();
        customSeedText = bundle.contains( SEED_CODE ) ? bundle.getString( SEED_CODE ) : "";
        guessType.clear();
		if (bundle.contains(GuessType))
			guessType.addAll(Arrays.<Class<? extends ColorItem>>asList(bundle.getClassArray(GuessType)));
		GameMode = bundle.getLong(GAME_MODE);
		if (bundle.getBoolean(LOCKXMAS))
			GameMode += (long) Math.pow(2, WndStartGame.GameMode.CHRISTMAS.code());
		Game.GameMode = GameMode;

		//恢复主副武器快捷栏切换状态（旧存档无该键时默认为 false）
		Toolbar.swappedQuickSlots = bundle.contains( SWAPPED_QUICK_SLOTS ) && bundle.getBoolean( SWAPPED_QUICK_SLOTS );

		Actor.clear();
		Actor.restoreNextID( bundle );

		//恢复目标标记，待场景重建后重新创建显示对象
		TargetedCell.restore( bundle );

		quickslot.reset();
		QuickSlotButton.reset();

		level = null;
		depth(-1);

		challenges = bundle.getInt( CHALLENGES );
		Game.Challenges = challenges;
		mobsToChampion(bundle.getInt( MOBS_TO_CHAMPION ));
		
		Scroll.restore( bundle );
		Potion.restore( bundle );
		Ring.restore( bundle );

		Card.CardPoint.restore( bundle );
		quickslot.restorePlaceholders( bundle );

        Statistics.restoreFromBundle( bundle );
		if (fullLoad) {
			
			LimitedDrops.restore( bundle.getBundle(LIMDROPS) );

			chapters = new HashSet<>();
			int[] ids = bundle.getIntArray( CHAPTERS );
			if (ids != null) {
				for (int id : ids) {
					chapters.add( id );
				}
			}
			
			Bundle quests = bundle.getBundle( QUESTS );
			if (!quests.isNull()) {
				Ghost.Quest.restore( quests );
				Wandmaker.Quest.restore( quests );
				Blacksmith.Quest.restore( quests );
				Imp.Quest.restore( quests );
			} else {
				Ghost.Quest.reset();
				Wandmaker.Quest.reset();
				Blacksmith.Quest.reset();
				Imp.Quest.reset();
			}
			
			SpecialRoom.restore(bundle);
			SecretRoom.restore(bundle);
		}
		
		Bundle badges = bundle.getBundle(BADGES);
		if (!badges.isNull())
			Badges.loadLocal( badges );
		else
			Badges.reset();
		
		Notes.restoreFromBundle( bundle );
		if (bundle.contains(NOTESAVEA) && bundle.contains(NOTESAVEB)) {
			ArrayList<Class<? extends Item>> itemOfSave = new ArrayList<Class<? extends Item>>(Arrays.<Class<? extends Item>>asList(bundle.getClassArray(NOTESAVEA)));
			ArrayList<String> NoteOfSave = new ArrayList<>(Arrays.asList(bundle.getStringArray(NOTESAVEB)));
			while (itemOfSave.size() > NoteOfSave.size())
				itemOfSave.remove(itemOfSave.size()-1);
			while (NoteOfSave.size() > itemOfSave.size())
				NoteOfSave.remove(NoteOfSave.size()-1);
			Item item;
			while (!itemOfSave.isEmpty())
				if ((item = Reflection.newInstance(itemOfSave.remove(0))) != null)
					item.addOldNote(NoteOfSave.remove(0));
		}

		hero(null);
		hero((Hero)bundle.get( HERO ));
		depth(bundle.getInt( DEPTH ));
		branch( branch );

		gold = bundle.getInt( GOLD );
		energy = bundle.getInt( ENERGY );
		Generator.restore( bundle );
		resetGenerator();

		droppedItems = new SparseArray<>();
		portedItems = new SparseArray<>();
		for (int i=1; i <= 31; i++) {
			
			//dropped items
			ArrayList<Item> items = new ArrayList<>();
			if (bundle.contains(Messages.format( DROPPED, i )))
                items = bundle.getArrayList( Messages.format( DROPPED, i ), Item.class);
			if (!items.isEmpty()) {
				droppedItems.put( i, items );
			}
			
			//ported items
			items = new ArrayList<>();
			if (bundle.contains(Messages.format( PORTED, i )))
                items = bundle.getArrayList( Messages.format( PORTED, i ), Item.class);
			if (!items.isEmpty()) {
				portedItems.put( i, items );
			}
		}

	}
    public static void GetSight(){
        // 56-1式天赋：战地侦察（实现见 Type561Talent）
        Type561Talent.onLevelEnter();
    }

    public static Level tryLoadLevel(int depth, int branch, boolean copy){//mark
        Level level = BeforeTryLoadLevel(depth, branch, copy);
        if (level!=null){
            GetSight();
            return level;
        }
        return null;
    }

    private static Level BeforeTryLoadLevel(int depth, int branch, boolean copy){
        final int save=GamesInProgress.curSlot;
        final String fileName=GamesInProgress.depthFile(save,depth,branch,copy);
        if(FileUtils.fileExists(fileName)){
            //file may be deleted between fileExists and loadLevel,who knows.
            try{
                return loadLevel(save,depth,branch, copy);
            }catch(IOException e){
                GirlsFrontlinePixelDungeon.reportException(e);
            }
        }
        return null;
    }
    public static Level loadLevel(int save,int depth,int branch, boolean copy) throws IOException {
        Dungeon.level = null;
        Actor.clear();

        Bundle bundle = FileUtils.bundleFromFile( GamesInProgress.depthFile(save,depth,branch, copy));

        Level level = (Level) bundle.get( LEVEL );
		if (level == null){
			throw new IOException();
		} else {
			return level;
		}
	}
	
	public static void deleteGame( int save, boolean deleteLevels ) {

		if (deleteLevels) {
			String folder = GamesInProgress.gameFolder(save);
			for (String file : FileUtils.filesInDir(folder)){
				if (file.contains("depth")){
					FileUtils.deleteFile(folder + "/" + file);
				}
			}
		}

		FileUtils.zeroFile(GamesInProgress.gameFile(save), 1);
		
		GamesInProgress.delete( save );
	}
	
	public static void preview( GamesInProgress.Info info, Bundle bundle ) {
		info.depth = bundle.getInt( DEPTH );
		info.version = bundle.getInt( VERSION );
		info.challenges = bundle.getInt( CHALLENGES );
		Hero.preview( info, bundle.getBundle( HERO ) );
		Statistics.preview( info, bundle );
	}
	
	public static void fail( Class cause ) {
		if (WndResurrect.instance == null) {
			Rankings.INSTANCE.submit( false, cause );
		}
	}
	
	public static void win( Class cause ) {

		hero().belongings.identify();

		Rankings.INSTANCE.submit( true, cause );
	}

	//default to recomputing based on max hero vision, in case vision just shrank/grew
	public static void observe(){
		DayNightMode.update();
		int dist = Math.max(Dungeon.hero().viewDistance, 8);
		// 女猎（隼）远视视野距离乘数（实现见 HuntressTalent）
		dist *= HuntressTalent.farsightMultiplier(Dungeon.hero());
		// HK416天赋：2.5x ACOG镜视野加成
		dist += HK416Talent.acogVisionBonus(Dungeon.hero());
		// 节日蛋糕buff：击杀boss前视野+1格
		FestivalCakeBuff cake = Dungeon.hero().buff(FestivalCakeBuff.class);
		if (cake != null && cake.isVisionActive()){
			dist += FestivalCakeBuff.VISION_BONUS;
		}

		if (Dungeon.hero().buff(MagicalSight.class) != null){
			dist = Math.max( dist, MagicalSight.DISTANCE );
		}

		observe( dist+1 );
	}
	
	public static void observe( int dist ) {

		if (level == null) {
			return;
		}
		
		level.updateFieldOfView(hero(), level.heroFOV);

		int x = hero().pos % level.width();
		int y = hero().pos / level.width();
	
		//left, right, top, bottom
		int l = Math.max( 0, x - dist );
		int r = Math.min( x + dist, level.width() - 1 );
		int t = Math.max( 0, y - dist );
		int b = Math.min( y + dist, level.height() - 1 );
	
		int width = r - l + 1;
		int height = b - t + 1;
		
		int pos = l + t * level.width();
	
		for (int i = t; i <= b; i++) {
			BArray.or( level.visited, level.heroFOV, pos, width, level.visited );
			pos+=level.width();
		}
	
		GameScene.updateFog(l, t, width, height);
		
		if (hero().buff(MindVision.class) != null){
			for (Mob m : level.mobs.toArray(new Mob[0])){
				BArray.or( level.visited, level.heroFOV, m.pos - 1 - level.width(), 3, level.visited );
				BArray.or( level.visited, level.heroFOV, m.pos, 3, level.visited );
				BArray.or( level.visited, level.heroFOV, m.pos - 1 + level.width(), 3, level.visited );
				//updates adjacent cells too
				GameScene.updateFog(m.pos, 2);
			}
		}
		
		if (hero().buff(Awareness.class) != null){
			for (Heap h : level.heaps.valueList()){
				BArray.or( level.visited, level.heroFOV, h.pos - 1 - level.width(), 3, level.visited );
				BArray.or( level.visited, level.heroFOV, h.pos - 1, 3, level.visited );
				BArray.or( level.visited, level.heroFOV, h.pos - 1 + level.width(), 3, level.visited );
				GameScene.updateFog(h.pos, 2);
			}
		}

		for (TalismanOfForesight.CharAwareness c : hero().buffs(TalismanOfForesight.CharAwareness.class)){
			Char ch = (Char) Actor.findById(c.charID);
			if (ch == null || !ch.isAlive()) continue;
			BArray.or( level.visited, level.heroFOV, ch.pos - 1 - level.width(), 3, level.visited );
			BArray.or( level.visited, level.heroFOV, ch.pos - 1, 3, level.visited );
			BArray.or( level.visited, level.heroFOV, ch.pos - 1 + level.width(), 3, level.visited );
			GameScene.updateFog(ch.pos, 2);
		}

		for (TalismanOfForesight.HeapAwareness h : hero().buffs(TalismanOfForesight.HeapAwareness.class)){
			if (depth() != h.depth) continue;
			BArray.or( level.visited, level.heroFOV, h.pos - 1 - level.width(), 3, level.visited );
			BArray.or( level.visited, level.heroFOV, h.pos - 1, 3, level.visited );
			BArray.or( level.visited, level.heroFOV, h.pos - 1 + level.width(), 3, level.visited );
			GameScene.updateFog(h.pos, 2);
		}

		for (RevealedArea a : hero().buffs(RevealedArea.class)){
			if (depth() != a.depth) continue;
			BArray.or( level.visited, level.heroFOV, a.pos - 1 - level.width(), 3, level.visited );
			BArray.or( level.visited, level.heroFOV, a.pos - 1, 3, level.visited );
			BArray.or( level.visited, level.heroFOV, a.pos - 1 + level.width(), 3, level.visited );
			GameScene.updateFog(a.pos, 2);
		}

		for (Char ch : Actor.chars()){
			if (ch instanceof WandOfWarding.Ward
					|| ch instanceof WandOfRegrowth.Lotus
					|| ch instanceof SpiritHawk.HawkAlly){
				x = ch.pos % level.width();
				y = ch.pos / level.width();

				//left, right, top, bottom
				dist = ch.viewDistance+1;
				l = Math.max( 0, x - dist );
				r = Math.min( x + dist, level.width() - 1 );
				t = Math.max( 0, y - dist );
				b = Math.min( y + dist, level.height() - 1 );

				width = r - l + 1;
				height = b - t + 1;

				pos = l + t * level.width();

				for (int i = t; i <= b; i++) {
					BArray.or( level.visited, level.heroFOV, pos, width, level.visited );
					pos+=level.width();
				}
				GameScene.updateFog(ch.pos, dist);
			}
		}

		GameScene.afterObserve();
	}

	//we store this to avoid having to re-allocate the array with each pathfind
	private static boolean[] passable;

	private static void setupPassable(){
		if (passable == null || passable.length != Dungeon.level.length())
			passable = new boolean[Dungeon.level.length()];
		else
			BArray.setFalse(passable);
	}

	public static LinkedList<Integer> findPath(Char ch, int to, boolean[] pass, boolean[] vis, boolean chars) {

		setupPassable();
		if (ch.flying || ch.buff( Amok.class ) != null) {
			BArray.or( pass, Dungeon.level.avoid, passable );
		} else {
			System.arraycopy( pass, 0, passable, 0, Dungeon.level.length() );
		}

        if (!(ch instanceof Hero)){
            BArray.or( passable, Dungeon.level.special, passable );
        }
        if (ch instanceof Mob){
            //特殊怪物可把额外地形视为可通行（如矿洞幽光/守卫穿过水晶簇）
            ((Mob) ch).modifyPassable( passable );
        }
		if (chars && Char.hasProp(ch, Char.Property.LARGE)){
			BArray.and( passable, Dungeon.level.openSpace, passable );
		}

		if (chars) {
			for (Char c : Actor.chars()) {
				if (vis[c.pos]) {
					passable[c.pos] = false;
				}
			}
		}

		return PathFinder.find( ch.pos, to, passable, Dungeon.level.oneWay );

	}

	public static int findStep(Char ch, int to, boolean[] pass, boolean[] visible, boolean chars ) {

		if (Dungeon.level.adjacent( ch.pos, to )) {
			//相邻快路径绕过 PathFinder，需单独校验单向
			return Actor.findChar( to ) == null && (pass[to] || Dungeon.level.avoid[to])
					&& Dungeon.level.canStep( ch.pos, to ) ? to : -1;
		}

		setupPassable();
		if (ch.flying || ch.buff( Amok.class ) != null) {
			BArray.or( pass, Dungeon.level.avoid, passable );
		} else {
			System.arraycopy( pass, 0, passable, 0, Dungeon.level.length() );
		}

        if (!(ch instanceof Hero)){
            BArray.or( passable, Dungeon.level.special, passable );
        }
        if (ch instanceof Mob){
            //特殊怪物可把额外地形视为可通行（如矿洞幽光/守卫穿过水晶簇）
            ((Mob) ch).modifyPassable( passable );
        }

		if (Char.hasProp(ch, Char.Property.LARGE)){
			BArray.and( passable, Dungeon.level.openSpace, passable );
		}

		if (chars){
			for (Char c : Actor.chars()) {
				if (visible[c.pos]) {
					passable[c.pos] = false;
				}
			}
		}
		
		return PathFinder.getStep( ch.pos, to, passable, Dungeon.level.oneWay );

	}
	
	public static int flee( Char ch, int from, boolean[] pass, boolean[] visible, boolean chars ) {

		setupPassable();
		if (ch.flying) {
			BArray.or( pass, Dungeon.level.avoid, passable );
		} else {
			System.arraycopy( pass, 0, passable, 0, Dungeon.level.length() );
		}
        if (!(ch instanceof Hero)){
            BArray.or( pass, Dungeon.level.special, passable );
        }
        if (ch instanceof Mob){
            //特殊怪物可把额外地形视为可通行（如矿洞幽光/守卫穿过水晶簇）
            ((Mob) ch).modifyPassable( passable );
        }
		if (Char.hasProp(ch, Char.Property.LARGE)){
			BArray.and( passable, Dungeon.level.openSpace, passable );
		}

		passable[ch.pos] = true;

		//only consider chars impassable if our retreat path runs into them
		int step = PathFinder.getStepBack( ch.pos, from, passable, Dungeon.level.oneWay );
		while (step != -1 && Actor.findChar(step) != null){
			passable[step] = false;
			step = PathFinder.getStepBack( ch.pos, from, passable, Dungeon.level.oneWay );
		}
		return step;
		
	}

}
