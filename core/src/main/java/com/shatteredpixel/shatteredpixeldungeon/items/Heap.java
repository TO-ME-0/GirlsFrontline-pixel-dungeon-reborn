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

package com.shatteredpixel.shatteredpixeldungeon.items;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.Challenges;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.CrystalMimic;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.GoldenMimic;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.EbonyMimic;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Mimic;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Wraith;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.Shopkeeper;
import com.shatteredpixel.shatteredpixeldungeon.custom.seedfinder.SeedFinder;
import com.shatteredpixel.shatteredpixeldungeon.effects.CellEmitter;
import com.shatteredpixel.shatteredpixeldungeon.effects.Speck;
import com.shatteredpixel.shatteredpixeldungeon.effects.particles.ElmoParticle;
import com.shatteredpixel.shatteredpixeldungeon.effects.particles.ShadowParticle;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.Artifact;
import com.shatteredpixel.shatteredpixeldungeon.items.bombs.Bomb;
import com.shatteredpixel.shatteredpixeldungeon.items.food.ChargrilledMeat;
import com.shatteredpixel.shatteredpixeldungeon.items.food.FrozenCarpaccio;
import com.shatteredpixel.shatteredpixeldungeon.items.food.MysteryMeat;
import com.shatteredpixel.shatteredpixeldungeon.items.journal.DocumentPage;
import com.shatteredpixel.shatteredpixeldungeon.items.journal.Guidebook;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.Potion;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfWealth;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.Scroll;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.CrackedSpyglass;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.Wand;
import com.shatteredpixel.shatteredpixeldungeon.journal.Document;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.scenes.PixelScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSprite;
import com.shatteredpixel.shatteredpixeldungeon.ui.Button;
import com.shatteredpixel.shatteredpixeldungeon.ui.RenderedTextBlock;
import com.shatteredpixel.shatteredpixeldungeon.ui.ScrollPane;
import com.shatteredpixel.shatteredpixeldungeon.ui.Window;
import com.shatteredpixel.shatteredpixeldungeon.ui.canScrollButton;
import com.shatteredpixel.shatteredpixeldungeon.windows.IconTitle;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndRanking;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndStartGame;
import com.watabou.noosa.ColorBlock;
import com.watabou.noosa.Game;
import com.watabou.noosa.PointerArea;
import com.watabou.noosa.audio.Sample;
import com.watabou.noosa.ui.Component;
import com.watabou.utils.Bundlable;
import com.watabou.utils.Bundle;
import com.watabou.utils.Random;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedList;

public class Heap implements Bundlable {
	
	public enum Type {
		HEAP,
		FOR_SALE,
        CHEST,
        LOCKED_CHEST,
        CRYSTAL_CHEST,
        MISSION_CHEST,
        MIMIC,
        GOLDEN_MIMIC,
        CRYSTAL_MIMIC,
        EBOLE_MIMIC,
		TOMB,
		SKELETON,
		REMAINS,
        NONE
	}
	public Type type = Type.HEAP;

    public enum Room{
        NONE,
        STATUE,
        Armored_Statue,
        Armory,
        Crypt,
        Choice,
        Path,
        PathNew,
        Laboratory,
        Library,
        Fire,
        Pit,
        Pool,
        Runestone,
        Sacrifice,
        Sentry,
        Storage,
        Traps,
        FOUR_GOLDEN,
        Secret_Laboratory,
        Secret_Library,
        Secret_Maze,
        Secret_Runestone,
        Secret_Summoning,
		Glass
    }
    public Room room = Room.NONE;
	public int pos = 0;
	
	public ItemSprite sprite;
	public boolean seen = false;
	public boolean haunted = false;
	public float opacity; //物品不透明度，1=完全可见
	public float opacity() {
		return opacity == 0 ? opacity = CrackedSpyglass.opacity() : opacity;
	}
	public float opacityReroll() {
		if (opacity == 1F)
			return 1F;
		return opacity = Random.NormalFloat(3) * opacity();
	}
	public LinkedList<Item> items = new LinkedList<>();
	
