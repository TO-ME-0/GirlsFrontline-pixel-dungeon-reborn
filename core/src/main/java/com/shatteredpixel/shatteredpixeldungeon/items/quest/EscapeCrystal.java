/*
 * Pixel Dungeon
 * Copyright (C) 2012-2015 Oleg Dolya
 *
 * Shattered Pixel Dungeon
 * Copyright (C) 2014-2026 Evan Debenham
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

package com.shatteredpixel.shatteredpixeldungeon.items.quest;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.GunSwap;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.Imp;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.VaultTokenDoor;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.quest.vault.VaultBossElemental;
import com.shatteredpixel.shatteredpixeldungeon.custom.testmode.TestBag;
import com.shatteredpixel.shatteredpixeldungeon.items.BrokenSeal;
import com.shatteredpixel.shatteredpixeldungeon.items.EquipableItem;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.KindOfWeapon;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.Wand;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.MagesStaff;
import com.shatteredpixel.shatteredpixeldungeon.levels.VaultLevel;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.quest.vault.VaultFinalRoom;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.scenes.InterlevelScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
// 改版的小恶魔使用 P7Sprite 皮肤，窗口图标随之替换
import com.shatteredpixel.shatteredpixeldungeon.sprites.P7Sprite;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndBag;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndError;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndOptions;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndTitledMessage;
import com.watabou.noosa.Game;
import com.watabou.noosa.audio.Sample;
import com.watabou.utils.Bundle;
import com.watabou.utils.Reflection;

import java.util.ArrayList;

public class EscapeCrystal extends Item {

	{
		// 改版无 ESCAPE 图标，用语义最接近的 STONE_BLINK 代替
		image = ItemSpriteSheet.STONE_BLINK;

		unique = true;

		defaultAction = AC_USE;
	}

	public static final String AC_USE = "USE";

	@Override
	public ArrayList<String> actions(Hero hero) {
		ArrayList<String> actions = new ArrayList<>(); //不允许丢弃或投掷
		actions.add(AC_USE);
		return actions;
	}

	@Override
	public void execute( final Hero hero, String action ) {

		super.execute(hero, action);

		if (action.equals( AC_USE )) {

			if (Dungeon.level instanceof VaultLevel){

				int score = 0;

				//首先，如果英雄持有雕像，分数直接为满额的 4000
				if (hero.belongings.getItem(ImpStatue.class) != null){
					score = 4000;
				} else {
					//否则计算部分分数，上限 3000：

					//探索至多 80% 楼层可获得 1000 分（levelExplorePercent 为 VaultLevel 的覆写方法）
					score += (int) (1000 * ((VaultLevel) Dungeon.level).levelExplorePercent(Dungeon.depth()));

					//收集代币至多 1000 分（每枚 100 分），开门额外奖励 250 分
					boolean doorOpened = true;
					for (Char ch : Dungeon.level.mobs){
						if (ch instanceof VaultTokenDoor){
							doorOpened = false;
							break;
						}
					}
					if (doorOpened){
						score += 1250; //代币 1000 分，开门 250 分
					} else {
						Item tokens = hero.belongings.getItem(DwarfToken.class);
						if (tokens != null){
							score += Math.min(1000, 100*tokens.quantity());
						}
					}

					//根据对 Boss 元素精灵造成的伤害/击杀，至多 750 分
					VaultFinalRoom r = (VaultFinalRoom) ((VaultLevel) Dungeon.level).getRoom(VaultFinalRoom.class);
					if (r.elementalWasSummoned()){
						boolean elementalFound = false;
						for (Char ch : Dungeon.level.mobs){
							if (ch instanceof VaultBossElemental){
								elementalFound = true;
								score += (int) (750 * (ch.HP/(float)ch.HT));
								break;
							}
						}
						if (!elementalFound){
							//总会有倒霉蛋击杀了 Boss 却没拿雕像，然后被魔像之类的东西逼走
							score += 750;
						}
					}

					//最后，分数向下取整到最近的 50
					score = (score/50)*50;

				}

				if (score < 50){
					GameScene.show(new WndTitledMessage(new P7Sprite(),
							Messages.titleCase(Messages.get(Imp.class, "name")),
							Messages.get(EscapeCrystal.class, "leaving_start")));
				} else {
					String message;
					if (score < 500)        message = Messages.get(EscapeCrystal.class, "leaving_early");
					else if (score <= 1000) message = Messages.get(EscapeCrystal.class, "leaving_partly_explored");
					else if (score <= 2000) message = Messages.get(EscapeCrystal.class, "leaving_fully_explored");
					else if (score < 4000)  message = Messages.get(EscapeCrystal.class, "leaving_partial_victory");
					else                    message = Messages.get(EscapeCrystal.class, "leaving_victory");

					int finalScore = score;
					GameScene.show(new WndOptions(new P7Sprite(),
							Messages.titleCase(Messages.get(Imp.class, "name")),
							message,
							Messages.get(EscapeCrystal.class, "leaving_yes"),
							Messages.get(EscapeCrystal.class, "leaving_no")) {
						@Override
						protected void onSelect(int index) {
							if (index == 0) {
								if (finalScore >= 500) {
									GameScene.selectItem(new WndBag.ItemSelector(){

										@Override
										public String textPrompt() {
											return Messages.get(EscapeCrystal.class, "prompt");
										}

										@Override
										public boolean itemSelectable(Item item) {
											if (item instanceof EscapeCrystal){
												return false;
											}
											//最低档奖励，只能拿一件消耗品
											if (finalScore <= 1000){
												return !item.unique && !(item instanceof EquipableItem || item instanceof Wand);
											//中档奖励，物品最多 +0 或 +1
											} else if (finalScore < 4000){
												int maxLevel = finalScore > 2000 ? 1 : 0;
												if (item instanceof MagesStaff){
													return ((MagesStaff) item).wandClass() != null
															&& item.level() <= maxLevel+1; //+1 以抵消法杖本身的等级
												} else if (item instanceof Armor && ((Armor) item).checkSeal() != null){
													return item.level() <= maxLevel+1; //+1 以抵消印章本身的等级
												} else {
													return item.level() <= maxLevel && !item.unique;
												}
											} else {
												if (item instanceof MagesStaff){
													return ((MagesStaff) item).wandClass() != null;
												}
												return !item.unique;
											}
										}

										@Override
										public void onSelect(Item item) {
											if (item != null){

												String desc = Messages.get(EscapeCrystal.class, "leaving_item");

												if (item instanceof Armor && ((Armor) item).checkSeal() != null){
													desc += "\n\n" + Messages.get(EscapeCrystal.class, "leaving_seal");
												} else if (item instanceof MagesStaff){
													desc += "\n\n" + Messages.get(EscapeCrystal.class, "leaving_staff");
												//消耗品只能拿 1 个
												} if (item.quantity() > 0 && !(item instanceof EquipableItem)){
													item = item.duplicate().quantity(1);
												}

												Item finalItem = item;
												GameScene.show(new WndOptions(
														new ItemSprite(finalItem),
														Messages.titleCase(finalItem.name()),
														desc,
														Messages.get(EscapeCrystal.class, "leaving_yes"),
														Messages.get(EscapeCrystal.class, "leaving_no")){
													@Override
													protected void onSelect(int index) {
														if (index == 0){
															leaveVault(finalItem, finalScore);
														}
														super.onSelect(index);
													}
												});

											}
										}
									});
								} else {
									leaveVault(null, finalScore);
								}
							}
						}
					});
				}

			} else {
				if (storedItems == null || !storedItems.contains(BELONGINGS)){
					GameScene.show(new WndError(Messages.get(EscapeCrystal.class, "error_start") + "\n\n" +
							Messages.get(EscapeCrystal.class, "error_no_items")));
					detachAll(hero.belongings.backpack);
				} else {
					GameScene.show(new WndError(Messages.get(EscapeCrystal.class, "error_start") + "\n\n" +
							Messages.get(EscapeCrystal.class, "error_with_items")));
				}

			}

		}

	}

	private void leaveVault( Item preserve, int score ){
		Sample.INSTANCE.play(Assets.Sounds.TELEPORT);

		Dungeon.hero().live(); //清除所有非持久 buff，重置饥饿/回复
		Dungeon.hero().HP = Dungeon.hero().HT; //完全治疗

		//移除战士印章或法师法杖的逻辑
		if (preserve instanceof Armor && ((Armor) preserve).checkSeal() != null){
			BrokenSeal seal = ((Armor) preserve).checkSeal();
			Armor.Glyph attached = seal.getGlyph();
			((Armor) preserve).detachSeal();
			//雕纹总是会被保留
			if (((Armor) preserve).glyph == null && attached != null){
				((Armor) preserve).inscribe(attached);
			}
		} else if (preserve instanceof MagesStaff){
			Wand w = Reflection.newInstance(((MagesStaff) preserve).wandClass());
			w.identify(false);
			w.upgrade(preserve.level()-1);
			preserve = w;
		}

		restoreHeroBelongings(Dungeon.hero(), preserve);
		Dungeon.hero().updateHT(false);
		detachAll(Dungeon.hero().belongings.backpack);
		Imp.Quest.cur().complete(score);

		//以 RETURN 模式返回主层
		InterlevelScene.returnDepth = Dungeon.depth();
		InterlevelScene.returnBranch = 0;
		//落点就是进库时记下的入口格：新版是金库传送点格，旧档是小恶魔对话时英雄脚下的格子
		InterlevelScene.returnPos = vaultEntryPos;
		InterlevelScene.mode = InterlevelScene.Mode.RETURN;
		Game.switchScene(InterlevelScene.class);
	}

	public static String BELONGINGS = "belongings";
	public static String QUICKSLOTS = "quickslots";
	public static String GOLD       = "gold";
	public static String ENERGY     = "energy";
	public static String SIDEARM    = "sidearm";
	public static String SIDEARM_WEAPON = "sidearm_weapon";

	public void storeHeroBelongings( Hero hero ){
		storedItems = new Bundle();

		TestBag testBag = hero.belongings.getItem(TestBag.class);
		if (testBag != null)
			testBag.detach(hero.belongings.backpack);

		//未来之星的副手（手枪套）武器挂在 GunSwap buff 里，不属于 belongings，
		//单清背包并不能把它收走，会被借换枪之便带进金库，因此这里一并暂存并从身上移除
		GunSwap gunSwap = hero.buff(GunSwap.class);
		if (gunSwap != null){
			Bundle sidearm = new Bundle();
			KindOfWeapon holstered = gunSwap.getEquipment(KindOfWeapon.class);
			if (holstered != null){
				holstered.stopTrack();
				sidearm.put(SIDEARM_WEAPON, holstered);
			}
			//即使副手为空也要记一笔，出库时据此决定是否把枪套挂回去
			storedItems.put(SIDEARM, sidearm);
			//先摘掉武器再解除 buff，避免 ItemBuff.detach 把武器就地拾取或丢到金库里
			gunSwap.setEquipment(null);
			gunSwap.detach();
		}
		
		Bundle belongings = new Bundle();
		hero.belongings.storeInBundle(belongings);
		storedItems.put(BELONGINGS, belongings);

		Bundle quickslots = new Bundle();
		Dungeon.quickslot.storePlaceholders(quickslots);
		storedItems.put(QUICKSLOTS, quickslots);

		storedItems.put(GOLD, Dungeon.gold);
		storedItems.put(ENERGY, Dungeon.energy);

		Dungeon.quickslot.reset();
		updateQuickslot();
		Dungeon.gold = Dungeon.energy = 0;
		hero.belongings.clear();
		if (testBag != null)
			testBag.collect();
	}

	public void restoreHeroBelongings( Hero hero, Item preserve ){
		//先卸下要保留的物品，以取消装备类 buff（例如法杖充能）
		if (preserve != null) {
			preserve.detachAll(hero.belongings.backpack);
		}
		TestBag testBag = hero.belongings.getItem(TestBag.class);

		hero.belongings.clear();

		Dungeon.quickslot.reset();
		Dungeon.quickslot.restorePlaceholders(storedItems.getBundle(QUICKSLOTS));
		updateQuickslot();

		Dungeon.hero().belongings.restoreFromBundle(storedItems.getBundle(BELONGINGS));
		if (testBag != null)
			testBag.collect();

		Dungeon.gold = storedItems.getInt(GOLD);
		Dungeon.energy = storedItems.getInt(ENERGY);

		//把进库时收走的副手（手枪套）挂回去
		if (storedItems.contains(SIDEARM)){
			Bundle sidearm = storedItems.getBundle(SIDEARM);
			GunSwap gunSwap = Buff.affect(hero, GunSwap.class);
			if (sidearm.contains(SIDEARM_WEAPON)){
				KindOfWeapon holstered = (KindOfWeapon) sidearm.get(SIDEARM_WEAPON);
				gunSwap.setEquipment(holstered);
				holstered.Tracker(hero);
			}
			//buff 进库时被摘掉了指示器，这里补回，否则出库后换枪按钮不显示
			gunSwap.fx(true);
		}

		if (preserve != null){
			if (!preserve.collect()) {
				//如果英雄背包已满，小恶魔会把奖励放入任务奖励中
				Imp.Quest.cur().reward = preserve;
			}
		}

		storedItems = null;
	}

	@Override
	public boolean isUpgradable() {
		return false;
	}

	@Override
	public boolean isIdentified() {
		return true;
	}

	public Bundle storedItems;

	public static String STORED_ITEMS = "stored_items";

	//进库时英雄所在格，出库按此原路返回（-1 为缺省：回退楼层入口）
	public int vaultEntryPos = -1;

	public static String VAULT_ENTRY_POS = "vault_entry_pos";

	@Override
	public void storeInBundle(Bundle bundle) {
		super.storeInBundle(bundle);
		bundle.put(STORED_ITEMS, storedItems);
		bundle.put(VAULT_ENTRY_POS, vaultEntryPos);
	}

	@Override
	public void restoreFromBundle(Bundle bundle) {
		super.restoreFromBundle(bundle);
		storedItems = bundle.getBundle(STORED_ITEMS);
		vaultEntryPos = bundle.contains(VAULT_ENTRY_POS) ? bundle.getInt(VAULT_ENTRY_POS) : -1;
	}
}
