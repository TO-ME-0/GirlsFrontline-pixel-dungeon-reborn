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

package com.shatteredpixel.shatteredpixeldungeon.levels.rooms.standard;

import com.shatteredpixel.shatteredpixeldungeon.GirlsFrontlinePixelDungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Mob;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.Imp;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.ImpShopkeeper;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.Shopkeeper;
import com.shatteredpixel.shatteredpixeldungeon.levels.Level;
import com.shatteredpixel.shatteredpixeldungeon.levels.Terrain;
import com.shatteredpixel.shatteredpixeldungeon.levels.painters.Painter;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.special.ShopRoom;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.watabou.utils.Bundle;
import com.watabou.utils.Point;

//shops probably shouldn't extend special room, because of cases like this.
public class ImpShopRoom extends ShopRoom {

	private boolean impSpawned = false;

	//预生成的店主，build 之前完成实例创建
	private Mob shopkeeper;

	//force a certain size here to guarantee enough room for 48 items, and the same center space
	@Override
	public int minWidth() {
		return 9;
	}
	public int minHeight() {
		return 9;
	}
	public int maxWidth() { return 9; }
	public int maxHeight() { return 9; }

	@Override
	public int maxConnections(int direction) {
		return 2;
	}

	@Override
	public void createContents(Level level) {
		shopkeeper = null;
		if (!Imp.Quest.cur().earnedShop()) {
			return;
		}
		super.createContents(level);
		replaceShopkeeperForImp(level);
	}

	//查种模式：无论是否已解锁，都强制预生成商品，保证查种结果完整
	public void createContentsForSearch(Level level) {
		shopkeeper = null;
		super.createContents(level);
		replaceShopkeeperForImp(level);
	}

	private void replaceShopkeeperForImp(Level level) {
		//用 ImpShopkeeper 替换 ShopRoom 预生成的基础店主
		for (int i = level.mobsCreating.size() - 1; i >= 0; i--) {
			Mob mob = level.mobsCreating.get(i);
			if (mob.getClass() == Shopkeeper.class) {
				level.mobsCreating.remove(i);
				break;
			}
		}
		shopkeeper = new ImpShopkeeper();
		level.addMobToCreate(shopkeeper);
	}

	@Override
	public void paint(Level level) {
		Painter.fill( level, this, Terrain.WALL );
		Painter.fill( level, this, 1, Terrain.EMPTY_SP );
		Painter.fill( level, this, 3, Terrain.WATER);

		for (Door door : connected.values()) {
			door.set( Door.Type.REGULAR );
		}

		if (Imp.Quest.cur().earnedShop()){
			impSpawned = true;
			placeCreatedShopkeeper(level);
			placeItems(level);
		} else {
			impSpawned = false;
		}

	}

	//绘制阶段只落位预生成的店主，不再创建实例
	private void placeCreatedShopkeeper(Level level) {
		Mob keeper = shopkeeper;
		if (keeper == null) {
			return;
		}
		keeper.pos = shopkeeperPos(level);
		if (GirlsFrontlinePixelDungeon.scene() instanceof GameScene) {
			GameScene.add(keeper);
		} else {
			level.mobs.add(keeper);
		}
	}

	private int shopkeeperPos(Level level) {
		int pos = level.pointToCell(center());

		for (Point p : getPoints()){
			if (level.map[level.pointToCell(p)] == Terrain.PEDESTAL){
				pos = level.pointToCell(p);
				break;
			}
		}

		return pos;
	}

	@Override
	protected void placeShopkeeper(Level level) {
		if (shopkeeper == null) {
			shopkeeper = new ImpShopkeeper();
			level.addMobToCreate(shopkeeper);
		}
		placeCreatedShopkeeper(level);
	}

	//fix for connections not being bundled normally
	@Override
	public Door entrance() {
		return connected.isEmpty() ? new Door(left, top+2) : super.entrance();
	}

	public void spawnShop(Level level){
		impSpawned = true;
		placeShopkeeper(level);
		placeItems(level);
	}

	public boolean shopSpawned(){
		return impSpawned;
	}

	private static final String IMP = "imp_spawned";

	@Override
	public void storeInBundle(Bundle bundle) {
		super.storeInBundle(bundle);
		bundle.put(IMP, impSpawned);
	}

	@Override
	public void restoreFromBundle(Bundle bundle) {
		super.restoreFromBundle(bundle);
		impSpawned = bundle.getBoolean(IMP);
	}

	@Override
	public void onLevelLoad(Level level) {
		super.onLevelLoad(level);

		if (Imp.Quest.cur().earnedShop() && !impSpawned){
			spawnShop(level);
		}
	}
}
