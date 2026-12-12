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

package com.shatteredpixel.shatteredpixeldungeon.levels;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.Challenges;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.GirlsFrontlinePixelDungeon;
import com.shatteredpixel.shatteredpixeldungeon.Statistics;
import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.blobs.Blob;
import com.shatteredpixel.shatteredpixeldungeon.actors.blobs.SmokeScreen;
import com.shatteredpixel.shatteredpixeldungeon.actors.blobs.Web;
import com.shatteredpixel.shatteredpixeldungeon.actors.blobs.WellWater;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Awareness;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Blindness;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.ChampionEnemy;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.FestivalCakeBuff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.LockedFloor;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.MagicalSight;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.MindVision;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.PinCushion;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.RevealedArea;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Shadows;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.SuperAiFlight;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.HeroSubClass;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.herotalent.HK416Talent;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.herotalent.HuntressTalent;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.herotalent.Type561Talent;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.abilities.huntress.SpiritHawk;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Bestiary;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Mob;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.RatXMAS;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.YogFist;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.Sheep;
import com.shatteredpixel.shatteredpixeldungeon.effects.particles.FlowParticle;
import com.shatteredpixel.shatteredpixeldungeon.effects.particles.WindParticle;
import com.shatteredpixel.shatteredpixeldungeon.items.AutoIdentify;
import com.shatteredpixel.shatteredpixeldungeon.items.Generator;
import com.shatteredpixel.shatteredpixeldungeon.items.Heap;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.Stylus;
import com.shatteredpixel.shatteredpixeldungeon.items.Torch;
import com.shatteredpixel.shatteredpixeldungeon.custom.daynight.DayNightMode;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.TalismanOfForesight;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.TimekeepersHourglass;
import com.shatteredpixel.shatteredpixeldungeon.items.keys.Key;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfStrength;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfUpgrade;
import com.shatteredpixel.shatteredpixeldungeon.items.stones.StoneOfEnchantment;
import com.shatteredpixel.shatteredpixeldungeon.items.stones.StoneOfIntuition;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.TrinketCatalyst;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfRegrowth;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfWarding;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.HeavyBoomerang;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.DimensionalSundial;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.EyeOfNewt;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.MossyClump;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.TrapMechanism;
import com.shatteredpixel.shatteredpixeldungeon.journal.IdentifyKnowledge;
import com.shatteredpixel.shatteredpixeldungeon.levels.features.Chasm;
import com.shatteredpixel.shatteredpixeldungeon.levels.features.Door;
import com.shatteredpixel.shatteredpixeldungeon.levels.features.HighGrass;
import com.shatteredpixel.shatteredpixeldungeon.levels.painters.Painter;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.Room;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.Trap;
import com.shatteredpixel.shatteredpixeldungeon.levels.triggers.Trigger;
import com.shatteredpixel.shatteredpixeldungeon.mechanics.ShadowCaster;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.plants.BlandfruitBush;
import com.shatteredpixel.shatteredpixeldungeon.plants.Plant;
import com.shatteredpixel.shatteredpixeldungeon.plants.Swiftthistle;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSprite;
import com.shatteredpixel.shatteredpixeldungeon.tiles.CustomTilemap;
import com.shatteredpixel.shatteredpixeldungeon.utils.BArray;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.watabou.noosa.Game;
import com.watabou.noosa.Group;
import com.watabou.noosa.audio.Sample;
import com.watabou.utils.Bundlable;
import com.watabou.utils.Bundle;
import com.watabou.utils.PathFinder;
import com.watabou.utils.Point;
import com.shatteredpixel.shatteredpixeldungeon.utils.Rng;
import com.watabou.utils.Random;
import com.watabou.utils.Reflection;
import com.watabou.utils.SparseArray;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;

public abstract class Level implements Bundlable {
	
	public static enum Feeling {
		NONE,
		CHASM,
		WATER,
		GRASS,
		DARK,
		LARGE,
		TRAPS,
		SECRETS
	}

	protected int width;
	protected int height;
	protected int length;
    public boolean FirstSave = true;
	
	protected static final float TIME_TO_RESPAWN	= 50;

	public int levelDepth;
    public boolean prevent  = false;

    public int branch;
	public int version;
	
	public int[] map;
	public boolean[] visited;
	public boolean[] mapped;
	public boolean[] discoverable;

	public int viewDistance = Dungeon.isChallenged( Challenges.DARKNESS ) ? 2 : 8;
	
	public boolean[] heroFOV;
	
	public boolean[] passable;
	public boolean[] losBlocking;
	public boolean[] flammable;
	public boolean[] secret;
	public boolean[] solid;
	public boolean[] avoid;
	public boolean[] water;
	public boolean[] pit;
    public boolean[] breakable;
    public boolean[] special;
    public boolean[] flammableB;

	public boolean[] openSpace;
    public boolean[] sharedVision;

	//单向行走禁止方向，按格记录，位序 NW,N,NE,W,E,SW,S,SE
	public int[] oneWay;
	
	public Feeling feeling = Feeling.NONE;
	
	public int entrance;
	public int exit;

	//when a boss level has become locked.
	public boolean locked = false;
	
	public HashSet<Mob> mobs;
	public SparseArray<Heap> heaps;
	public HashMap<Class<? extends Blob>,Blob> blobs;
	public SparseArray<Plant> plants;
	public SparseArray<Trap> traps;
	public SparseArray<Trigger> triggers;
	public HashSet<CustomTilemap> customTiles;
	public HashSet<CustomTilemap> customWalls;
	// 4.0 架构补丁：地形层之上绘制的自定义贴图（如金库旗帜）
	public HashSet<CustomTilemap> customTerrain;
	public HashMap<Integer, ArrayList<Plant>> triggeredPlant = new HashMap<>();
	
	protected ArrayList<Item> itemsToSpawn = new ArrayList<>();

	protected Group visuals;
	
	//leaf particle color (blobs/Regrowth and so on)
	public int color1 = 0x004400;
	public int color2 = 0x88CC44;

