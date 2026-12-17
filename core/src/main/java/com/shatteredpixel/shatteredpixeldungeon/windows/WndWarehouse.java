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
import com.shatteredpixel.shatteredpixeldungeon.items.armor.B1Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.B2Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.X1Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.X2Armor;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.scenes.PixelScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSprite;
import com.shatteredpixel.shatteredpixeldungeon.ui.OptionSlider;
import com.shatteredpixel.shatteredpixeldungeon.ui.RedButton;
import com.shatteredpixel.shatteredpixeldungeon.ui.RenderedTextBlock;
import com.shatteredpixel.shatteredpixeldungeon.ui.ScrollingGridPane;
import com.shatteredpixel.shatteredpixeldungeon.ui.Window;
import com.watabou.noosa.Game;
import com.watabou.noosa.NinePatch;
import com.watabou.noosa.ui.Component;

//储存仓库窗口（0层）：管理已解锁道具的局内生成
//界面本身抽为可复用的 Pane 组件（查种器页签直接复用），窗口只负责按屏幕算尺寸并装下 Pane
//宽屏左右分栏（左图标网格、右操作提示），窄屏改为上下排布；窗口尺寸按屏幕可用区域自适应
//图标绿色高亮=启用/100%，橙色=50%，暗红=未解锁（与种子查询器遗物选中样式一致）
//界面上的开关/三态/拖动条只修改 Pane 内部数值，点「确认」后才统一回写 SPDSettings
public class WndWarehouse extends Window {

	//端适配基准：窗口最终尺寸由屏幕可用区域决定，小屏收缩、大屏（PC 全窗口）适度放大
	private static final int MIN_W = 110;          //最小可读宽度
	private static final int MAX_W = 320;          //宽度上限，避免在宽屏上被拉满整屏
	private static final int MIN_H = 90;
	private static final int MAX_H = 240;
	private static final int SCREEN_MARGIN = 4;    //窗口与屏幕边缘留白
	private static final int GAP = 8;              //左右分栏间隔
	private static final int STACK_BELOW = 170;    //窗口宽度低于此值时改为上下排布
	private static final int BTN_H = 18;           //确认按钮高度

	public WndWarehouse() {
		super();

		//按 uiCamera 可用区域计算窗口尺寸
		int availW = PixelScene.uiCamera.width - chrome.marginHor() - SCREEN_MARGIN * 2;
		int availH = PixelScene.uiCamera.height - chrome.marginVer() - SCREEN_MARGIN * 2;
		int width = Math.max(MIN_W, Math.min(availW, Math.min(MAX_W, Math.round(availW * 0.95f))));
		int height = Math.max(MIN_H, Math.min(availH, Math.min(MAX_H, Math.round(availH * 0.8f))));

		//含 ScrollPane 的窗口必须最先 resize
		resize(width, height);

		//窗口内容全部交给可复用组件，窗口本身只做尺寸适配的外壳
		Pane pane = new Pane();
		add(pane);
		pane.setRect(0, 0, width, height);
	}

	//仓库内容组件：内部维护待提交的生成设置，只改内部字段，点「确认」时才回写 SPDSettings
	public static class Pane extends Component {

		//界面编辑中的生成设置（构造时取 SPDSettings 当前值作为默认）
		protected boolean p90Spawn;
		protected int exoSpawnSteps;
		protected int bulletproofSpawnSteps;
		protected boolean exoT1Spawn;
		protected boolean bulletproofT1Spawn;

		private RenderedTextBlock title;      //窗口标题
		private RenderedTextBlock infoTitle;  //提示区标题
		private RenderedTextBlock infoText;   //提示文本
		private NinePatch gridBg;             //网格框
		private NinePatch infoBg;             //提示框
		private ScrollingGridPane grid;       //生成项网格
		private RedButton confirmBtn;         //确认按钮
		private boolean firstLayout = true;   //首次排布时初始化滚动位置与提示

		//网格/提示区的排布结果（layout 内计算）
		private float gridX, gridY, gridW, gridH;
		private float infoX, infoY, infoW, infoH;