	public void open( Hero hero ) {
		switch (type) {
		case TOMB:
			Wraith.spawnAround( hero.pos );
			break;
		case REMAINS:
		case SKELETON:
			CellEmitter.center( pos ).start(Speck.factory(Speck.RATTLE), 0.1f, 3);
			break;
		default:
		}
		
		if (haunted){
			if (Wraith.spawnAt( pos ) == null) {
				hero.sprite.emitter().burst( ShadowParticle.CURSE, 6 );
				hero.damage( hero.HP / 2, this );
			}
			Sample.INSTANCE.play( Assets.Sounds.CURSED );
		}

		type = Type.HEAP;
		RingOfWealth.Wealth wealth = Dungeon.hero().buff(RingOfWealth.Wealth.class);
        if (wealth != null) {
            ArrayList<Item> bonus = RingOfWealth.tryForBonusDrop(hero, 1, wealth.ring());
            if (!bonus.isEmpty()) {
                items.addAll(0, bonus);
                RingOfWealth.showFlareForBonusDrop(sprite, wealth.ring(), "以从箱子等地图上的物品容器爆闪光判断为财富瞄准镜。");
            }
        }
		sprite.link();
		sprite.drop();
	}
	
	public Heap setHauntedIfCursed(){
		for (Item item : items) {
			if (item.cursed) {
				haunted = true;
				item.cursedKnown = true;
				break;
			}
		}
		return this;
	}
    public Heap setType(Type type){
        this.type = type;
        return this;
    }
    public Heap setRoom(Room room){
        this.room = room;
        return this;
    }
	
	public int size() {
		return items.size();
	}
	
	public Item pickUp() {
		
		if (items.isEmpty()){
			destroy();
			return null;
		}
		Item item = items.removeFirst();
		if (items.isEmpty()) {
			destroy();
		} else if (sprite != null) {
			sprite.view(this).place( pos );
		}
		
		return item;
	}
	
	public Item peek() {
		return items.peek();
	}
	
	public void drop( Item item ) {
		
		if (item.stackable && type != Type.FOR_SALE) {
			
			for (Item i : items) {
				if (i.isSimilar( item )) {
					item = i.merge( item );
					break;
				}
			}
			items.remove( item );
			
		}

		//lost backpack must always be on top of a heap
		if ((item.dropsDownHeap && type != Type.FOR_SALE) || peek() instanceof LostBackpack) {
			items.add( item );
		} else {
			items.addFirst( item );
		}
		
		if (sprite != null) {
			sprite.view(this).place( pos );
		}
	}
	
	public void replace( Item a, Item b ) {
		int index = items.indexOf( a );
		if (index != -1) {
			items.remove( index );
			for (Item i : items) {
				if (i.isSimilar( b )) {
					i.merge( b );
					return;
				}
			}
			items.add( index, b );
		}
	}
	
	public void remove( Item a ){
		items.remove(a);
		if (items.isEmpty()){
			destroy();
		} else if (sprite != null) {
			sprite.view(this).place( pos );
		}
	}
	