	private static final String LEVEL_DEPTH = "levelDepth";
    private static final String LEVEL_ID    = "levelId";
    private static final String BRANCH      = "branch";
	private static final String VERSION     = "version";
	private static final String WIDTH       = "width";
	private static final String HEIGHT      = "height";
	private static final String MAP			= "map";
	private static final String ONE_WAY		= "oneWay";
	private static final String VISITED		= "visited";
	private static final String MAPPED		= "mapped";
	private static final String ENTRANCE	= "entrance";
	private static final String EXIT		= "exit";
	private static final String LOCKED      = "locked";
	private static final String HEAPS		= "heaps";
	private static final String PLANTS		= "plants";
	private static final String TRAPS       = "traps";
	private static final String TRIGGERS    = "triggers";
	private static final String CUSTOM_TILES= "customTiles";
	private static final String CUSTOM_WALLS= "customWalls";
	// 4.0 架构补丁：地形层自定义贴图存档键
	private static final String CUSTOM_TERRAIN = "customTerrain";
	private static final String MOBS		= "mobs";
	private static final String BLOBS		= "blobs";
	private static final String FEELING		= "feeling";
    private static final String FIRSTSAVE   = "firstsave";
    private static final String SHARED_VISION = "SHARED_VISION";
    private static final String PREVENT         = "prevent";
	public boolean creating;
    private void addItemToSpawn() {
        addItemToSpawn(Generator.random(Generator.Category.FOOD));

        if (DayNightMode.isEnabled()) {
            //昼夜模式：每层随机刷新0-2个火把，不再固定发放黑暗挑战火把
            int torches = Random.Int(3);
            for (int i = 0; i < torches; i++) {
                addItemToSpawn(new Torch());
            }
        }
        else if (Dungeon.isChallenged(Challenges.DARKNESS)){
            addItemToSpawn( new Torch() );
        }

        if ( Dungeon.posNeeded() ) {
            addItemToSpawn( new PotionOfStrength() );
            Dungeon.LimitedDrops.STRENGTH_POTIONS.used();
            //章节配额：章内第1-2层与第3-4层各恰好产出一瓶力量药水；配额规则已知，立即激活
            int posBase = (Dungeon.floorCode(levelDepth, branch) / 5) * 5;
            int posFirst = Dungeon.floorCode(levelDepth, branch) % 5 <= 2 ? posBase + 1 : posBase + 3;
            AutoIdentify.tagFloor(new int[]{posFirst, posFirst + 1}, IdentifyKnowledge.Category.POTION,
                    new Class[]{PotionOfStrength.class}, 1, 1,
                    IdentifyKnowledge.Origin.RUN, "章节固定配额的力量药水：每对相邻楼层中恰好一瓶。");
        }
        if ( Dungeon.souNeeded() ) {
            addItemToSpawn( new ScrollOfUpgrade() );
            Dungeon.LimitedDrops.UPGRADE_SCROLLS.used();
            //章节配额：每章固定产出升级卷轴（本张在本章楼层中至少一张）；配额规则已知，立即激活
            int souChapter = Dungeon.floorCode(levelDepth, branch) / 5;
            int[] souFloors = souChapter == 0
                    ? new int[]{1, 2, 3, 4}
                    : new int[]{souChapter * 5, souChapter * 5 + 1, souChapter * 5 + 2, souChapter * 5 + 3, souChapter * 5 + 4};
            AutoIdentify.tagFloor(souFloors, IdentifyKnowledge.Category.SCROLL,
                    new Class[]{ScrollOfUpgrade.class}, 1, -1,
                    IdentifyKnowledge.Origin.RUN, "章节固定配额的升级卷轴：本章楼层中至少一张。");
        }
        if ( Dungeon.asNeeded() ) {
            addItemToSpawn( new Stylus() );
            Dungeon.LimitedDrops.ARCANE_STYLI.used();
        }
        if ( Dungeon.trinketCataNeeded() ){
            Dungeon.LimitedDrops.TRINKET_CATA.drop();
            addItemToSpawn( new TrinketCatalyst());
        }
        if ( Dungeon.enchantNeeded() ){
            Dungeon.LimitedDrops.STONE_ENCHANT.drop();
            addItemToSpawn( new StoneOfEnchantment() );
        }

        if ( Dungeon.intuitionNeeded() ){
            Dungeon.LimitedDrops.STONE_Intuition.drop();
            addItemToSpawn( new StoneOfIntuition() );
        }

    }
	public void create(int levelDepth, int levelBranch){
		this.levelDepth=levelDepth;
		this.branch   =levelBranch;
		creating = true;
		try (Rng.Scope lv = Rng.levelStream(levelDepth, levelBranch)) {

            //固定物品发放
            if (!(Dungeon.bossLevel()) && levelBranch == 0)
                addItemToSpawn();

            //楼层氛围初始设置
            try (Rng.Scope lw = Rng.nextSubstream()) {
                if (!(Dungeon.bossLevel()) && levelBranch == 0) {
                    if (Dungeon.depth() > 1) {
                        //50% chance of getting a level feeling
                        //~7.15% chance for each feeling
                        switch (Random.Int( 14 )) {
                            case 0:
                                feeling = Feeling.CHASM;
                                break;
                            case 1:
                                feeling = Feeling.WATER;
                                break;
                            case 2:
                                feeling = Feeling.GRASS;
                                break;
                            case 3:
                                //昼夜模式不采用黑暗层氛围，由回合数决定昼夜
                                if (DayNightMode.isEnabled()) {
                                    feeling = Feeling.NONE;
                                } else {
                                    feeling = Feeling.DARK;
                                    addItemToSpawn(new Torch());

                                    viewDistance = Math.round(viewDistance/2f);
                                }
                                break;
                            case 4:
                                feeling = Feeling.LARGE;
                                addItemToSpawn(Generator.random(Generator.Category.FOOD));
                                break;
                            case 5:
                                feeling = Feeling.TRAPS;
                                break;
                            case 6:
                                feeling = Feeling.SECRETS;
                                break;
                        }

                    }
                }
            }
            //饰品影响楼层氛围
            try (Rng.Scope lw = Rng.nextSubstream()) {
                //苔藓团/陷阱机关饰品：可将普通层改写为对应生态层（实现见 MossyClump/TrapMechanism）
                if (feeling == Feeling.NONE && Random.Float() < MossyClump.overrideNormalLevelChance())
                    feeling = MossyClump.getNextFeeling();
                else if (feeling == Feeling.NONE && Random.Float() < TrapMechanism.overrideNormalLevelChance())
                    feeling = TrapMechanism.getNextFeeling();
            }

			//重置本层容器（预生成产物放在独立的 Creating 列表中，不随绘制重试清空）
			width = height = length = 0;

			mobs = new HashSet<>();
			heaps = new SparseArray<>();
			blobs = new HashMap<>();
			plants = new SparseArray<>();
			traps = new SparseArray<>();
			triggers = new SparseArray<>();
			customTiles = new HashSet<>();
			customWalls = new HashSet<>();
			customTerrain = new HashSet<>();
			triggeredPlant = new HashMap<>();

			heapsCreating = new ArrayList<>();
			mobsCreating = new ArrayList<>();

			//实例预生成：房间与房间内容 → 怪物 → 物品，全部在 build 之前完成
			//房间内容与房间共用 createRooms 随机流，物品生成与后续落位彻底分离
			try (Rng.Scope lw = Rng.nextSubstream()) {
				createRooms();
				createRoomContents();
			}
			try (Rng.Scope lw = Rng.nextSubstream()) {
				createMobs();
			}
			try (Rng.Scope lw = Rng.nextSubstream()) {
				createItems();
			}

			//查种模式也要把四个落位子流依次开出来：子流的开合次数与顺序固定，
			//父流消耗序列才与正式局完全一致（不再依赖"它们正好排在楼层流末尾"这一位置巧合）
			final boolean search = Dungeon.isSearch();

			//建设地图：仅做布局与绘制，不再生成实例
			try (Rng.Scope lw = Rng.nextSubstream()) {
				if (!search) {
					while (!build()) {
						//绘制重试：清掉本次绘制产物，预生成内容保持不变
						resetBuiltState();
					}

					buildFlagMaps();
					cleanWalls();
				}
			}
			//落位：每个随机落点使用独立子流，跳过落位不会影响预生成结果
			try (Rng.Scope lw = Rng.nextSubstream()) {
				if (!search) placeMobs();
			}
			try (Rng.Scope lw = Rng.nextSubstream()) {
				if (!search) placeItems();
			}
			//望远镜初始化透明度：查种模式 heaps 为空、循环本就空转，子流照开以对齐父流
			try (Rng.Scope lw = Rng.nextSubstream()) {
				if (!search) {
					for (Heap heap : heaps.values()) {
                        heap.opacity();
                        for (Item item : heap.items) {
							if (item instanceof ScrollOfUpgrade || item instanceof PotionOfStrength)
								heap.opacity = Math.max(heap.opacityReroll(), 0.1f);
							if (item instanceof Key)
								heap.opacity = Math.max(heap.opacityReroll(), 0.2f);
						}
					}
				}
			}

			if (!search) {
				//落位完成后释放预生成暂存，避免重复登记
				heapsCreating.clear();
				mobsCreating.clear();
			} else {
				//查种：跳过 build 与落位，直接暴露预生成内容供读取
				materializeForSearch();
			}
		}
		creating = false;

		for (Integer pos : triggeredPlant.keySet())
			for (Plant plant : triggeredPlant.get(pos))
				plant.activate(pos);
		triggeredPlant.clear();
	}
	
	public void setSize(int w, int h){
		
		width = w;
		height = h;
		length = w * h;
		
		map = new int[length];
		Arrays.fill( map, feeling == Level.Feeling.CHASM ? Terrain.CHASM : Terrain.WALL );
		
		visited     = new boolean[length];
		mapped      = new boolean[length];
		
		heroFOV     = new boolean[length];
		
		passable	= new boolean[length];
		losBlocking	= new boolean[length];
		flammable = new boolean[length];
		secret		= new boolean[length];
		solid		= new boolean[length];
		avoid		= new boolean[length];
		water		= new boolean[length];
		pit			= new boolean[length];
        breakable	= new boolean[length];
        special     = new boolean[length];
        flammableB  = new boolean[length];
        sharedVision= new boolean[length];

		openSpace   = new boolean[length];
		
		PathFinder.setMapSize(w, h);
	}
	
