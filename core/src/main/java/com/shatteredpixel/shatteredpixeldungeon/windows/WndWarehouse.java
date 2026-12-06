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

package com.shatteredpixel.shatteredpixeldungeon.windows;

import com.shatteredpixel.shatteredpixeldungeon.Chrome;
import com.shatteredpixel.shatteredpixeldungeon.SPDSettings;
import com.shatteredpixel.shatteredpixeldungeon.items.Generator;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.SMG.P90;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.X1Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.X2Armor;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.scenes.PixelScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSprite;
import com.shatteredpixel.shatteredpixeldungeon.ui.OptionSlider;
import com.shatteredpixel.shatteredpixeldungeon.ui.RenderedTextBlock;
import com.shatteredpixel.shatteredpixeldungeon.ui.ScrollingGridPane;
import com.shatteredpixel.shatteredpixeldungeon.ui.Window;
import com.watabou.noosa.Game;
import com.watabou.noosa.NinePatch;

//储存仓库窗口（0层）：左右分栏管理已解锁道具的局内生成
//左框为图标网格（点击切换/调概率），右框为独立的操作提示区，反馈不再写入左下角全局日志
//图标绿色高亮=启用/100%，橙色=50%，暗红=未解锁（与种子查询器遗物选中样式一致）
public class WndWarehouse extends Window {

	private static final int WIDTH = 200;
	private static final int HEIGHT = 100;

	private RenderedTextBlock infoText;   //右框提示文本

	public WndWarehouse() {
		super();

		//含 ScrollPane 的窗口必须最先 resize
		resize(WIDTH, HEIGHT);

		//窗口标题
		RenderedTextBlock title = PixelScene.renderTextBlock(Messages.get(this, "title"), 9);
		title.hardlight(TITLE_COLOR);
		title.setPos((WIDTH - title.width()) / 2f, 2);
		add(title);

		float top = title.bottom() + 2;
		int panelH = HEIGHT - (int) top - 4;

		int leftW = 116;                 //左框网格内容宽
		int rightX = leftW + 8;          //右框起点（左框外扩 4 + 间隔 4）
		int rightW = WIDTH - rightX - 2; //右框宽

		InfoSink sink = this::setInfo;

		//左框：图标网格
		NinePatch leftBg = Chrome.get(Chrome.Type.TOAST);
		leftBg.x = 0;
		leftBg.y = top;
		leftBg.size(leftW + 4, panelH);
		add(leftBg);

		ScrollingGridPane grid = new ScrollingGridPane(false);
		add(grid);
		grid.addHeader(Messages.get(this, "spawn_section"));
		//后续新增的可开关生成项在此追加一行即可（仿照 P90）
		grid.addItem(new SpawnToggleItem(new P90(),
				SPDSettings::p90Unlocked,
				SPDSettings::p90Spawn,
				() -> SPDSettings.p90Spawn(!SPDSettings.p90Spawn()), sink));

		//护甲生成：X系列外骨骼（需先在机密商店购买外骨骼骨解锁）
		grid.addHeader(Messages.get(this, "armor_section"));
		//三态：不替换 / 50% / 100%（点击图标弹出拖动条调整替换 T2-T4 的概率）
		grid.addItem(new SpawnCycleItem(new X2Armor(),
				SPDSettings::exoArmorUnlocked,
				SPDSettings::exoSpawnMode,
				v -> SPDSettings.exoSpawnMode(v), sink));
		//是否用 X1 外骨骼替换角色初始护甲（T1）
		grid.addItem(new SpawnToggleItem(new X1Armor(),
				Messages.get(this, "exo_t1_name"),
				SPDSettings::exoArmorUnlocked,
				SPDSettings::exoT1Spawn,
				() -> SPDSettings.exoT1Spawn(!SPDSettings.exoT1Spawn()), sink));
		grid.setRect(2, top + 2, leftW, panelH - 4);
		grid.scrollTo(0, 0);

		//右框：独立操作提示区（与全局日志分离）
		NinePatch rightBg = Chrome.get(Chrome.Type.TOAST);
		rightBg.x = rightX;
		rightBg.y = top;
		rightBg.size(rightW, panelH);
		add(rightBg);

		RenderedTextBlock infoTitle = PixelScene.renderTextBlock(Messages.get(this, "info_title"), 7);
		infoTitle.hardlight(TITLE_COLOR);
		infoTitle.setPos(rightX + (rightW - infoTitle.width()) / 2f, top + 2);
		add(infoTitle);

		infoText = PixelScene.renderTextBlock(6);
		infoText.maxWidth(rightW - 6);
		infoText.setPos(rightX + 3, infoTitle.bottom() + 2);
		add(infoText);

		//初始显示操作指引
		setInfo(Messages.get(this, "hint"), false);
	}

	//更新右框提示；warn=true 用警示红（如未解锁），否则用默认亮色
	private void setInfo(String msg, boolean warn) {
		infoText.text(msg);
		if (warn) {
			infoText.hardlight(0xFF8080);
		} else {
			infoText.resetColor();
		}
	}

	private interface BoolQuery { boolean test(); }    // 替代 API 24 的 BooleanSupplier
	private interface IntQuery { int test(); }         // 无参整数回调（兼容 minSdk 19）
	private interface IntSetter { void set(int v); }   // 单参整数回调（滑块写回用，兼容 minSdk 19）
	private interface InfoSink { void show(String msg, boolean warn); } // 右框提示接收器