	public void burn() {
		if (type != Type.HEAP) {
			return;
		}
		
		boolean burnt = false;
		boolean evaporated = false;
		
		for (Item item : items.toArray( new Item[0] )) {
			if (item instanceof Scroll && !item.unique) {
				items.remove( item );
				burnt = true;
			} else if (item instanceof Dewdrop) {
				items.remove( item );
				evaporated = true;
			} else if (item instanceof MysteryMeat || item instanceof FrozenCarpaccio) {
				replace( item, ChargrilledMeat.cook( item.quantity ) );
				burnt = true;
			} else if (item instanceof Bomb) {
				items.remove( item );
				((Bomb) item).explode( pos );
				if (((Bomb) item).explodesDestructively()) {
					//stop processing the burning, it will be replaced by the explosion.
					return;
				} else {
					burnt = true;
				}
			}
		}
		
		if (burnt || evaporated) {
			
			if (Dungeon.level.heroFOV[pos]) {
				if (burnt) {
					burnFX( pos );
				} else {
					evaporateFX( pos );
				}
			}
			
			if (isEmpty()) {
				destroy();
			} else if (sprite != null) {
				sprite.view(this).place( pos );
			}
			
		}
	}
    public void  explodeLOCK(){
        if (type == Type.LOCKED_CHEST || type == Type.CRYSTAL_CHEST) {
            type = Type.HEAP;
            sprite.link();
            sprite.drop();
        }else
        if (type == Type.CHEST || type == Type.SKELETON || type == Type.TOMB || type == Type.REMAINS) {
            type = Type.HEAP;
            sprite.link();
            sprite.drop();
        }
    }

	//Note: should not be called to initiate an explosion, but rather by an explosion that is happening.
	public void explode() {
		//breaks open most standard containers, mimics die.
		if (type == Type.CHEST || type == Type.SKELETON || type == Type.MISSION_CHEST) {
			type = Type.HEAP;
			sprite.link();
			sprite.drop();
			return;
		}

		if (type != Type.HEAP) {

			return;

		} else {

			for (Item item : items.toArray( new Item[0] )) {

				//unique items aren't affect by explosions
				if (item.unique || (item instanceof Armor && ((Armor) item).checkSeal() != null)){
					continue;
				}

				if (item instanceof Potion) {
					items.remove(item);
					((Potion) item).shatter(pos);

				} else if (item instanceof Honeypot.ShatteredPot) {
					items.remove(item);
					((Honeypot.ShatteredPot) item).destroyPot(pos);

				} else if (item instanceof Bomb) {
					items.remove( item );
					((Bomb) item).explode(pos);
					if (((Bomb) item).explodesDestructively()) {
						//stop processing current explosion, it will be replaced by the new one.
						return;
					}

				//upgraded items can endure the blast
				} else if (item.level() <= 0) {
                    if (item instanceof Artifact){
						((Artifact) item).resetSpawn();
                    }
					items.remove( item );
				}

			}

			if (isEmpty()){
				destroy();
			} else if (sprite != null) {
				sprite.view(this).place( pos );
			}
		}
	}
	
	public void freeze() {

		if (type != Type.HEAP) {
			return;
		}
		
		boolean frozen = false;
		for (Item item : items.toArray( new Item[0] )) {
			if (item instanceof MysteryMeat) {
				replace( item, FrozenCarpaccio.cook( (MysteryMeat)item ) );
				frozen = true;
			} else if (item instanceof Potion && !item.unique) {
				items.remove(item);
				((Potion) item).shatter(pos);
				frozen = true;
			} else if (item instanceof Bomb){
				((Bomb) item).fuse = null;
				frozen = true;
			}
		}
		
		if (frozen) {
			if (isEmpty()) {
				destroy();
			} else if (sprite != null) {
				sprite.view(this).place( pos );
			}
		}
	}
	
	public static void burnFX( int pos ) {
		CellEmitter.get( pos ).burst( ElmoParticle.FACTORY, 6 );
		Sample.INSTANCE.play( Assets.Sounds.BURNING );
	}
	
	public static void evaporateFX( int pos ) {
		CellEmitter.get( pos ).burst( Speck.factory( Speck.STEAM ), 5 );
	}
	
	public boolean isEmpty() {
		return items == null || items.size() == 0;
	}
	
	public void destroy() {
		Dungeon.level.heaps.remove( this.pos );
		if (sprite != null) {
			sprite.kill();
		}
		items.clear();
	}