	public void reset() {
		
		for (Mob mob : mobs.toArray( new Mob[0] )) {
			if (!mob.reset()) {
				mobs.remove( mob );
			}
		}
		//与 create() 对齐：刷怪与本层落位都放在楼层流内，不消耗全局随机。
		//createMobs/placeMobs 会自行清空并重填 mobsToPlace，这里只需在落位后释放 mobsCreating。
		try (Rng.Scope lv = Rng.levelStream(levelDepth, branch)) {
			mobsCreating.clear();
			createMobs();
			placeMobs();
			//预生成列表只在声明相位有意义，落位完成后即释放，避免重刷后残留
			mobsCreating.clear();
		}
	}

	public void playLevelMusic(){
		//do nothing by default
	}

    private final static String FLAME   = "FLAME_B";
	@Override
	public void restoreFromBundle( Bundle bundle ) {
        FirstSave =bundle.getBoolean(FIRSTSAVE);
        prevent = bundle.getBoolean(PREVENT);
		levelDepth=bundle.getInt(LEVEL_DEPTH);
		branch    =bundle.contains(BRANCH) ? bundle.getInt(BRANCH) : bundle.getInt(LEVEL_ID)/1000;
		version   =bundle.getInt(VERSION);
		
		//saves from before v0.9.2b are not supported
		if (version < GirlsFrontlinePixelDungeon.v0_9_2b){
			throw new RuntimeException("old save");
		}

		setSize( bundle.getInt(WIDTH), bundle.getInt(HEIGHT));
		
		mobs = new HashSet<>();
		heaps = new SparseArray<>();
		//预生成暂存列表不入档，但读档后补生成商店等内容时仍会使用
		heapsCreating = new ArrayList<>();
		mobsCreating = new ArrayList<>();
		blobs = new HashMap<>();
		plants = new SparseArray<>();
		traps = new SparseArray<>();
		triggers = new SparseArray<>();
		customTiles = new HashSet<>();
		customWalls = new HashSet<>();
		customTerrain = new HashSet<>();
		
		map		= bundle.getIntArray( MAP );

		if (bundle.contains( ONE_WAY )) {
			oneWay = bundle.getIntArray( ONE_WAY );
		}

		visited	= bundle.getBooleanArray( VISITED );
		mapped	= bundle.getBooleanArray( MAPPED );
		
		entrance	= bundle.getInt( ENTRANCE );
		exit		= bundle.getInt( EXIT );

		locked      = bundle.getBoolean( LOCKED );


		Collection<Bundlable> collection = bundle.getCollection( HEAPS );
		for (Bundlable h : collection) {
			Heap heap = (Heap)h;
			if (!heap.isEmpty())
				heaps.put( heap.pos, heap );
		}
		
		collection = bundle.getCollection( PLANTS );
		for (Bundlable p : collection) {
			Plant plant = (Plant)p;
			plants.put( plant.pos, plant );
		}

		collection = bundle.getCollection( TRAPS );
		for (Bundlable p : collection) {
			Trap trap = (Trap)p;
			traps.put( trap.pos, trap );
		}

		collection = bundle.getCollection( TRIGGERS );
		for (Bundlable p : collection) {
			Trigger trigger = (Trigger)p;
			triggers.put( trigger.pos, trigger );
		}

		collection = bundle.getCollection( CUSTOM_TILES );
		for (Bundlable p : collection) {
			CustomTilemap vis = (CustomTilemap)p;
			customTiles.add(vis);
		}

		collection = bundle.getCollection( CUSTOM_WALLS );
		for (Bundlable p : collection) {
			CustomTilemap vis = (CustomTilemap)p;
			customWalls.add(vis);
		}

		// 4.0 架构补丁：地形层自定义贴图（旧档无此键时为空）
		if (bundle.contains( CUSTOM_TERRAIN )) {
			collection = bundle.getCollection( CUSTOM_TERRAIN );
			for (Bundlable p : collection) {
				CustomTilemap vis = (CustomTilemap)p;
				customTerrain.add(vis);
			}
		}
		
		collection = bundle.getCollection( MOBS );
		for (Bundlable m : collection) {
			Mob mob = (Mob)m;
			if (mob != null) {
				mobs.add( mob );
			}
		}
		
		collection = bundle.getCollection( BLOBS );
		for (Bundlable b : collection) {
			Blob blob = (Blob)b;
			blobs.put( blob.getClass(), blob );
		}

		feeling = bundle.getEnum( FEELING, Feeling.class );
		if (feeling == Feeling.DARK) {
			if (DayNightMode.isEnabled()) {
				//昼夜模式不再保留黑暗层，读档时也将其取消
				feeling = Feeling.NONE;
			} else {
				viewDistance = Math.round(viewDistance/2f);
			}
		}

		if (bundle.contains( "mobs_to_spawn" )) {
			for (Class<? extends Mob> mob : bundle.getClassArray("mobs_to_spawn")) {
				if (mob != null) mobsToSpawn.add(mob);
			}
		}

		if (bundle.contains( "respawner" )){
			respawner = (Respawner) bundle.get("respawner");
		}

		buildFlagMaps();
        if (bundle.contains(FLAME)){
            flammableB = bundle.getBooleanArray(FLAME);
        }else {
            flammableB = new boolean[length()];
        }
        if (bundle.contains(SHARED_VISION)){
            sharedVision = bundle.getBooleanArray(SHARED_VISION);
        }else {
            sharedVision = new boolean[length()];
        }
		cleanWalls();
	}
	
	@Override
	public void storeInBundle( Bundle bundle ) {
		bundle.put(LEVEL_DEPTH,levelDepth);
		bundle.put(BRANCH,branch);
		bundle.put(VERSION, Game.versionCode );
		bundle.put(WIDTH, width );
		bundle.put(HEIGHT, height );
		bundle.put(MAP, map );
		if (oneWay != null) {
			bundle.put(ONE_WAY, oneWay );
		}
		bundle.put(VISITED, visited );
		bundle.put(MAPPED, mapped );
		bundle.put(ENTRANCE, entrance );
		bundle.put(EXIT, exit );
		bundle.put(LOCKED, locked );
		bundle.put(HEAPS, heaps.valueList() );
		bundle.put(PLANTS, plants.valueList() );
		bundle.put(TRAPS, traps.valueList() );
		bundle.put(TRIGGERS, triggers.valueList() );
		bundle.put(CUSTOM_TILES, customTiles );
		bundle.put(CUSTOM_WALLS, customWalls );
		// 4.0 架构补丁：地形层自定义贴图存档
		bundle.put(CUSTOM_TERRAIN, customTerrain );
		bundle.put(MOBS, mobs );
		bundle.put(BLOBS, blobs.values() );
		bundle.put(FEELING, feeling );
		bundle.put("mobs_to_spawn", mobsToSpawn.toArray(new Class[0]));
		bundle.put("respawner", respawner );
        bundle.put(FIRSTSAVE, FirstSave);
        bundle.put(FLAME, flammableB);
        bundle.put(SHARED_VISION, sharedVision);
        bundle.put(PREVENT, prevent);
	}
	
	public int tunnelTile() {
		return feeling == Feeling.CHASM ? Terrain.EMPTY_SP : Terrain.EMPTY;
	}

	public int width() {
		return width;
	}

	public int height() {
		return height;
	}

	public int length() {
		return length;
	}
	
	abstract public String tilesTex();
	
	abstract public String waterTex();
	
	abstract protected boolean build();
	
	private ArrayList<Class<?extends Mob>> mobsToSpawn = new ArrayList<>();
	
	public Mob createMob() {
		if (mobsToSpawn == null || mobsToSpawn.isEmpty()) {
			mobsToSpawn = Bestiary.getMobRotation(Dungeon.depth());
		}

		Mob m = Reflection.newInstance(mobsToSpawn.remove(0));
        if(Dungeon.isXMAS() && Random.Int(100)<8&&Dungeon.depth()<=5)
            m = Reflection.newInstance(RatXMAS.class);
        //打开圣诞开关，满足概率，并且楼层是5层以内，直接替换成RatXMAS
		if (Dungeon.isChallenged(Challenges.CHAMPION_ENEMIES))
			ChampionEnemy.rollForChampion(m);
		return m;
	}
    public ArrayList<Heap> heapsCreating;
    public ArrayList<Mob> mobsCreating;