		public Pane() {
			super();

			//构造时从设置读取默认值；后续界面改动只写内部字段，不回写设置
			p90Spawn = SPDSettings.p90Spawn();
			exoSpawnSteps = SPDSettings.exoSpawnSteps();
			bulletproofSpawnSteps = SPDSettings.bulletproofSpawnSteps();
			exoT1Spawn = SPDSettings.exoT1Spawn();
			bulletproofT1Spawn = SPDSettings.bulletproofT1Spawn();

			//标题（尺寸不同的容器里由 layout 居中）
			title = PixelScene.renderTextBlock(Messages.get(WndWarehouse.class, "title"), 9);
			title.hardlight(Window.TITLE_COLOR);
			add(title);

			InfoSink sink = this::setInfo;

			//网格框
			gridBg = Chrome.get(Chrome.Type.TOAST);
			add(gridBg);

			grid = new ScrollingGridPane(false);
			add(grid);
			grid.addHeader(Messages.get(WndWarehouse.class, "spawn_section"));
			//后续新增的可开关生成项在此追加一行即可（仿照 P90）
			grid.addItem(new SpawnToggleItem(new P90(),
					SPDSettings::p90Unlocked,
					() -> p90Spawn,
					() -> p90Spawn = !p90Spawn, sink));

			//护甲生成：X系列外骨骼与B系列防弹插板（均需先在机密商店购买解锁）
			grid.addHeader(Messages.get(WndWarehouse.class, "armor_section"));
			//X/B 共用 100% 替换预算：点击任一图标打开左右概率条（每格25%）
			grid.addItem(new SpawnMeterItem(new X2Armor(),
					SPDSettings::exoArmorUnlocked,
					() -> exoSpawnSteps,
					() -> openArmorSpawnWindow(sink), sink));
			grid.addItem(new SpawnMeterItem(new B2Armor(),
					SPDSettings::bulletproofUnlocked,
					() -> bulletproofSpawnSteps,
					() -> openArmorSpawnWindow(sink), sink));
			//是否用 X1 / B1 替换角色初始护甲（T1，两者互斥）
			grid.addItem(new SpawnToggleItem(new X1Armor(),
					Messages.get(WndWarehouse.class, "exo_t1_name"),
					SPDSettings::exoArmorUnlocked,
					() -> exoT1Spawn,
					() -> {
						exoT1Spawn = !exoT1Spawn;
						if (exoT1Spawn) bulletproofT1Spawn = false;
					}, sink));
			grid.addItem(new SpawnToggleItem(new B1Armor(),
					Messages.get(WndWarehouse.class, "bulletproof_t1_name"),
					SPDSettings::bulletproofUnlocked,
					() -> bulletproofT1Spawn,
					() -> {
						bulletproofT1Spawn = !bulletproofT1Spawn;
						if (bulletproofT1Spawn) exoT1Spawn = false;
					}, sink));

			//提示框：独立操作提示区（与全局日志分离）
			infoBg = Chrome.get(Chrome.Type.TOAST);
			add(infoBg);

			infoTitle = PixelScene.renderTextBlock(Messages.get(WndWarehouse.class, "info_title"), 7);
			infoTitle.hardlight(Window.TITLE_COLOR);
			add(infoTitle);

			infoText = PixelScene.renderTextBlock("", 6);
			add(infoText);

			//确认按钮：把内部数值统一回写设置
			confirmBtn = new RedButton(Messages.get(WndWarehouse.class, "confirm")) {
				@Override
				protected void onClick() {
					confirm();
				}
			};
			add(confirmBtn);
		}