	@Override
	public String toString(){
        String title;
		if (Dungeon.isGameMode(WndStartGame.GameMode.IDENTIFY)){
			if (type == Type.FOR_SALE) {
				Item i = this.peek();
				if (this.size() == 1)
					title = Messages.get(this, "for_sale", Shopkeeper.sellPrice(i), i.name());
				else
					title = i.name();
			}
			else {
				title = peek().toString();
			}
		}
		else {
			switch (type) {
				default: title = peek().toString();break;
				case FOR_SALE:
					Item i = this.peek();
					if (this.size() == 1)
						title = Messages.get(this, "for_sale", Shopkeeper.sellPrice(i), i.name());
					else
						title = i.name();
					break;
				case CHEST: title = Messages.get(this, "chest");break;
				case MIMIC: title = Messages.get(Mimic.class, "name");break;
				case LOCKED_CHEST: title = Messages.get(this, "locked_chest");break;
				case GOLDEN_MIMIC: title = Messages.get(GoldenMimic.class, "name");break;
				case CRYSTAL_CHEST: title = Messages.get(this, "crystal_chest");break;
				case CRYSTAL_MIMIC: title = Messages.get(CrystalMimic.class, "name");break;
				case EBOLE_MIMIC: title = Messages.get(EbonyMimic.class, "name");break;
				case MISSION_CHEST: title = Messages.get(this, "mission");break;
				case TOMB: title = Messages.get(this, "tomb");break;
				case SKELETON: title = Messages.get(this, "skeleton");break;
				case REMAINS: title = Messages.get(this, "remains");break;
			}
		}
        title += RoomName(type, room);
        return title;
	}
	public static boolean floorView;
	public static boolean roomsVisible(){
		return SeedFinder.SeedFinding || floorView;
	}
    public static String RoomName(Type type, Room room){
        String desc = "";
        if (!roomsVisible())
			return desc;

        if (type != Type.NONE && room != Room.NONE) {
            desc+="/";
        }
        switch (room){
            case NONE: default: break;
            case STATUE: desc += "傀儡西蒙诺夫";break;
            case Armored_Statue: desc += "战术人形西蒙诺夫";break;
            case Armory: desc += "军械房";break;
            case Crypt: desc += "墓碑房";break;
            case Choice: desc += "水晶选择房";break;
            case Path: desc += "三水晶房";break;
            case PathNew: desc += "六选三";break;
            case Laboratory: desc += "炼金房";break;
            case Library: desc += "书架房";break;
            case Fire: desc += "火墙房";break;
            case Pit: desc += "井房";break;
            case Pool: desc += "鱼池房";break;
            case Runestone: desc += "模块房";break;
            case Sacrifice: desc += "献祭房";break;
            case Sentry: desc += "井盖房";break;
            case Storage: desc += "路障房";break;
            case Traps: desc += "陷阱房";break;
            case FOUR_GOLDEN: desc += "四金箱";break;
            case Secret_Laboratory: desc += "隐藏炼金房";break;
            case Secret_Library: desc += "隐藏书架房";break;
            case Secret_Maze: desc += "迷宫房";break;
            case Secret_Runestone: desc += "附魔石房";break;
            case Secret_Summoning: desc += "经验房";break;
			case Glass: desc += Messages.get(CrackedSpyglass.class, "name");break;
        }
        return desc;
    }