	//房间实例化（不布局）：查种模式同样执行，保证房间内容可前置生成
	protected void createRooms(){}

	//房间内容前置生成：只创建物品/怪物实例，不决定坐标
	protected void createRoomContents(){}

	//绘制重试时清理本次绘制产物（预生成列表 heapsCreating/mobsCreating 不动）
	protected void resetBuiltState(){
		if (heaps != null) heaps.clear();
		if (mobs != null) mobs.clear();
		if (blobs != null) blobs.clear();
		if (plants != null) plants.clear();
		if (traps != null) traps.clear();
		if (triggers != null) triggers.clear();
		if (triggeredPlant != null) triggeredPlant.clear();
		if (customTiles != null) customTiles.clear();
		if (customWalls != null) customWalls.clear();
		if (customTerrain != null) customTerrain.clear();
	}

	//查种模式：把预生成内容整理成查种器可直接读取的形式
	protected void materializeForSearch(){}

	abstract protected void createMobs();
	protected void placeMobs(){}
	abstract protected void createItems();
	protected void placeItems(){}

	//构造一个尚未落位的堆（供预生成阶段使用）
	public Heap createHeap(Item item, Heap.Type type, Heap.Room room){
		if (Challenges.isItemBlocked(item)){
			item = Challenges.Instance(item);
		}
		Heap heap = new Heap();
		if (item != null) heap.drop(item);
		heap.type = type;
		heap.room = room;
		return heap;
	}

	//把预生成的堆登记到查种可见列表
	public void addHeapToCreate(Heap heap){
		if (heap != null) heapsCreating.add(heap);
	}

	//把预生成的怪物登记到查种可见列表
	public void addMobToCreate(Mob mob){
		if (mob != null) mobsCreating.add(mob);
	}

	//按房间取用预生成内容：默认无房间级预生成，RegularLevel 以两张房间表覆盖。
	//房间 paint 阶段用这两个接口从表里取本房间的那一份进行落位。
	public ArrayList<Heap> createdHeaps(Room room){
		return new ArrayList<>();
	}

	public ArrayList<Mob> createdMobs(Room room){
		return new ArrayList<>();
	}

	//落位一个预生成的堆：cell 处无堆时放入，有堆时合并物品
	public Heap placeCreatedHeap(Heap heap, int cell) {
		if (heap == null || cell < 0) return null;

		Heap existing = heaps.get(cell);
		if (existing == null){
			heap.pos = cell;
			heap.seen = Dungeon.level == this && heroFOV != null && heroFOV[cell];
			heaps.put(cell, heap);
			GameScene.add(heap);
			return heap;
		} else {
			for (Item item : heap.items.toArray(new Item[0])){
				existing.drop(item);
			}
			return existing;
		}
	}

	public void seal(){
		if (!locked) {
			locked = true;
			Buff.affect(Dungeon.hero(), LockedFloor.class);
		}
	}

	public void unseal(){
		if (locked) {
            prevent = false;
			locked = false;
			if (Dungeon.hero().buff(LockedFloor.class) != null){
				Dungeon.hero().buff(LockedFloor.class).detach();
			}
		}
	}

	public ArrayList<Item> getItemsToPreserveFromSealedResurrect(){
		ArrayList<Item> items = new ArrayList<>();
		for (Heap h : heaps.valueList()){
			if (h.type == Heap.Type.HEAP) items.addAll(h.items);
		}
		for (Mob m : mobs){
			for (PinCushion b : m.buffs(PinCushion.class)){
				items.addAll(b.getStuckItems());
			}
		}
		for (HeavyBoomerang.CircleBack b : Dungeon.hero().buffs(HeavyBoomerang.CircleBack.class)){
			if (b.activeLevelID() == Dungeon.curFloorCode()) items.add(b.cancel());
		}
		return items;
	}

	public Group addVisuals() {
		if (visuals == null || visuals.parent == null){
			visuals = new Group();
		} else {
			visuals.clear();
			visuals.camera = null;
		}
		for (int i=0; i < length(); i++) {
			if (pit[i]) {
				visuals.add( new WindParticle.Wind( i ) );
				if (i >= width() && water[i-width()]) {
					visuals.add( new FlowParticle.Flow( i - width() ) );
				}
			}
		}
		return visuals;
	}

	//供特殊关卡在墙体/家具层之上添加常驻的世界坐标视觉（例如可交互物块的提示文字）
	public void addAboveWallVisuals( Group group ){
	}
	
	public int mobLimit() {
		return 0;
	}

	public int mobCount(){
		int count = 0;
		for (Mob mob : Dungeon.level.mobs.toArray(new Mob[0])){
			if (mob.alignment == Char.Alignment.ENEMY && !mob.properties().contains(Char.Property.MINIBOSS)) {
				count += mob.spawningWeight();
			}
		}
		return count;
	}

	public Mob findMob( int pos ){
		for (Mob mob : mobs){
			if (mob.pos == pos){
				return mob;
			}
		}
		return null;
	}

	private Respawner respawner;

	public Actor addRespawner() {
		if (respawner == null){
			respawner = new Respawner();
			Actor.addDelayed(respawner, respawnCooldown());
		} else {
			Actor.add(respawner);
		}
		return respawner;
	}

	public static class Respawner extends Actor {
		{
			actPriority = BUFF_PRIO; //as if it were a buff.
		}

		@Override
		protected boolean act() {
            //此处是循环刷怪

			if (Dungeon.level.mobCount() < Dungeon.level.mobLimit()) {

				if (Dungeon.level.spawnMob(12)){
					spend(Dungeon.level.respawnCooldown());
				} else {
					//try again in 1 turn
					spend(TICK);
				}

			} else {
				spend(Dungeon.level.respawnCooldown());
			}

			return true;
		}
	}

	public float respawnCooldown(){
		//维度日晷饰品：根据现实时间调整刷怪间隔（实现见 DimensionalSundial）
		float sundialMulti = DimensionalSundial.spawnMultiplierAtCurrentTime();
		if (Statistics.amuletObtained){
			return TIME_TO_RESPAWN/2f * sundialMulti;
		} else if (Dungeon.level.feeling == Feeling.DARK){
			return 2*TIME_TO_RESPAWN/3f * sundialMulti;
		} else {
			return TIME_TO_RESPAWN * sundialMulti;
		}
	}

	public boolean spawnMob(int disLimit){
        //此处是循环刷怪所用到的生成怪物
		PathFinder.buildDistanceMap(Dungeon.hero().pos, BArray.or(Dungeon.level.passable, Dungeon.level.avoid, null));

		Mob mob = Dungeon.level.createMob();
        if(mob.state!=mob.PASSIVE){
            mob.state = mob.WANDERING;
            //从默认警戒/进攻改为，当初始行动逻辑不为中立/被动时，再赋予警戒/进攻
        }
		mob.pos = Dungeon.level.randomRespawnCell( mob );
		if (Dungeon.hero().isAlive() && mob.pos != -1 && PathFinder.distance()[mob.pos] >= disLimit) {
			GameScene.add( mob );
			if (Statistics.amuletObtained) {
				mob.beckon( Dungeon.hero().pos );
			}
			if (!mob.buffs(ChampionEnemy.class).isEmpty()){
				GLog.w(Messages.get(ChampionEnemy.class, "warn"));
			}
			return true;
		} else {
			return false;
		}
	}
	
	public int randomRespawnCell( Char ch ) {
		int cell;
		do {
			cell = Random.Int( length() );
		} while ((Dungeon.level == this && heroFOV[cell])
				|| !passable[cell]
				|| (Char.hasProp(ch, Char.Property.LARGE) && !openSpace[cell])
				|| Actor.findChar( cell ) != null);
		return cell;
	}
	
	public int randomDestination( Char ch ) {
		for (int i = 0; i < 1_000_000; i++){
			int cell = Random.Int( length() );
			if (!passable[cell]
					|| (Char.hasProp(ch, Char.Property.LARGE) && !openSpace[cell]))
				continue;
			return cell;
		}
		return ch.pos;
	}
	