		@Override
		protected void layout() {
			super.layout();

			//标题居中
			title.setPos((width - title.width()) / 2f, 2);
			float top = title.bottom() + 2;

			//确认按钮固定在底部，网格与提示区占其余空间
			confirmBtn.setRect(2, height - BTN_H - 2, width - 4, BTN_H);

			int panelH = (int) (confirmBtn.top() - top - 2);
			if (panelH < 0) panelH = 0;

			//宽屏左右分栏；窄屏上下排布，否则提示区会被挤成一行几个字
			boolean stacked = width < STACK_BELOW;

			gridX = 2;
			gridY = (int) top + 2;
			gridW = stacked ? width - 4 : Math.round((width - GAP - 4) * 0.6f);
			gridH = stacked ? Math.max(40, Math.round(panelH * 0.58f)) - 4 : panelH - 4;
			if (gridH < 0) gridH = 0;

			infoX = stacked ? 0 : gridX + gridW + 6;
			infoY = stacked ? gridY + gridH + 6 : (int) top;
			infoW = stacked ? width : width - infoX - 2;
			infoH = stacked ? confirmBtn.top() - infoY - 2 : panelH;
			if (infoH < 0) infoH = 0;

			//网格框
			gridBg.x = gridX - 2;
			gridBg.y = gridY - 2;
			gridBg.size(gridW + 4, gridH + 4);

			grid.setRect(gridX, gridY, gridW, gridH);
			if (firstLayout) {
				firstLayout = false;
				grid.scrollTo(0, 0);
				//初始显示操作指引
				setInfo(Messages.get(WndWarehouse.class, "hint"), false);
			}

			//提示框
			infoBg.x = infoX;
			infoBg.y = infoY;
			infoBg.size(infoW, infoH);

			infoTitle.setPos(infoX + (infoW - infoTitle.width()) / 2f, infoY + 2);
			infoText.setPos(infoX + 3, infoTitle.bottom() + 2);
			infoText.maxWidth(Math.max(1, (int) infoW - 6));
		}

		//更新提示框；warn=true 用警示红（如未解锁），否则用默认亮色
		private void setInfo(String msg, boolean warn) {
			infoText.text(msg);
			if (warn) {
				infoText.hardlight(0xFF8080);
			} else {
				infoText.resetColor();
			}
		}

		//打开 X/B 共用的替换概率条窗口；两边的档位变化在窗口内互相约束
		private void openArmorSpawnWindow(InfoSink sink) {
			Game.scene().addToFront(new ArmorSpawnWindow(
					exoSpawnSteps, bulletproofSpawnSteps,
					SPDSettings.exoArmorUnlocked(), SPDSettings.bulletproofUnlocked(),
					(x, b) -> {
						exoSpawnSteps = x;
						bulletproofSpawnSteps = b;
					}, sink));
		}

		//把界面上的内部数值统一回写到设置，并通知复用方刷新
		protected void confirm() {
			SPDSettings.p90Spawn(p90Spawn);
			SPDSettings.exoSpawnSteps(exoSpawnSteps);
			SPDSettings.bulletproofSpawnSteps(bulletproofSpawnSteps);
			SPDSettings.exoT1Spawn(exoT1Spawn);
			SPDSettings.bulletproofT1Spawn(bulletproofT1Spawn);
			//立即刷新生成池权重，使下一局（或后续查种）生效
			Generator.refreshUnlockables();
			setInfo(Messages.get(WndWarehouse.class, "saved"), false);
			onConfirm();
		}

		//复用方覆写：例如查种器在确认后重建物品页、过滤已选清单
		protected void onConfirm() {
		}
	}

	private interface BoolQuery { boolean test(); }    // 替代 API 24 的 BooleanSupplier
	private interface IntQuery { int test(); }         // 无参整数回调（兼容 minSdk 19）
	private interface SpawnSink { void set(int x, int b); } // 左右概率条写回（X,B）
	private interface InfoSink { void show(String msg, boolean warn); } // 右框提示接收器