	public String info(){
		String info;
		switch(type){
			case CHEST: info = Messages.get(this, "chest_desc");break;
			case LOCKED_CHEST: info = Messages.get(this, "locked_chest_desc");break;
			case CRYSTAL_CHEST:
				if (peek() instanceof Artifact)
					info = Messages.get(this, "crystal_chest_desc", Messages.get(this, "artifact") );
				else if (peek() instanceof Wand)
					info = Messages.get(this, "crystal_chest_desc", Messages.get(this, "wand") );
				else
					info = Messages.get(this, "crystal_chest_desc", Messages.get(this, "ring") );
				break;
			case MISSION_CHEST: info = Messages.get(this, "mission_desc");break;
			case TOMB: info = Messages.get(this, "tomb_desc");break;
			case SKELETON: info = Messages.get(this, "skeleton_desc");break;
			case REMAINS: info = Messages.get(this, "remains_desc");break;
			default: info = peek().info();break;
		}

		if (Dungeon.isChallenged(Challenges.TEST_MODE) && opacity() != 1F) {
			int permille = (int)(opacity() * 1000 + 0.001);
			info += "\n" + Messages.get(this, "opacity", (permille / 10) + "." + (permille % 10) + "%");
		}
		return info;
	}
	private String heapDesc() {
		switch (type) {
			case FOR_SALE:
			case HEAP:
				if (Dungeon.isChallenged(Challenges.TEST_MODE) && opacity() != 1F) {
					int permille = (int)(opacity() * 1000 + 0.001);
					return Messages.get(this, "opacity", (permille / 10) + "." + (permille % 10) + "%");
				}
				else
					return "";
			default:
				return info();
		}
	}

	/**
	 * 以当前层所有 Heap 为目标的列表窗口。
	 * 参照 WndRanking.ItemList：可滚动按钮列表，点击后打开对应 Heap 的详情子窗口。
	 */
	public static class HeapList extends Window {

		private static final int WIDTH = 120;

		public HeapList() {
			//先创建ScrollPane（controller先注册），再创建按钮（hotArea后注册、优先接收事件，按钮可正常高亮）
			ScrollPane pane = new ScrollPane(new Component());
			add(pane);
			Component content = pane.content();

			float pos = 0;
			for (Heap heap : Dungeon.level.heaps.values()) {
				if (heap == null || heap.isEmpty()) {
					continue;
				}
				HeapButton button = new HeapButton(heap);
				button.setRect(0, pos, WIDTH, HeapButton.HEIGHT);
				content.add(button);
				pos += button.height() + 1;
			}
			content.setSize(WIDTH, Math.max(0, pos - 1));

			int height = (int)Math.min(153, content.height());
			resize(WIDTH, Math.max(HeapButton.HEIGHT, height));
			pane.setRect(0, 0, WIDTH, this.height);
			pane.scrollTo(0, 0);
		}
	}

	/**
	 * Heap 详情子窗口：上方固定显示该 Heap 的标题与描述（参照 WndInfoItem 的 Heap 部分），
	 * 下方为该 Heap 内物品的可滚动列表。
	 */
	public static class HeapWindow extends Window {

		private static final float GAP = 2;
		private static final int WIDTH_MIN = 120;
		private static final int WIDTH_MAX = 220;
		private static final int LIST_MAX_HEIGHT = 100;

		public HeapWindow(Heap heap) {
			super();

			int width = WIDTH_MIN;

			IconTitle title = new IconTitle(heap);
			title.color(TITLE_COLOR);
			String desc = heap.size() > 1 ? heap.heapDesc() : heap.info();

			RenderedTextBlock info = PixelScene.renderTextBlock(desc, 6);
			info.maxWidth(width);

			//window can go out of the screen on landscape, so widen it as appropriate
			while (PixelScene.landscape() && info.height() > 100 && width < WIDTH_MAX) {
				width += 20;
				info.maxWidth(width);
			}

			//标题与描述固定在顶部，不随下方物品列表滚动
			title.setRect(0, 0, width, 0);
			add(title);

			info.setPos(0, title.bottom() + GAP);
			add(info);

			ScrollPane pane = new ScrollPane(new Component());
			add(pane);
			Component content = pane.content();

			float pos = 0;
			if (heap.size() > 1 || (heap.type != Type.HEAP && heap.type != Type.FOR_SALE)) {
				for (Item item : heap.items) {
					WndRanking.canScrollItemButton button = new WndRanking.canScrollItemButton(item, false);
					button.setRect(0, pos, width, WndRanking.ItemButton.HEIGHT);
					content.add(button);
					pos += button.height() + 1;
				}
			}
			content.setSize(width, Math.max(0, pos - 1));

			float listTop = info.bottom() + GAP;
			int listHeight = (int)Math.min(LIST_MAX_HEIGHT, content.height());
			pane.setRect(0, listTop, width, listHeight);
			resize(width, (int)(listTop + listHeight + GAP));
			pane.setRect(0, listTop, width, listHeight);
			pane.scrollTo(0, 0);
		}
	}