	public void addItemToSpawn( Item item ) {
		if (item != null) {
			itemsToSpawn.add( item );
		}
	}

	public Item findPrizeItem(){ return findPrizeItem(null); }

	public Item findPrizeItem(Class<?extends Item> match){
		if (itemsToSpawn.size() == 0)
			return null;

		if (match == null){
			//if we have a trinket catalyst, always return that first
			for (Item item : itemsToSpawn){
				if (item instanceof TrinketCatalyst){
					itemsToSpawn.remove(item);
					return item;
				}
			}

			Item item = Random.element(itemsToSpawn);
			itemsToSpawn.remove(item);
			return item;
		}

		for (Item item : itemsToSpawn){
			if (match.isInstance(item)){
				itemsToSpawn.remove( item );
				return item;
			}
		}

		return null;
	}

	public void buildFlagMaps() {
		
		for (int i=0; i < length(); i++) {
			int flags = Terrain.flags[map[i]];
			passable[i]		= (flags & Terrain.PASSABLE) != 0;
			losBlocking[i]	= (flags & Terrain.LOS_BLOCKING) != 0;
			flammable[i]		= (flags & Terrain.FLAMABLE) != 0;
			secret[i]		= (flags & Terrain.SECRET) != 0;
			solid[i]		= (flags & Terrain.SOLID) != 0;
			avoid[i]		= (flags & Terrain.AVOID) != 0;
			water[i]		= (flags & Terrain.LIQUID) != 0;
			pit[i]			= (flags & Terrain.PIT) != 0;
            breakable[i]	= (flags & Terrain.BREAKABLE) != 0;
            special[i]   	= (flags & Terrain.SPECIAL) != 0;
		}

		for (Blob b : blobs.values()){
			b.onBuildFlagMaps(this);
		}
		
		int lastRow = length() - width();
		for (int i=0; i < width(); i++) {
			passable[i] = avoid[i] = false;
			losBlocking[i] = solid[i] = true;
			passable[lastRow + i] = avoid[lastRow + i] = false;
			losBlocking[lastRow + i] = solid[lastRow + i] = true;
		}
		for (int i=width(); i < lastRow; i += width()) {
			passable[i] = avoid[i] = false;
			losBlocking[i] = solid[i] = true;
			passable[i + width()-1] = avoid[i + width()-1] = false;
			losBlocking[i + width()-1] = solid[i + width()-1] = true;
		}

		//an open space is large enough to fit large mobs. A space is open when it is not solid
		// and there is an open corner with both adjacent cells opens
		for (int i=0; i < length(); i++) {
			if (solid[i]){
				openSpace[i] = false;
			} else {
				for (int j = 1; j < PathFinder.CIRCLE8().length; j += 2){
					if (solid[i+PathFinder.CIRCLE8()[j]]) {
						openSpace[i] = false;
					} else if (!solid[i+PathFinder.CIRCLE8()[(j+1)%8]]
							&& !solid[i+PathFinder.CIRCLE8()[(j+2)%8]]){
						openSpace[i] = true;
						break;
					}
				}
			}
		}

	}

	public void destroy( int pos ) {
		//if raw tile type is flammable or empty
        if (flammableB[pos] && !flammable[pos]){
            flammableB[pos] = false;
            if (Random.Int(8) == 0) {
                set(pos, Terrain.EMBERS);
                GameScene.updateMap(pos);
                Dungeon.observe();
            }
        }
        else {
            int terr = map[pos];
            if (terr == Terrain.EMPTY || terr == Terrain.EMPTY_DECO
                    || (Terrain.flags[map[pos]] & Terrain.FLAMABLE) != 0) {
                set(pos, Terrain.EMBERS);
            }
        }
		Blob web = blobs.get(Web.class);
		if (web != null){
			web.clear(pos);
		}
	}

	public void cleanWalls() {
		if (discoverable == null || discoverable.length != length) {
			discoverable = new boolean[length()];
		}

		for (int i=0; i < length(); i++) {
			
			boolean d = false;
			
			for (int j=0; j < PathFinder.NEIGHBOURS9().length; j++) {
				int n = i + PathFinder.NEIGHBOURS9()[j];
				if (n >= 0 && n < length() && map[n] != Terrain.WALL && map[n] != Terrain.WALL_DECO) {
					d = true;
					break;
				}
			}
			
			discoverable[i] = d;
		}
	}

	public void cleanWalls(int cell){
		for (int i=0; i < PathFinder.NEIGHBOURS9().length; i++) {
			int cellAndAround=cell+PathFinder.NEIGHBOURS9()[i];

			boolean d = false;
			for (int j=0; j < PathFinder.NEIGHBOURS9().length; j++) {
				int n = cellAndAround + PathFinder.NEIGHBOURS9()[j];
				if (n >= 0 && n < length && map[n] != Terrain.WALL && map[n] != Terrain.WALL_DECO) {
					d = true;
					break;
				}
			}
			
			discoverable[cellAndAround]=d;
		}
	}
	
	public static void set( int cell, int terrain ){
		set( cell, terrain, Dungeon.level );
	}
	
	public static void set( int cell, int terrain, Level level ) {
		Painter.set( level, cell, terrain );

        if (terrain != Terrain.TRAP && terrain != Terrain.SECRET_TRAP
                && terrain != Terrain.INACTIVE_TRAP && terrain != Terrain.TRAP_GRASS){
			level.traps.remove( cell );
		}

		int flags = Terrain.flags[terrain];
		level.passable[cell]		= (flags & Terrain.PASSABLE) != 0;
		level.losBlocking[cell]	    = (flags & Terrain.LOS_BLOCKING) != 0;
		level.flammable[cell]		= (flags & Terrain.FLAMABLE) != 0;
		level.secret[cell]		    = (flags & Terrain.SECRET) != 0;
		level.solid[cell]			= (flags & Terrain.SOLID) != 0;
		level.avoid[cell]			= (flags & Terrain.AVOID) != 0;
		level.pit[cell]			    = (flags & Terrain.PIT) != 0;
		level.water[cell]			= terrain == Terrain.WATER;
        level.breakable[cell]		= (flags & Terrain.BREAKABLE) != 0;
        level.special[cell]		    = (flags & Terrain.SPECIAL) != 0;

		//地形变为不可通行时清理该格的单向位，避免残留过期数据
		if (!level.passable[cell] && level.oneWay != null && level.oneWay.length == level.length()){
			level.oneWay[cell] = 0;
		}

		for (int i : PathFinder.NEIGHBOURS9()){
			i = cell + i;
			//边界格的邻居可能越界，先做 insideMap 检查，避免越界访问 solid
			if (level.insideMap(i)) {
				if (level.solid[i]){
					level.openSpace[i] = false;
				} else {
					for (int j = 1; j < PathFinder.CIRCLE8().length; j += 2){
						if (level.solid[i+PathFinder.CIRCLE8()[j]]) {
							level.openSpace[i] = false;
						} else if (!level.solid[i+PathFinder.CIRCLE8()[(j+1)%8]]
								&& !level.solid[i+PathFinder.CIRCLE8()[(j+2)%8]]){
							level.openSpace[i] = true;
							break;
						}
					}
				}
			}
		}
	}
	
	public Heap drop( Item item, int cell ) {
		if (Challenges.isItemBlocked(item)){
			item = Challenges.Instance(item);
		}
		if (item == null){

			//create a dummy heap, give it a dummy sprite, don't add it to the game, and return it.
			//effectively nullifies whatever the logic calling this wants to do, including dropping items.
			Heap heap = new Heap();
			ItemSprite sprite = heap.sprite = new ItemSprite();
			sprite.link(heap);
			return heap;

		}
		
		Heap heap = heaps.get( cell );
		if (heap == null) {
			
			heap = new Heap();
			heap.seen = Dungeon.level == this && heroFOV[cell];
			heap.pos = cell;
			heap.drop(item);
			if (map[cell] == Terrain.CHASM || (Dungeon.level != null && pit[cell])) {
				Dungeon.dropToChasm( item );
				GameScene.discard( heap );
			} else {
				heaps.put( cell, heap );
				GameScene.add( heap );
			}
			
		} else if (heap.type == Heap.Type.LOCKED_CHEST || heap.type == Heap.Type.CRYSTAL_CHEST) {
			
			int n;
			do {
				n = cell + PathFinder.NEIGHBOURS8()[Random.Int( 8 )];
			} while (!passable[n] && !avoid[n]);
			return drop( item, n );
			
		} else {
			heap.drop(item);
		}
		
		if (Dungeon.level != null && GirlsFrontlinePixelDungeon.scene() instanceof GameScene) {
			pressCell( cell );
		}

		//自动鉴定：落点已在英雄视野内，视为立即看见（被扔进深渊的堆不在 heaps 中，跳过）
		if (Dungeon.level == this && heaps.get(cell) == heap && heroFOV[cell]) {
			AutoIdentify.onSeen(heap.peek());
		}

		return heap;
	}
	