	//单个生成开关格：未解锁时暗红底+半透明图标；已解锁后点击切换，启用时绿色高亮
	//只修改 Pane 的内部字段，不直接写 SPDSettings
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
			//生成池在点「确认」时才刷新，这里只反馈界面状态
			if (enabled.test()) {
				sink.show(Messages.get(WndWarehouse.class, "toggle_on", label), false);
			} else {
				sink.show(Messages.get(WndWarehouse.class, "toggle_off", label), false);
			}
		}
	}

	//替换概率项：用于 X 系列外骨骼 / B 系列防弹插板（0-4 档，每档 25%）
	//点击图标弹出左右两条概率条；格子颜色实时反映各自档位（暗红=未解锁，橙=有替换，绿=100%）
	private static class SpawnMeterItem extends ScrollingGridPane.GridItem {

		private final Item item;
		private final BoolQuery unlocked;
		private final IntQuery steps;
		private final Runnable open;
		private final InfoSink sink;

		SpawnMeterItem(Item item, BoolQuery unlocked, IntQuery steps, Runnable open, InfoSink sink) {
			super(new ItemSprite(item));
			this.item = item;
			this.unlocked = unlocked;
			this.steps = steps;
			this.open = open;
			this.sink = sink;
		}

		@Override
		public void update() {
			super.update();
			if (!unlocked.test()) {
				//未解锁：暗红底色 + 图标半透明
				hardLightBG(0.4f, 0.2f, 0.2f);
				icon.alpha(0.4f);
			} else if (steps.test() >= 4) {
				//100%：绿色高亮
				hardLightBG(0.25f, 0.7f, 0.3f);
				icon.alpha(1f);
			} else if (steps.test() > 0) {
				//部分替换：橙色高亮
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
			//打开左右概率条窗口，松手选定档位后只写回 Pane 内部字段
			open.run();
		}
	}

	//X/B 替换概率条弹窗：左侧 X 外骨骼、右侧 B 防弹插板，各 0-4 档（每档 25%）
	//两者共用 100% 替换预算：一侧提高时另一侧自动压低，总和不超过 4 档
	private static class ArmorSpawnWindow extends Window {

		private static final int W = 168;
		private static final int H = 82;
		private static final int STEPS = 4;

		ArmorSpawnWindow(int curX, int curB, boolean xUnlocked, boolean bUnlocked,
						 SpawnSink onChanged, InfoSink info) {
			super();
			//端适配：窄屏时收缩到可用宽度
			int width = Math.min(W, PixelScene.uiCamera.width - chrome.marginHor() - 8);
			resize(width, H);

			RenderedTextBlock title = PixelScene.renderTextBlock(Messages.get(WndWarehouse.class, "armor_spawn_title"), 9);
			title.hardlight(TITLE_COLOR);
			title.setPos((width - title.width()) / 2f, 2);
			add(title);

			RenderedTextBlock summary = PixelScene.renderTextBlock(summaryText(curX, curB), 6);
			summary.setPos(4, title.bottom() + 2);
			summary.maxWidth(width - 8);
			add(summary);

			int sliderW = (width - 12) / 2;
			int sliderY = (int) summary.bottom() + 3;
			OptionSlider[] sliders = new OptionSlider[2];

			sliders[0] = new OptionSlider(
					Messages.get(WndWarehouse.class, xUnlocked ? "armor_spawn_x" : "armor_spawn_x_locked"),
					"0%", "100%", 0, STEPS) {
				@Override
				protected void onChange() {
					int x = getSelectedValue();
					int b = Math.min(sliders[1].getSelectedValue(), STEPS - x);
					sliders[1].setSelectedValue(b);
					onChanged.set(x, b);
					summary.text(summaryText(x, b));
				}
			};
			sliders[1] = new OptionSlider(
					Messages.get(WndWarehouse.class, bUnlocked ? "armor_spawn_b" : "armor_spawn_b_locked"),
					"0%", "100%", 0, STEPS) {
				@Override
				protected void onChange() {
					int b = getSelectedValue();
					int x = Math.min(sliders[0].getSelectedValue(), STEPS - b);
					sliders[0].setSelectedValue(x);
					onChanged.set(x, b);
					summary.text(summaryText(x, b));
				}
			};

			sliders[0].setSelectedValue(curX);
			sliders[1].setSelectedValue(curB);
			sliders[0].setRect(4, sliderY, sliderW, 32);
			sliders[1].setRect(8 + sliderW, sliderY, sliderW, 32);
			if (!xUnlocked) sliders[0].active = false;
			if (!bUnlocked) sliders[1].active = false;
			add(sliders[0]);
			add(sliders[1]);

			RenderedTextBlock hint = PixelScene.renderTextBlock(
					Messages.get(WndWarehouse.class, "armor_spawn_hint"), 6);
			hint.hardlight(0xFFC846);
			hint.setPos(4, sliders[0].bottom() + 2);
			hint.maxWidth(width - 8);
			add(hint);

			info.show(summaryText(curX, curB), false);
		}

		private static String summaryText(int x, int b) {
			return Messages.format(Messages.get(WndWarehouse.class, "armor_spawn_summary"),
					x * 25, b * 25, (STEPS - x - b) * 25);
		}
	}
}