	private static class HeapButton extends Button implements canScrollButton {

		public static final int HEIGHT = 23;

		private final Heap heap;

		private ColorBlock bg;
		private final ItemSprite icon;
		private final RenderedTextBlock name;

		public HeapButton(Heap heap) {
			super();
			this.heap = heap;
			icon = new ItemSprite();
			icon.view(heap);
			add(icon);

			name = PixelScene.renderTextBlock(7 * size);
			add(name);

			//NEVER_BLOCK使从按钮上发起的拖拽也能滚动ScrollPane，同时保留按下高亮与点击
			hotArea.blockLevel = PointerArea.NEVER_BLOCK;
		}

		@Override
		protected void createChildren() {
			bg = new ColorBlock(28 * size, HEIGHT * size, 0x9953564D);
			add(bg);

			super.createChildren();
		}

		@Override
		protected void layout() {
			bg.x = x;
			bg.y = y;

			icon.x = x + (28 - icon.width()) / 2f;
			icon.y = y + (height - icon.height()) / 2f;
			PixelScene.align(icon);

			name.maxWidth((int)(width - 28 - 2));
			name.text(Messages.titleCase(heap.toString()));
			name.setPos(x + 28 + 2, y + (height - name.height()) / 2f);
			PixelScene.align(name);

			super.layout();
		}

		@Override
		protected void onPointerDown() {
			bg.brightness(1.5f);
			Sample.INSTANCE.play(Assets.Sounds.CLICK, 0.7f, 0.7f, 1.2f);
		}

		@Override
		protected void onPointerUp() {
			bg.brightness(1.0f);
		}

		@Override
		public void onClick() {
			Game.scene().add(new HeapWindow(heap));
		}
	}

	private static final String POS		= "pos";
	private static final String SEEN	= "seen";
	private static final String TYPE	= "type";
	private static final String ITEMS	= "items";
	private static final String HAUNTED	= "haunted";
	private static final String OPACITY	= "opacity";
	
	@SuppressWarnings("unchecked")
	@Override
	public void restoreFromBundle( Bundle bundle ) {
		pos = bundle.getInt( POS );
		seen = bundle.getBoolean( SEEN );
		type = Type.valueOf( bundle.getString( TYPE ) );
		
		items = new LinkedList<>((Collection<Item>) ((Collection<?>) bundle.getCollection(ITEMS)));
		items.removeAll(Collections.singleton(null));
		
		//remove any document pages that either don't exist anymore or that the player already has
		for (Item item : items.toArray(new Item[0])){
			if (item instanceof DocumentPage
					&& ( !((DocumentPage) item).document().pageNames().contains(((DocumentPage) item).page())
					||    ((DocumentPage) item).document().isPageFound(((DocumentPage) item).page()))){
				items.remove(item);
			}
			if (item instanceof Guidebook && Document.ADVENTURERS_GUIDE.isPageRead(0)){
				items.remove(item);
			}
		}
		
		haunted = bundle.getBoolean( HAUNTED );
		if (bundle.contains(OPACITY))
			opacity = bundle.getFloat( OPACITY );
		
	}

	@Override
	public void storeInBundle( Bundle bundle ) {
		bundle.put( POS, pos );
		bundle.put( SEEN, seen );
		bundle.put( TYPE, type.toString() );
		bundle.put( ITEMS, items );
		bundle.put( HAUNTED, haunted );
		bundle.put( OPACITY, opacity );
	}
	
}