	public void placeTrigger(Trigger trigger){
		triggers.put(trigger.pos,trigger);
	}

	public void removeTrigger(Trigger trigger){
		triggers.remove(trigger.pos);
	}
	private void addTriggerPlant(int pos, Plant plant){
		if (!(plant instanceof BlandfruitBush) && !(plant instanceof WandOfRegrowth.Seedpod))
			return;

		if (creating) {
			if (triggeredPlant.containsKey(pos))
				triggeredPlant.get(pos).add(plant);
			else
				triggeredPlant.put(pos, new ArrayList<>(Arrays.asList(plant)));
			return;
		}

		plant.activate(pos);
	}
	public void throwCenter(Item item, int pos) {
		ItemSprite sprite = drop(item, pos).sprite;
		if (sprite != null)
			sprite.drop(pos);
	}
	public void throwCenter(ArrayList<Item> items, int pos){
		for (Item item : items)
			throwCenter(item, pos);
	}
	public void throwPath(ArrayList<Item> items, int pos){
		ArrayList<Integer> dropPlace = new ArrayList<>();

		for (int c : PathFinder.NEIGHBOURS9())
			if (passable[c + pos])
				dropPlace.add(c + pos);

		if (dropPlace.isEmpty())
			dropPlace.add(pos);

		ArrayList<Integer> dropAvoidItem = new ArrayList<>(dropPlace);
		for (Item item : items) {
			ItemSprite sprite;
			if (!dropAvoidItem.isEmpty())
				sprite = drop(item, dropAvoidItem.remove(Random.Int(dropAvoidItem.size()))).sprite;
			else
				sprite = drop(item, dropPlace.get(Random.Int(dropPlace.size()))).sprite;
			if (sprite != null)
				sprite.drop(pos);
		}
	}

	public Plant plant( Plant.Seed seed, int pos ) {
		
		if (Dungeon.isChallenged(Challenges.NO_HERBALISM)){
			addTriggerPlant(pos, seed.plant());
			return null;
		}

		Plant plant = plants.get( pos );
		if (plant != null) {
			plant.wither();
		}

		if (map[pos] == Terrain.HIGH_GRASS ||
				map[pos] == Terrain.FURROWED_GRASS ||
				map[pos] == Terrain.EMPTY ||
				map[pos] == Terrain.EMBERS ||
				map[pos] == Terrain.EMPTY_DECO) {
			set(pos, Terrain.GRASS, this);
			GameScene.updateMap(pos);
		}
		
		plant = seed.couch( pos, this );
		plants.put( pos, plant );
		
		GameScene.plantSeed( pos );

		for (Char ch : Actor.chars()){
			if (ch instanceof WandOfRegrowth.Lotus
					&& ((WandOfRegrowth.Lotus) ch).inRange(pos)
					&& Actor.findChar(pos) != null){
				plant.trigger();
				return null;
			}
		}
		
		return plant;
	}
	
	public void uproot( int pos ) {
		plants.remove(pos);
		GameScene.updateMap( pos );
	}

	public Trap setTrap( Trap trap, int pos ){
		Trap existingTrap = traps.get(pos);
		if (existingTrap != null){
			traps.remove( pos );
		}
		trap.set( pos );
		traps.put( pos, trap );
		GameScene.updateMap( pos );
		return trap;
	}

	public void disarmTrap( int pos ) {
		set(pos, Terrain.INACTIVE_TRAP);
		GameScene.updateMap(pos);
	}

	public void discover( int cell ) {
		set( cell, Terrain.discover( map[cell] ) );
		Trap trap = traps.get( cell );
		if (trap != null)
			trap.reveal();
		GameScene.updateMap( cell );
	}

	public boolean setCellToWater( boolean includeTraps, int cell ){
		Point p = cellToPoint(cell);

		//if a custom tilemap is over that cell, don't put water there
		for (CustomTilemap cust : customTiles){
			Point custPoint = new Point(p);
			custPoint.x -= cust.tileX;
			custPoint.y -= cust.tileY;
			if (custPoint.x >= 0 && custPoint.y >= 0
					&& custPoint.x < cust.tileW && custPoint.y < cust.tileH){
				if (cust.image(custPoint.x, custPoint.y) != null){
					return false;
				}
			}
		}

		int terr = map[cell];
		if (terr == Terrain.EMPTY || terr == Terrain.GRASS ||
				terr == Terrain.EMBERS || terr == Terrain.EMPTY_SP ||
				terr == Terrain.HIGH_GRASS || terr == Terrain.FURROWED_GRASS
				|| terr == Terrain.EMPTY_DECO){
			set(cell, Terrain.WATER);
			GameScene.updateMap(cell);
			return true;
		} else if (includeTraps && (terr == Terrain.SECRET_TRAP ||
				terr == Terrain.TRAP || terr == Terrain.INACTIVE_TRAP ||terr == Terrain.TRAP_GRASS )){
			set(cell, Terrain.WATER);
			Dungeon.level.traps.remove(cell);
			GameScene.updateMap(cell);
			return true;
		}

		return false;
	}
	
	public int fallCell( boolean fallIntoPit ) {
		int result;
		do {
			result = randomRespawnCell( null );
		} while (traps.get(result) != null
				|| findMob(result) != null);
		return result;
	}
	
	public void occupyCell( Char ch ){
		Trigger trigger=triggers.get(ch.pos);
		if(null!=trigger && trigger.canBePressed()){trigger.activate(ch);}

		if (!ch.isImmune(Web.class) && Blob.volumeAt(ch.pos, Web.class) > 0){
			blobs.get(Web.class).clear(ch.pos);
			Web.affectChar( ch );
		}

		if (!ch.flying){

			// 女猎（隼）恢复步伐：踩草地变高草/垄草（实现见 HuntressTalent）
			if (ch == Dungeon.hero()){
				HuntressTalent.onGrassTrampled(Dungeon.hero(), ch.pos);
			}

			if (pit[ch.pos]){
				if (ch == Dungeon.hero()) {
					Chasm.heroFall(ch.pos);
				} else if (ch instanceof Mob) {
					Chasm.mobFall( (Mob)ch );
				}
				return;
			}
			
			//characters which are not the hero or a sheep 'soft' press cells
			pressCell( ch.pos, ch instanceof Hero || ch instanceof Sheep);
		} else {
			if (map[ch.pos] == Terrain.DOOR){
				Door.enter( ch.pos );
			}
		}
	}
	
	//public method for forcing the hard press of a cell. e.g. when an item lands on it
	public void pressCell( int cell ){
		pressCell( cell, true );
	}
	
