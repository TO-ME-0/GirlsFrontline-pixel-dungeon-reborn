//
// Decompiled by Jadx - 571ms
//
package com.shatteredpixel.shatteredpixeldungeon.levels.rooms.standard;

import com.shatteredpixel.shatteredpixeldungeon.Challenges;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Elphelt;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Mob;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.Imp;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.ImpShopkeeper;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.NoelShopkeeper;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.Shopkeeper;
import com.shatteredpixel.shatteredpixeldungeon.custom.seedfinder.SeedFinder;
import com.shatteredpixel.shatteredpixeldungeon.levels.Level;
import com.shatteredpixel.shatteredpixeldungeon.levels.painters.Painter;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.Room;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.special.ShopRoom;
import com.watabou.utils.Bundle;
import com.shatteredpixel.shatteredpixeldungeon.utils.Rng;

public class NoelShopRoom extends ShopRoom {
    private boolean KeeperSpawned = false;
    //预生成的店主，build 之前完成实例创建
    private Shopkeeper shopkeeper;
    public Room.Door entrance() {
        return connected.isEmpty() ? new Room.Door(left, top + 2) : super.entrance();
    }

    public int maxConnections(int i) {
        return 2;
    }

    public int maxHeight() {
        return 9;
    }

    public int maxWidth() {
        return 9;
    }

    public int minHeight() {
        return 9;
    }

    public int minWidth() {
        return 9;
    }

    public void onLevelLoad(Level level) {
        super.onLevelLoad(level);
        if (!openShop() || KeeperSpawned) {
            return;
        }
        KeeperSpawned = true;
        placeItems(level);
        placeShopkeeper(level);
    }

    public void paint(Level level) {
        Painter.fill(level, this, 4);
        Painter.fill(level, this, 1, 14);
        Painter.fill(level, this, 3, 29);
        for (Door door : connected.values()) {
            door.set(Door.Type.REGULAR);
        }
        if (Imp.Quest.cur().isCompleted()) {
            KeeperSpawned = true;
            placeItems(level);
            placeCreatedShopkeeper(level);
            return;
        }
        KeeperSpawned = false;
    }

    public static boolean openShop(){
        if (Dungeon.isChallenged(Challenges.STRONGER_BOSSES) || Challenges.activeChallenges()>=2)
            return Dungeon.hero().buff(Elphelt.Finish.class) != null|| SeedFinder.SeedFinding;
        else
            return Imp.Quest.cur().isCompleted() || SeedFinder.SeedFinding;
    }

    private Shopkeeper newKeeper() {
        if (Dungeon.isChallenged(Challenges.STRONGER_BOSSES)||Challenges.activeChallenges()>=2){
            return new NoelShopkeeper();
        } else {
            return new ImpShopkeeper();
        }
    }

    @Override
    public void createContents(Level level) {
        shopkeeper = null;
        if (!Imp.Quest.cur().isCompleted()) {
            return;
        }
        //商品堆与店主实例先行生成
        super.createContents(level);
        //用本房间对应的店主替换 ShopRoom 预生成的基础店主
        for (int i = level.mobsCreating.size() - 1; i >= 0; i--) {
            Mob mob = level.mobsCreating.get(i);
            if (mob.getClass() == Shopkeeper.class) {
                level.mobsCreating.remove(i);
                break;
            }
        }
        shopkeeper = newKeeper();
        level.addMobToCreate(shopkeeper);
    }

    public void placeShop(Level level, int center, int path){
        try (Rng.Scope s = Rng.levelStream(level)) {
            placeShopkeeper(level, center);
            placeItems( level, center, path );
        }
    }
    //绘制阶段只落位预生成的店主，不再创建实例
    private void placeCreatedShopkeeper(Level level) {
        if (shopkeeper == null) {
            return;
        }
        shopkeeper.pos = level.pointToCell(center());
        level.mobs.add(shopkeeper);
    }

    protected void placeShopkeeper(Level level, int center) {
        Shopkeeper keeper = shopkeeper;
        if (keeper == null) {
            keeper = newKeeper();
            shopkeeper = keeper;
            level.addMobToCreate(keeper);
        }
        keeper.pos = center;
        level.mobs.add(keeper);
    }
    protected void placeShopkeeper(Level level) {
        int pointToCell = level.pointToCell(center());
        Shopkeeper keeper = shopkeeper;
        if (keeper == null) {
            keeper = newKeeper();
            shopkeeper = keeper;
            level.addMobToCreate(keeper);
        }
        keeper.pos = pointToCell;
        level.mobs.add(keeper);
    }

    public void restoreFromBundle(Bundle bundle) {
        super.restoreFromBundle(bundle);
        KeeperSpawned = bundle.getBoolean("keeper_spawned");
    }

    public void storeInBundle(Bundle bundle) {
        super.storeInBundle(bundle);
        bundle.put("keeper_spawned", KeeperSpawned);
    }
}