	//单个生成开关格：未解锁时暗红底+半透明图标；已解锁后点击切换，启用时绿色高亮
	private static class SpawnToggleItem extends ScrollingGridPane.GridItem {

		private final String label;
		private final BoolQuery unlocked;
		private final BoolQuery enabled;
		private final Runnable toggle;
		private final InfoSink sink;

		SpawnToggleItem(Item item, BoolQuery unlocked, BoolQuery enabled, Runnable toggle, InfoSink sink) {
			this(item, item.name(), unlocked, enabled, toggle, sink);
		}

		SpawnToggleItem(Item item, String label, BoolQuery unlocked, BoolQuery enabled, Runnable toggle, InfoSink sink) {
			super(new ItemSprite(item));
			this.label = label;
			this.unlocked = unlocked;
			this.enabled = enabled;
			this.toggle = toggle;
			this.sink = sink;
		}

		@Override
		public void update() {
			super.update();
			if (!unlocked.test()) {
				//未解锁：暗红底色 + 图标半透明
				hardLightBG(0.4f, 0.2f, 0.2f);
				icon.alpha(0.4f);
			} else if (enabled.test()) {
				//已启用：绿色高亮，与种子查询器选中样式一致
				hardLightBG(0.25f, 0.7f, 0.3f);
				icon.alpha(1f);
			} else {
				bg.resetColor();
				icon.alpha(1f);
			}
		}

		@Override
		public void onClick() {
			super.onClick();
			if (!unlocked.test()) {
				sink.show(Messages.get(WndWarehouse.class, "locked_hint", label), true);
				return;
			}
			toggle.run();
			//立即刷新生成池权重，使下一局生效
			Generator.refreshUnlockables();
			if (enabled.test()) {
				sink.show(Messages.get(WndWarehouse.class, "toggle_on", label), false);
			} else {
				sink.show(Messages.get(WndWarehouse.class, "toggle_off", label), false);
			}
		}
	}

	//三态生成项：不替换 / 50% / 100%（用于 X 系列外骨骼替换 T2-T4 护甲）
	//点击图标弹出拖动条调整档位；格子颜色仍实时反映当前档位（暗红=未解锁，橙=50%，绿=100%）
	private static class SpawnCycleItem extends ScrollingGridPane.GridItem {

		private final Item item;
		private final BoolQuery unlocked;
		private final IntQuery mode;
		private final IntSetter setMode;
		private final InfoSink sink;

		SpawnCycleItem(Item item, BoolQuery unlocked, IntQuery mode, IntSetter setMode, InfoSink sink) {
			super(new ItemSprite(item));
			this.item = item;
			this.unlocked = unlocked;
			this.mode = mode;
			this.setMode = setMode;
			this.sink = sink;
		}

		@Override
		public void update() {
			super.update();
			if (!unlocked.test()) {
				//未解锁：暗红底色 + 图标半透明
				hardLightBG(0.4f, 0.2f, 0.2f);
				icon.alpha(0.4f);
			} else if (mode.test() == 2) {
				//100%：绿色高亮
				hardLightBG(0.25f, 0.7f, 0.3f);
				icon.alpha(1f);
			} else if (mode.test() == 1) {
				//50%：橙色高亮
				hardLightBG(0.8f, 0.6f, 0.2f);
				icon.alpha(1f);
			} else {
				bg.resetColor();
				icon.alpha(1f);
			}
		}

		@Override
		public void onClick() {
			super.onClick();
			if (!unlocked.test()) {
				sink.show(Messages.get(WndWarehouse.class, "locked_hint", item.name()), true);
				return;
			}
			//点击弹出拖动条，松手选定档位后写回并刷新生成池，提示显示在右框
			Game.scene().addToFront(new ExoSpawnSlider(mode.test(), setMode, sink));
		}
	}

	//X 系列外骨骼替换概率的拖动条弹窗：三档 0% / 50% / 100%，松手即写回并刷新生成池
	private static class ExoSpawnSlider extends Window {

		private static final int W = 120;
		private static final int H = 52;

		ExoSpawnSlider(int curMode, IntSetter setMode, InfoSink sink) {
			super();
			resize(W, H);

			RenderedTextBlock title = PixelScene.renderTextBlock(Messages.get(WndWarehouse.class, "exo_slider_title"), 9);
			title.hardlight(TITLE_COLOR);
			title.setPos((W - title.width()) / 2f, 2);
			add(title);

			OptionSlider slider = new OptionSlider(
					Messages.get(WndWarehouse.class, "exo_slider_label"),
					"0%", "100%", 0, 2) {
				@Override
				protected void onChange() {
					int v = getSelectedValue();
					setMode.set(v);
					//立即刷新生成池权重，使下一局生效
					Generator.refreshUnlockables();
					String key = v == 2 ? "exo_mode_full" : v == 1 ? "exo_mode_half" : "exo_mode_off";
					sink.show(Messages.get(WndWarehouse.class, key), false);
				}
			};
			slider.setSelectedValue(curMode);
			slider.setRect(4, title.bottom() + 6, W - 8, 24);
			add(slider);
		}
	}
}