	//a 'soft' press ignores hidden traps
	//a 'hard' press triggers all things
	private void pressCell( int cell, boolean hard ) {

		Trap trap = null;
		
		switch (map[cell]) {
		
		case Terrain.SECRET_TRAP:
			if (hard) {
				trap = traps.get( cell );
				GLog.i(Messages.get(Level.class, "hidden_trap", trap.name()));
			}
			break;
			
		case Terrain.TRAP: case Terrain.TRAP_GRASS:
			trap = traps.get( cell );
			break;
			
		case Terrain.HIGH_GRASS:
		case Terrain.FURROWED_GRASS:
			HighGrass.trample( this, cell);
			break;
			
		case Terrain.WELL:
			WellWater.affectCell( cell );
			break;
			
		case Terrain.DOOR:
			Door.enter( cell );
			break;
		}

		if (trap != null) {
			
			TimekeepersHourglass.timeFreeze timeFreeze =
					Dungeon.hero().buff(TimekeepersHourglass.timeFreeze.class);
			
			Swiftthistle.TimeBubble bubble =
					Dungeon.hero().buff(Swiftthistle.TimeBubble.class);
			
			if (bubble != null){
				
				Sample.INSTANCE.play(Assets.Sounds.TRAP);
				
				discover(cell);
				
				bubble.setDelayedPress(cell);
				
			} else if (timeFreeze != null){
				
				Sample.INSTANCE.play(Assets.Sounds.TRAP);
				
				discover(cell);
				
				timeFreeze.setDelayedPress(cell);
				
			} else {

				if (Dungeon.hero().pos == cell) {
					Dungeon.hero().interrupt();
				}

				trap.trigger();

			}
		}
		
		Plant plant = plants.get( cell );
		if (plant != null) {
			plant.trigger();
		}

		if (hard && Blob.volumeAt(cell, Web.class) > 0){
			blobs.get(Web.class).clear(cell);
		}
	}

	private static boolean[] heroMindFov;

	private static boolean[] modifiableBlocking;

	public void updateFieldOfView( Char c, boolean[] fieldOfView ) {

		int cx = c.pos % width();
		int cy = c.pos / width();
		
		boolean sighted = c.buff( Blindness.class ) == null && c.buff( Shadows.class ) == null
						&& c.buff( TimekeepersHourglass.timeStasis.class ) == null && c.isAlive();
		if (sighted) {
			boolean[] blocking;

			if (modifiableBlocking == null || modifiableBlocking.length != Dungeon.level.losBlocking.length){
				modifiableBlocking = new boolean[Dungeon.level.losBlocking.length];
			}
			
			if ((c instanceof Hero && ((Hero) c).subClass == HeroSubClass.WARDEN)
				|| c instanceof YogFist.SoiledFist
				|| (c.buff(SuperAiFlight.class) != null && ((SuperAiFlight)c.buff(SuperAiFlight.class)).isActive())) {
				System.arraycopy(Dungeon.level.losBlocking, 0, modifiableBlocking, 0, modifiableBlocking.length);
				blocking = modifiableBlocking;
				for (int i = 0; i < blocking.length; i++){
					if (blocking[i] && (Dungeon.level.map[i] == Terrain.HIGH_GRASS || Dungeon.level.map[i] == Terrain.FURROWED_GRASS)){
						blocking[i] = false;
					}
				}
			} else if (c.alignment != Char.Alignment.ALLY
					&& Dungeon.level.blobs.containsKey(SmokeScreen.class)
					&& Dungeon.level.blobs.get(SmokeScreen.class).volume > 0) {
				System.arraycopy(Dungeon.level.losBlocking, 0, modifiableBlocking, 0, modifiableBlocking.length);
				blocking = modifiableBlocking;
				Blob s = Dungeon.level.blobs.get(SmokeScreen.class);
				for (int i = 0; i < blocking.length; i++){
					if (!blocking[i] && s.cur[i] > 0){
						blocking[i] = true;
					}
				}
			} else {
				blocking = Dungeon.level.losBlocking;
			}
			
			int viewDist = c.viewDistance;
			if (c instanceof Hero){
				// 节日蛋糕buff：击杀boss前视野+1格
				FestivalCakeBuff cake = c.buff(FestivalCakeBuff.class);
				if (cake != null && cake.isVisionActive())
					viewDist += FestivalCakeBuff.VISION_BONUS;
				// 56-1式天赋：夜战精英（旧版）黑暗中视野+1（实现见 Type561Talent）
				viewDist += Type561Talent.viewDistanceBonus((Hero) c);
				// 女猎（隼）远视视野乘数（实现见 HuntressTalent）
				viewDist *= HuntressTalent.farsightMultiplier((Hero) c);
				// HK416天赋：2.5x ACOG镜视野加成
				viewDist += HK416Talent.acogVisionBonus((Hero) c);
				//蜥蜴之眼饰品：视野范围缩减（实现见 EyeOfNewt）
				viewDist = Math.round(viewDist * EyeOfNewt.visionRangeMultiplier());
			}
			
			ShadowCaster.castShadow( cx, cy, fieldOfView, blocking, viewDist );
		}
		else
			BArray.setFalse(fieldOfView);
		
		int sense = 1;
		//Currently only the hero can get mind vision
		if (c.isAlive() && c == Dungeon.hero()) {
			for (MindVision b : c.buffs( MindVision.class ))
				sense = Math.max( b.distance, sense );

			if (c.buff(MagicalSight.class) != null)
				sense = Math.max( MagicalSight.DISTANCE, sense );
		}
		
		//uses rounding
		if (!sighted || sense > 1) {
			
			int[][] rounding = ShadowCaster.rounding;
			
			int left, right;
			int pos;
			for (int y = Math.max(0, cy - sense); y <= Math.min(height()-1, cy + sense); y++) {
				if (rounding[sense][Math.abs(cy - y)] < Math.abs(cy - y)) {
					left = cx - rounding[sense][Math.abs(cy - y)];
				} else {
					left = sense;
					while (rounding[sense][left] < rounding[sense][Math.abs(cy - y)]){
						left--;
					}
					left = cx - left;
				}
				right = Math.min(width()-1, cx + cx - left);
				left = Math.max(0, left);
				pos = left + y * width();
				System.arraycopy(discoverable, pos, fieldOfView, pos, right - left + 1);
			}
		}

		// 女猎（隼）灵鹰：鹰眼+3时灵鹰额外揭示周围敌人（实现见 HuntressTalent）
		int hawkRange = HuntressTalent.hawkMindRange(Dungeon.hero());
		if (c instanceof SpiritHawk.HawkAlly && hawkRange > 0){
			int range = hawkRange;
			for (Mob mob : mobs) {
				int p = mob.pos;
				if (!fieldOfView[p] && distance(c.pos, p) <= range) {
					for (int i : PathFinder.NEIGHBOURS9()) {
						fieldOfView[mob.pos + i] = true;
					}
				}
			}
		}

		//Currently only the hero can get mind vision or awareness
		if (c.isAlive() && c == Dungeon.hero()) {

			if (heroMindFov == null || heroMindFov.length != length()){
				heroMindFov = new boolean[length];
			} else {
				BArray.setFalse(heroMindFov);
			}

			Dungeon.hero().mindVisionEnemies.clear();
			if (c.buff( MindVision.class ) != null) {
				for (Mob mob : mobs) {
					for (int i : PathFinder.NEIGHBOURS9()) {
						heroMindFov[mob.pos + i] = true;
					}
				}
			} else {
				Hero h = (Hero) c;
				// 女猎（隼）强化感官：心灵视野范围（实现见 HuntressTalent）
				//蜥蜴之眼饰品：心灵视野范围（实现见 EyeOfNewt）
				int range = Math.max(HuntressTalent.heightenedSensesRange(h), EyeOfNewt.mindVisionRange());
				if (range > 0) for (Mob mob : mobs) {
					int p = mob.pos;
					if (!fieldOfView[p] && distance(c.pos, p) <= range) {
						for (int i : PathFinder.NEIGHBOURS9()) {
							heroMindFov[mob.pos + i] = true;
						}
					}
				}
			}
			
			if (c.buff( Awareness.class ) != null) {
				for (Heap heap : heaps.valueList()) {
					int p = heap.pos;
					for (int i : PathFinder.NEIGHBOURS9()) heroMindFov[p+i] = true;
				}
			}

			for (TalismanOfForesight.CharAwareness a : c.buffs(TalismanOfForesight.CharAwareness.class)){
				Char ch = (Char) Actor.findById(a.charID);
				if (ch == null || !ch.isAlive()) {
					continue;
				}
				int p = ch.pos;
				for (int i : PathFinder.NEIGHBOURS9()) heroMindFov[p+i] = true;
			}

			for (TalismanOfForesight.HeapAwareness h : c.buffs(TalismanOfForesight.HeapAwareness.class)){
				if (Dungeon.depth() != h.depth) continue;
				for (int i : PathFinder.NEIGHBOURS9()) heroMindFov[h.pos+i] = true;
			}

			for (Mob m : mobs){
				if (m instanceof WandOfWarding.Ward
						|| m instanceof WandOfRegrowth.Lotus
						|| m instanceof SpiritHawk.HawkAlly){
					if (m.fieldOfView == null || m.fieldOfView.length != length()){
						m.fieldOfView = new boolean[length()];
						Dungeon.level.updateFieldOfView( m, m.fieldOfView );
					}
					BArray.or(heroMindFov, m.fieldOfView, heroMindFov);
				}
			}

			for (RevealedArea a : c.buffs(RevealedArea.class)){
				if (Dungeon.depth() != a.depth) continue;
				for (int i : PathFinder.NEIGHBOURS9()) heroMindFov[a.pos+i] = true;
			}

			//set mind vision chars
			for (Mob mob : mobs) {
				if (heroMindFov[mob.pos] && !fieldOfView[mob.pos]){
					Dungeon.hero().mindVisionEnemies.add(mob);
				}
			}

            BArray.or(heroMindFov, fieldOfView, fieldOfView);
            BArray.or(sharedVision, fieldOfView, fieldOfView);

		}

		if (c == Dungeon.hero()) {
			for (Heap heap : heaps.valueList())
				if (!heap.seen && fieldOfView[heap.pos]) {
					heap.seen = true;
					//自动鉴定：堆进入视野，记账并激活相关线索
					AutoIdentify.onSeen(heap.peek());
				}
			//自动鉴定：解谜房类楼层线索的房间激活与 poolComplete 锁存
			AutoIdentify.onRoomSeen(this, fieldOfView);
		}

	}
	
	public int distance( int a, int b ) {
		int ax = a % width();
		int ay = a / width();
		int bx = b % width();
		int by = b / width();
		return Math.max( Math.abs( ax - bx ), Math.abs( ay - by ) );
	}

	public boolean adjacent( int a, int b ) {
		return distance( a, b ) == 1;
	}

	//3x3 邻位索引对应的单向位值，位序 NW,N,NE,W,E,SW,S,SE（中心位不使用）
	private static final int[] ONE_WAY_BITS = {1, 2, 4, 8, 0, 16, 32, 64, 128};

	//单向行走校验：from 格是否允许向相邻的 to 格离开。
	//无数据、长度不符或非相邻格时一律放行（非相邻的移动如传送不在此管辖）。
	public boolean canStep( int from, int to ) {
		if (oneWay == null || oneWay.length != length()) return true;
		int dx = (to % width()) - (from % width());
		int dy = (to / width()) - (from / width());
		if (dx < -1 || dx > 1 || dy < -1 || dy > 1 || (dx == 0 && dy == 0)) return true;
		return (oneWay[from] & ONE_WAY_BITS[(dy + 1) * 3 + (dx + 1)]) == 0;
	}

	//确保单向数组已按当前关卡尺寸分配，供调试/生成方写入
	public void ensureOneWay() {
		if (oneWay == null || oneWay.length != length()) {
			oneWay = new int[length()];
		}
	}

	//uses pythagorean theorum for true distance, as if there was no movement grid
	public float trueDistance(int a, int b){
		int ax = a % width();
		int ay = a / width();
		int bx = b % width();
		int by = b / width();
		return (float)Math.sqrt(Math.pow(Math.abs( ax - bx ), 2) + Math.pow(Math.abs( ay - by ), 2));
	}

	//returns true if the input is a valid tile within the level
	public boolean insideMap( int tile ){
				//top and bottom row and beyond
		return !((tile < width || tile >= length - width) ||
				//left and right column
				(tile % width == 0 || tile % width == width-1));
	}

	public Point cellToPoint( int cell ){
		return new Point(cell % width(), cell / width());
	}

	public int pointToCell( Point p ){
		return p.x + p.y*width();
	}
	
	public String tileName( int tile ) {
		
		switch (tile) {
			case Terrain.CHASM:
				return Messages.get(Level.class, "chasm_name");
			case Terrain.EMPTY:
			case Terrain.EMPTY_SP:
			case Terrain.EMPTY_DECO:
			case Terrain.SECRET_TRAP:
				return Messages.get(Level.class, "floor_name");
			case Terrain.GRASS:
				return Messages.get(Level.class, "grass_name");
			case Terrain.WATER:
				return Messages.get(Level.class, "water_name");
			case Terrain.WALL:
			case Terrain.WALL_DECO:
			case Terrain.SECRET_DOOR:
				return Messages.get(Level.class, "wall_name");
			case Terrain.DOOR:
				return Messages.get(Level.class, "closed_door_name");
			case Terrain.OPEN_DOOR:
				return Messages.get(Level.class, "open_door_name");
			case Terrain.ENTRANCE:
				return Messages.get(Level.class, "entrace_name");
			case Terrain.EXIT:
				return Messages.get(Level.class, "exit_name");
			case Terrain.EMBERS:
				return Messages.get(Level.class, "embers_name");
			case Terrain.FURROWED_GRASS:
				return Messages.get(Level.class, "furrowed_grass_name");
			case Terrain.LOCKED_DOOR:
				return Messages.get(Level.class, "locked_door_name");
			case Terrain.CRYSTAL_DOOR:
				return Messages.get(Level.class, "crystal_door_name");
			case Terrain.PEDESTAL:
				return Messages.get(Level.class, "pedestal_name");
			case Terrain.BARRICADE:
				return Messages.get(Level.class, "barricade_name");
			case Terrain.HIGH_GRASS:
				return Messages.get(Level.class, "high_grass_name");
			case Terrain.LOCKED_EXIT:
				return Messages.get(Level.class, "locked_exit_name");
			case Terrain.UNLOCKED_EXIT:
				return Messages.get(Level.class, "unlocked_exit_name");
			case Terrain.SIGN:
				return Messages.get(Level.class, "sign_name");
			case Terrain.WELL:
				return Messages.get(Level.class, "well_name");
			case Terrain.EMPTY_WELL:
				return Messages.get(Level.class, "empty_well_name");
			case Terrain.STATUE:
			case Terrain.STATUE_SP:
				return Messages.get(Level.class, "statue_name");
			case Terrain.INACTIVE_TRAP:
				return Messages.get(Level.class, "inactive_trap_name");
			case Terrain.BOOKSHELF:
				return Messages.get(Level.class, "bookshelf_name");
			case Terrain.ALCHEMY:
				return Messages.get(Level.class, "alchemy_name");
			default:
				return Messages.get(Level.class, "default_name");
		}
	}
	
	public String tileDesc( int tile ) {
		
		switch (tile) {
			case Terrain.CHASM:
				return Messages.get(Level.class, "chasm_desc");
			case Terrain.WATER:
				return Messages.get(Level.class, "water_desc");
			case Terrain.ENTRANCE:
				return Messages.get(Level.class, "entrance_desc");
			case Terrain.EXIT:
			case Terrain.UNLOCKED_EXIT:
				return Messages.get(Level.class, "exit_desc");
			case Terrain.EMBERS:
				return Messages.get(Level.class, "embers_desc");
			case Terrain.HIGH_GRASS:
			case Terrain.FURROWED_GRASS:
				return Messages.get(Level.class, "high_grass_desc");
			case Terrain.LOCKED_DOOR:
				return Messages.get(Level.class, "locked_door_desc");
			case Terrain.CRYSTAL_DOOR:
				return Messages.get(Level.class, "crystal_door_desc");
			case Terrain.LOCKED_EXIT:
				return Messages.get(Level.class, "locked_exit_desc");
			case Terrain.BARRICADE:
				return Messages.get(Level.class, "barricade_desc");
			case Terrain.SIGN:
				return Messages.get(Level.class, "sign_desc");
			case Terrain.INACTIVE_TRAP:
				return Messages.get(Level.class, "inactive_trap_desc");
			case Terrain.STATUE:
			case Terrain.STATUE_SP:
				return Messages.get(Level.class, "statue_desc");
			case Terrain.ALCHEMY:
				return Messages.get(Level.class, "alchemy_desc");
			case Terrain.EMPTY_WELL:
				return Messages.get(Level.class, "empty_well_desc");
			default:
				return "";
		}
	}
}
