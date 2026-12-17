package com.shatteredpixel.shatteredpixeldungeon.custom.seedfinder;

import com.shatteredpixel.shatteredpixeldungeon.Challenges;
import com.shatteredpixel.shatteredpixeldungeon.Chrome;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.GamesInProgress;
import com.shatteredpixel.shatteredpixeldungeon.GirlsFrontlinePixelDungeon;
import com.shatteredpixel.shatteredpixeldungeon.SPDSettings;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.HeroClass;
import com.shatteredpixel.shatteredpixeldungeon.custom.seedfinder.Holder.ArmorHolder;
import com.shatteredpixel.shatteredpixeldungeon.custom.seedfinder.Holder.MeleeWeaponHolder;
import com.shatteredpixel.shatteredpixeldungeon.custom.seedfinder.Holder.MissileWeaponHolder;
import com.shatteredpixel.shatteredpixeldungeon.custom.seedfinder.Holder.WeaponHolder;
import com.shatteredpixel.shatteredpixeldungeon.custom.utils.Constants;
import com.shatteredpixel.shatteredpixeldungeon.items.ColorItem;
import com.shatteredpixel.shatteredpixeldungeon.items.Generator;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.B1Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.B2Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.B3Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.B4Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.BArmor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.PlateArmor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.X1Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.X2Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.X3Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.X4Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.XArmor;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.Artifact;
import com.shatteredpixel.shatteredpixeldungeon.items.food.Maccol;
import com.shatteredpixel.shatteredpixeldungeon.items.food.SaltyZongzi;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.Ring;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.Trinket;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.TrinketCatalyst;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.Wand;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Weapon;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.MeleeWeapon;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.SMG.P90;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.MissileWeapon;
import com.shatteredpixel.shatteredpixeldungeon.journal.Catalog;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.scenes.PixelScene;
import com.shatteredpixel.shatteredpixeldungeon.scenes.SecondTitleScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.shatteredpixel.shatteredpixeldungeon.ui.Archs;
import com.shatteredpixel.shatteredpixeldungeon.ui.ExitButton;
import com.shatteredpixel.shatteredpixeldungeon.ui.Icons;
import com.shatteredpixel.shatteredpixeldungeon.ui.OptionSlider;
import com.shatteredpixel.shatteredpixeldungeon.ui.RedButton;
import com.shatteredpixel.shatteredpixeldungeon.ui.RenderedTextBlock;
import com.shatteredpixel.shatteredpixeldungeon.ui.ScrollPane;
import com.shatteredpixel.shatteredpixeldungeon.ui.ScrollingGridPane;
import com.shatteredpixel.shatteredpixeldungeon.ui.StyledButton;
import com.shatteredpixel.shatteredpixeldungeon.ui.Window;
import com.shatteredpixel.shatteredpixeldungeon.ui.WndTextInput;
import com.shatteredpixel.shatteredpixeldungeon.utils.DungeonSeed;
import com.shatteredpixel.shatteredpixeldungeon.windows.IconTitle;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndJournal;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndOptions;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndRanking;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndSettings;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndStartGame;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndTabbed;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndWarehouse;
import com.watabou.noosa.Camera;
import com.watabou.noosa.Game;
import com.watabou.noosa.Image;
import com.watabou.noosa.PointerArea;
import com.watabou.noosa.ui.Component;
import com.watabou.utils.DeviceCompat;
import com.watabou.utils.Reflection;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;

public class SeedFindScene extends PixelScene {
    public static String seedCode = "";
    private static final ArrayList<Item> wantedItems = new ArrayList<>();
    public static Item wand1;
    public static Item wand2;
    public static Item impReward;
    public static HeroClass currentHero = HeroClass.NONE;
    public static int currentFloor = Constants.MAX_DEPTH;
    public void create() {
        super.create();

        int w = Camera.main.width;
        int h = Camera.main.height;

        Archs archs = new Archs();
        archs.setSize(w, h);
        add(archs);

        INSTANCE = this;

        HeroClass heroClass = GamesInProgress.selectedClass;
        GamesInProgress.selectedClass = currentHero;
        Dungeon.init("");
        GamesInProgress.selectedClass = heroClass;

        addToFront(mainWindow = new WndFinder());

        buildSearchView();

        addExitButton();
    }

    // ======================== 搜索结果视图（scene 级，盖住 WndFinder） ========================
    private RenderedTextBlock currentSeedText;
    private ScrollPane resultScroll;
    private Component resultContent;
    private boolean searchViewVisible = false;
    private float seedDisplayCooldown = 0f;

    private void buildSearchView() {
        currentSeedText = PixelScene.renderTextBlock("", 6);
        currentSeedText.hardlight(0xFFFFFF);
        currentSeedText.visible = false;
        add(currentSeedText);

        resultContent = new Component();
        resultScroll = new ScrollPane(resultContent);
        resultScroll.visible = false;
        resultScroll.active = false;
        add(resultScroll);
    }

    // 关闭 Tab（隐藏 WndFinder），显示搜索视图（全屏，与 GitHub 版一致）
    private void showSearchView() {
        searchViewVisible = true;
        mainWindow.visible = false;
        mainWindow.active = false;

        float screenW = Camera.main.width;
        float screenH = Camera.main.height;
        float contentW = Math.min(120, screenW);

        float cx = (screenW - contentW) / 2f;

        currentSeedText.maxWidth((int) contentW);
        currentSeedText.text("正在查找……");
        currentSeedText.setRect(cx, 12, contentW, 0);
        currentSeedText.visible = true;

        resultContent.clear();
        resultContent.setSize(contentW, 0);
        float top = currentSeedText.bottom() + 2;
        resultScroll.setRect(cx, top, contentW, screenH - top);
        resultScroll.visible = true;
        resultScroll.active = true;
        resultScroll.scrollTo(0, 0);
    }

    // 显示查找结果（纯文本回退视图：NONE / 无楼层数据 / 关闭 Tab 窗后）
    private void showSearchResult(String body) {
        if (!searchViewVisible) return;
        searchDone = true;
        // 查询结束，清掉“正在查找……”状态文本
        currentSeedText.text("");
        currentSeedText.visible = false;

        resultContent.clear();
        CreditsBlock txt = new CreditsBlock(true, Window.TITLE_COLOR, body);
        resultContent.add(txt);
        float contentW = Math.min(120, (float) Camera.main.width);
        txt.setRect(0, 0, contentW, 0);
        resultContent.setSize(contentW, txt.bottom() + 4);
        resultScroll.scrollTo(0, 0);
    }

    // ======================== 结果 Tab 弹窗 ========================
    private static final class ResultTab {
        final String title;
        final String body;
        final boolean overview; // 总览页带复制按钮

        ResultTab(String title, String body, boolean overview) {
            this.title = title;
            this.body = body;
            this.overview = overview;
        }
    }

    // 楼层分组：每 5 层一页；31 层并入 26-30 页；25/1 属于 21-25 页
    private void buildResultTabs(SeedFinder seedFinder) {
        resultTabs = new ArrayList<>();
        StringBuilder ov = new StringBuilder();
        // 压力测试：把吞吐量统计放在总览页顶部
        if (seedFinder.stressReport != null)
            ov.append(seedFinder.stressReport).append("\n\n");
        //完成SeedFinder的交换
        if (seedFinder.seedWandSwapped) {
            Item wand = wand1;
            wand1 = wand2;
            wand2 = wand;
        }
        // 总览页：各需求物品所在楼层
        boolean[] itemsFound = new boolean[seedFinder.wantedArr.length];
        // 已占用的实际物品：同一件物品只能对应一个需求下标，
        // 否则同名的两个目标会重复匹配到同一件物品，楼层全部显示成同一层
        HashSet<Item> usedItems = new HashSet<>();
        //与 SeedFinder.buildMatchIndex 同一顺序推进：每个需求的每个复制品对应一个 wantedArr 下标
        int wantedIndex = 0;
        for (Item item : seedFinder.wantedItems) {
            if (item instanceof Trinket)
                item = new TrinketCatalyst();
            StringBuilder fl = new StringBuilder();
            for (int i = 0; i < item.quantity(); i++) {
                for (SeedFinder.FloorData fd : seedFinder.lastFloors)
                    if (floorHas(seedFinder, fd, item, wantedIndex, itemsFound, usedItems)) {
                        if (fl.length() > 0) fl.append("、");
                        fl.append(fd.title);
                    }
                wantedIndex++;
            }
            ov.append(item).append("：");
            if (fl.length() > 0) ov.append(fl).append(" 楼");
            else ov.append("未找到");
            ov.append("\n\n");
        }
        //已完成产生楼层的检查，恢复
        if (seedFinder.seedWandSwapped) {
            Item wand = wand1;
            wand1 = wand2;
            wand2 = wand;
        }
        ov.append("饰品序列：\n");
        for (int i = 0; i < seedFinder.lastTrinketSequence.size(); i++) {
            if (i % 5 == 4)
                ov.append("\n");
            ov.append(seedFinder.lastTrinketSequence.get(i)).append("、");
        }

        ov.append("\n");
        resultTabs.add(new ResultTab("总览", ov.toString(), true));
        StringBuilder[] groupText = new StringBuilder[6];
        for (SeedFinder.FloorData fd : seedFinder.lastFloors) {
            int g = Math.min(5, (fd.depth - 1) / 5);
            if (groupText[g] == null) groupText[g] = new StringBuilder();
            groupText[g].append(fd.text);
        }
        String[] titles = {"1-5", "6-10", "11-15", "16-20", "21-25", "26-30"};
        for (int g = 0; g < 6; g++)
            if (groupText[g] != null)
                resultTabs.add(new ResultTab(titles[g], groupText[g].toString(), false));
    }

    private static boolean floorHas(SeedFinder seedFinder, SeedFinder.FloorData fd, Item item, int wantedIndex,
                                    boolean[] itemFound, HashSet<Item> usedItems) {
        if (fd.impRewards != null) {
            //宝库始终只能带走一件
            if (!seedFinder.impSelect)
                return false;

            if (impReward != null && item != impReward
                    || wand2 != null && item != wand2)
                return false;
            for (Item i : fd.impRewards)
                if (!usedItems.contains(i) && seedFinder.tryMatchAt(wantedIndex, i, itemFound)) {
                    usedItems.add(i);
                    return seedFinder.impSelect = true;
                }
        }
        for (SeedFinder.HeapItem hi : fd.heapItems)
            if (!usedItems.contains(hi.item) && seedFinder.tryMatchAt(wantedIndex, hi.item, itemFound)) {
                usedItems.add(hi.item);
                return true;
            }

        if (fd.ghostRewards != null && !seedFinder.ghostSelect)
            for (Item i : fd.ghostRewards)
                if (!usedItems.contains(i) && seedFinder.tryMatchAt(wantedIndex, i, itemFound)) {
                    usedItems.add(i);
                    return seedFinder.ghostSelect = true;
                }

        if (fd.wandmakerRewards != null && !seedFinder.wandmakerSelect) {
            if (wand1 != null && item != wand1)
                return false;
            for (Item i : fd.wandmakerRewards)
                if (!usedItems.contains(i) && seedFinder.tryMatchAt(wantedIndex, i, itemFound)) {
                    usedItems.add(i);
                    return seedFinder.wandmakerSelect = true;
                }
        }

        return false;
    }

    private void showResultSheet(int sheet) {
        if (curResultWnd != null) {
            curResultWnd.hide();
            curResultWnd = null;
        }
        resultScroll.visible = false;
        resultScroll.active = false;
        currentSeedText.visible = false;
        curResultWnd = new WndResult(sheet);
        GirlsFrontlinePixelDungeon.scene().addToFront(curResultWnd);
        //Window 的全屏 blocker 会拦截其点击，退出按钮须重新提到最上层
        exitButton.killAndErase();
        exitButton.destroy();
        addExitButton();
    }

    // 楼层文本页：ScrollPane + 高亮楼层头
    private ScrollPane textPage(String body, float w) {
        Component content = new Component();
        RenderedTextBlock txt = PixelScene.renderTextBlock(body, 6);
        txt.setHightlighting(true, Window.TITLE_COLOR);
        txt.maxWidth((int) w - 4);
        content.add(txt);
        txt.setPos(1, 1);
        content.setSize(w, txt.height() + 2);
        ScrollPane sp = new ScrollPane(content);
        sp.scrollTo(0, 0);
        return sp;
    }

    // 总览页：物品→楼层列表 + 复制按钮
    // setRect 必须延迟到 layout()：此时页面尚未加入窗口，父链上没有 camera，
    // 而 ScrollPane.layout 依赖 camera() 做 cameraToScreen，提前 setRect 会 NPE
    private Component overviewPage(final String body, final float w) {
        return new Component() {
            final ScrollPane sp;
            final RenderedTextBlock seedLabel;
            final RedButton copyBtn;

            {
                Component scrollContent = new Component();
                RenderedTextBlock txt = PixelScene.renderTextBlock(body, 6);
                txt.setHightlighting(true, Window.TITLE_COLOR);
                txt.maxWidth((int) w - 4);
                scrollContent.add(txt);
                txt.setPos(1, 1);
                scrollContent.setSize(w, txt.height() + 2);
                sp = new ScrollPane(scrollContent);
                add(sp);

                seedLabel = PixelScene.renderTextBlock("种子码：" + SeedFindScene.seedCode, 8);
                seedLabel.hardlight(Window.TITLE_COLOR);
                seedLabel.maxWidth((int) w - 2);
                add(seedLabel);

                copyBtn = new RedButton("复制种子码") {
                    @Override
                    protected void onClick() {
                        confirmCopySeed();
                    }
                };
                copyBtn.icon(Icons.RENAME_ON.get());
                add(copyBtn);
            }

            @Override
            protected void layout() {
                sp.setRect(0, 0, width, height - 33);
                sp.scrollTo(0, 0);
                seedLabel.setPos(1, height - 31);
                copyBtn.setRect(1, height - 20, width - 2, 18);
            }
        };
    }

    private void confirmCopySeed() {
        if (SeedFindScene.seedCode != null && !SeedFindScene.seedCode.isEmpty()) {
            addToFront(new WndOptions(new Image(new ItemSprite(ItemSpriteSheet.SEED_HOLDER)),
                    Messages.get(WndSettings.class, "copy_title"),
                    Messages.get(WndSettings.class, "copy_body"),
                    Messages.get(WndSettings.class, "copy_yes"),
                    Messages.get(WndSettings.class, "copy_no")) {
                @Override
                protected void onSelect(int index) {
                    if (index == 0) SPDSettings.seedCode(SeedFindScene.seedCode);
                }
            });
        }
    }

    private class WndResult extends WndTabbed {
        WndResult(final int sheet) {
            super();
            int winW = PixelScene.landscape() ? WndJournal.WIDTH_L : WndJournal.WIDTH_P;
            int winH = PixelScene.landscape() ? WndJournal.HEIGHT_L : WndJournal.HEIGHT_P;
            resize(winW, winH);

            int sheets = (resultTabs.size() + TABS_PER_WINDOW - 1) / TABS_PER_WINDOW;
            boolean nav = sheets > 1;
            float pageH = winH - (nav ? 18 : 0);

            int first = sheet * TABS_PER_WINDOW;
            int last = Math.min(resultTabs.size(), first + TABS_PER_WINDOW);
            final Component[] pages = new Component[last - first];
            int n = 0;
            for (int i = first; i < last; i++, n++) {
                final ResultTab rt = resultTabs.get(i);
                final int idx = n;
                Component page = rt.overview
                        ? overviewPage(rt.body, winW)
                        : textPage(rt.body, winW);
                pages[n] = page;
                add(page);
                page.setRect(0, 0, winW, pageH);
                Tab tab = new LabeledTab(rt.title) {
                    @Override
                    protected void select(boolean value) {
                        super.select(value);
                        pages[idx].active = pages[idx].visible = value;
                    }
                };
                add(tab);
            }
            layoutTabs();
            for (int i = 1; i < pages.length; i++) {
                pages[i].visible = pages[i].active = false;
            }
            select(0);

            // 多弹窗导航：每弹窗最多 5 页
            if (nav) {
                float by = winH - 16;
                if (sheet > 0) {
                    StyledButton prev = new StyledButton(Chrome.Type.GEM, "◀", 7) {
                        @Override
                        protected void onClick() {
                            showResultSheet(sheet - 1);
                        }
                    };
                    add(prev);
                    prev.setRect(1, by, 20, 15);
                }
                if (sheet < sheets - 1) {
                    StyledButton next = new StyledButton(Chrome.Type.GEM, "▶", 7) {
                        @Override
                        protected void onClick() {
                            showResultSheet(sheet + 1);
                        }
                    };
                    add(next);
                    next.setRect(winW - 21, by, 20, 15);
                }
                RenderedTextBlock pl = PixelScene.renderTextBlock((sheet + 1) + " / " + sheets, 7);
                pl.hardlight(0xFFFFFF);
                add(pl);
                pl.setPos((winW - pl.width()) / 2f, by + 4);
            }
        }

        // 点击窗口外不关闭，统一走 Scene 右上角退出
        @Override
        public void onBackPressed() {
        }
    }

    private ExitButton exitButton;

    private void addExitButton() {
        exitButton = new ExitButton() {
            @Override
            public void onClick() {
                exitScene();
            }
        };
        exitButton.setPos((float) Camera.main.width - exitButton.width(), 0);
        addToFront(exitButton);
    }

    // 退出查种器：从0层电脑进入则读档返回0层，否则返回第二标题页
    private void exitScene() {
        stopSearch();
        if (com.shatteredpixel.shatteredpixeldungeon.windows.WndComputer.launchedFromGame) {
            com.shatteredpixel.shatteredpixeldungeon.windows.WndComputer.backFromComputerApp();
        } else {
            GirlsFrontlinePixelDungeon.switchNoFade(SecondTitleScene.class);
        }
    }

    @Override
    protected void onBackPressed() {
        exitScene();
    }

    // 挑战文本（始终过滤 TEST_MODE，种子查找不允许测试模式）
    private static String challengeText() {
        StringBuilder sb = new StringBuilder();
        boolean first = true;
        for (int i = 0; i < Challenges.NAME_IDS.length; i++) {
            if (Challenges.MASKS[i] == Challenges.TEST_MODE) continue;
            if ((SPDSettings.challenges() & Challenges.MASKS[i]) != 0) {
                if (!first) sb.append("、");
                sb.append(Messages.titleCase(Messages.get(Challenges.class, Challenges.NAME_IDS[i])));
                first = false;
            }
        }
        if (first) sb.append("无");
        return sb.toString();
    }

    private volatile boolean stopThread = false;

    // ===== 查找状态（后台线程写 / 渲染线程读） =====
    private SeedFinder activeFinder;
    private long searchStartMs;
    private volatile boolean searchDone;

    // ===== 结果 Tab 弹窗 =====
    private static final int TABS_PER_WINDOW = 5;
    private ArrayList<ResultTab> resultTabs;
    private Window curResultWnd;

    private static final int BTN_H = 16;
    // 压力测试时长上限：200 秒
    private static final long STRESS_TEST_MS = 200_000L;
    private static void addWantedItem(Item item) {
        wantedItems.add(item);
        if (item.level() >= 4 || meleeT1.contains(item.getClass()))
            impReward = item;
        else if (item.level() == 3) {
            if (item instanceof Ring)
                impReward = item;
            else if (item instanceof Wand) {
                if (wand1 == null)
                    wand1 = item;
                else
                    wand2 = item;
            }
        }
        Collections.sort(wantedItems, itemComparator);
    }
    private static void removeItem(Item item) {
        wantedItems.remove(item);
        if (wand1 == item) {
            wand1 = wand2;
            wand2 = null;
        }
        else if (wand2 == item)
            wand2 = null;
        else if (impReward == item)
            impReward = null;
        Collections.sort(wantedItems, itemComparator);
    }
    public static final Comparator<Item> itemComparator = new Comparator<Item>() {
        @Override
        public int compare( Item lhs, Item rhs ) {
            return rhs.trueLevel() - lhs.trueLevel();
        }
    };
    private static boolean hasImpReward() {
        //无法进入宝库的楼层，实际等效已选择了宝库奖励，所以在此合并。
        return currentFloor < 17 || wand2 != null || impReward != null;
    }

    //P90 是否进入生成池：需在机密商店永久解锁，且在 0 层仓库开启生成开关
    private static boolean p90InPool() {
        return SPDSettings.p90Unlocked() && SPDSettings.p90Spawn();
    }

    //X 系列外骨骼（X2-X4）是否进入生成池：需永久解锁且替换比例不为 0
    private static boolean exoInPool() {
        return SPDSettings.exoArmorUnlocked() && SPDSettings.exoSpawnSteps() > 0;
    }

    //B 系列防弹插板（B2-B4）是否进入生成池：需永久解锁且替换比例不为 0
    private static boolean bulletproofInPool() {
        return SPDSettings.bulletproofUnlocked() && SPDSettings.bulletproofSpawnSteps() > 0;
    }

    //候选物品是否在当前生成池内（P90 常态权重为 0，需按仓库开关决定）
    private static boolean inSpawnPool(Class<?> cls) {
        return cls != P90.class || p90InPool();
    }

    //已选外骨骼是否仍可能产出：X1 走初始护甲开关，X2-X4 走替换比例
    private static boolean exoItemInPool(XArmor armor) {
        if (!SPDSettings.exoArmorUnlocked())
            return false;
        return armor instanceof X1Armor ? SPDSettings.exoT1Spawn() : SPDSettings.exoSpawnSteps() > 0;
    }

    //已选防弹插板是否仍可能产出：B1 走初始护甲开关，B2-B4 走替换比例
    private static boolean bulletproofItemInPool(BArmor armor) {
        if (!SPDSettings.bulletproofUnlocked())
            return false;
        return armor instanceof B1Armor ? SPDSettings.bulletproofT1Spawn() : SPDSettings.bulletproofSpawnSteps() > 0;
    }

    // ======================== 新窗口（仅第一页实现，其余留空） ========================
    private final class WndFinder extends WndTabbed {
        private static final int TAB_RESERVE = 18; //页签栏占用高度，避免内容被遮挡
        private final int winW;
        private final int winH;
        private final Component[] pages = new Component[6];
        private final Tab[] tabs = new Tab[6];
        private RedButton testBtn;
        private RenderedTextBlock page1Info;

        WndFinder() {
            super();

            winW = PixelScene.landscape() ? WndJournal.WIDTH_L : WndJournal.WIDTH_P;
            winH = PixelScene.landscape() ? WndJournal.HEIGHT_L : WndJournal.HEIGHT_P;

            // 含 ScrollPane 的窗口必须最先 resize
            resize(winW, winH);

            // ---- 六个页签，initPage 内部同时添加页和 Tab ----
            initPage(0, settingPage(),       Icons.get(Icons.PREFS));
            initPage(1, equipmentPane(),     new ItemSprite(ItemSpriteSheet.WEAPON_HOLDER));
            initPage(2, stackablePage(),     new ItemSprite(ItemSpriteSheet.POTION_HOLDER));
            initPage(3, listPage(),          Icons.get(Icons.BACKPACK));
            initPage(4, startFindingPane(),  Icons.get(Icons.TARGET));
            initPage(5, warehousePage(),     new ItemSprite(ItemSpriteSheet.CHEST));
            //仓库页底部有确认按钮，需为页签栏预留高度，否则按钮会被页签遮挡而点不到
            pages[5].setRect(0, 0, winW, winH - TAB_RESERVE);

            layoutTabs();
            // 初始只显示第一页（select(0) 仅对 tab[0] 调 select(true)，其余需手动隐藏）
            for (int i = 1; i < pages.length; i++) {
                pages[i].visible = pages[i].active = false;
            }
            select(0);
        }

        private void initPage(final int index, Component page, Image tabIcon) {
            pages[index] = page;
            add(page);
            page.setRect(0, 0, winW, winH);
            Tab tab = new IconTab(tabIcon) {
                @Override
                protected void select(boolean value) {
                    super.select(value);
                    pages[index].active = pages[index].visible = value;
                }
            };
            tabs[index] = tab;
            add(tab);
        }

        @Override
        public void update() {
            super.update();
            boolean heroReady = currentHero != HeroClass.NONE;
            boolean hasItems = !wantedItems.isEmpty();
            tabs[1].active = heroReady;
            tabs[2].active = heroReady;
            tabs[3].active = heroReady;
            tabs[4].active = heroReady && hasItems;
            if (testBtn != null) testBtn.enable(heroReady);
        }

        //第一页设置
        private Component settingPage() {
            ScrollPane pane = new ScrollPane(new Component());
            Component root = pane.content();
            float w = winW - 4;
            final float GAP = 2;

            RenderedTextBlock title = PixelScene.renderTextBlock("当前设置", 9);
            title.hardlight(TITLE_COLOR);
            root.add(title);
            title.setPos(2, 1);

            float pos = 13;
            page1Info = PixelScene.renderTextBlock("", 6);
            root.add(page1Info);
            page1Info.setRect(2, pos, w, 40);
            refreshPage1Info();
            pos = page1Info.bottom() + GAP;

            RenderedTextBlock hint = PixelScene.renderTextBlock(
                    "「设置」选择角色、最深楼层与挑战；「测试种子」以当前角色、最深楼层、挑战列出物品清单。", 6);
            root.add(hint);
            hint.maxWidth((int) w);
            hint.setRect(2, pos, w, 32);
            pos = hint.bottom() + GAP;

            RedButton settingsBtn = new RedButton("设置（角色 / 最深楼层 / 挑战）", 8) {
                @Override
                protected void onClick() {
                    GirlsFrontlinePixelDungeon.scene().addToFront(new WndFinderSettings());
                }
            };
            settingsBtn.icon(Icons.get(Icons.PREFS));
            root.add(settingsBtn);
            settingsBtn.setRect(2, pos, w, 18);
            pos = settingsBtn.bottom() + GAP;

            testBtn = new RedButton("测试种子（输入种子码直接生成）", 8) {
                @Override
                protected void onClick() {
                    GirlsFrontlinePixelDungeon.scene().addToFront(
                            new WndTextInput(
                                    Messages.get(WndStartGame.class, "set_seed_title"),
                                    Messages.get(WndStartGame.class, "set_seed_desc"),
                                    SPDSettings.seedCode(),
                                    20,
                                    false,
                                    Messages.get(WndStartGame.class, "set_seed_confirm"),
                                    Messages.get(WndStartGame.class, "set_seed_cancel")
                            ) {
                                @Override
                                public void onSelect(boolean check, String text) {
                                    if (check) {
                                        seedCode = DungeonSeed.formatText(text);
                                        startTestSeed();
                                    }
                                }
                            }
                    );
                }
            };
            testBtn.icon(new ItemSprite(ItemSpriteSheet.SEED_SUNGRASS));
            root.add(testBtn);
            testBtn.setRect(2, pos, w, 18);
            pos = testBtn.bottom() + GAP;

            // 有查种错误记录或debug状态下显示入口，避免正常游戏无记录时占用第一页空间
            if (DeviceCompat.isDebug() || SeedFinderErrorLog.hasEntries()) {
                RedButton errorBtn = new RedButton("查种错误记录", 7) {
                    @Override
                    protected void onClick() {
                        GirlsFrontlinePixelDungeon.scene().addToFront(new WndSeedFinderErrors());
                    }
                };
                errorBtn.icon(Icons.get(Icons.WARNING));
                root.add(errorBtn);
                errorBtn.setRect(2, pos, w, 18);
                pos = errorBtn.bottom() + GAP;
            }

            RedButton notice = new RedButton("注意事项", 7) {
                @Override
                protected void onClick() {
                    GirlsFrontlinePixelDungeon.scene().addToFront(new WndNotice());
                }
            };
            root.add(notice);
            notice.setRect(2, pos, w, 18);
            pos = notice.bottom() + GAP;

            // 内容尺寸必须显式设置，ScrollPane 依据 content 的高度判断能否滚动
            root.setSize(winW, pos);

            pane.scrollTo(0, 0);
            return pane;
        }

        private void refreshPage1Info() {
            if (page1Info == null) return;
            page1Info.text(
                    "角色：" + Messages.capitalize(currentHero.title()) + "\n"
                            + "最深楼层：" + currentFloor + "\n"
                            + "挑战：" + challengeText(), winW);
        }

        //第二页装备
        @SuppressWarnings("unchecked")
        private Component equipmentPane() {
            ArrayList<ItemGroup> groups = new ArrayList<>();

            ItemGroup g;
            g = new ItemGroup("任意武器");
            g.items.add(Holder.WeaponHolder.class);
            g.items.add(Holder.MeleeWeaponHolder.class);
            g.items.add(Holder.MissileWeaponHolder.class);
            groups.add(g);

            // 2-6阶近战武器
            Generator.Category category;
            for (int t = 0; t < Generator.wepTiers.length; t++) {
                category = Generator.wepTiers[t];
                g = new ItemGroup(Catalog.valueOf("MELEE_WEAPONS_T" + (t + 1)).title());
                g.items.add(Holder.meleeHolder[t]);
                for (int i = 0; i < category.classes.length; i++)
                    //P90 常态权重为 0，需按 0 层仓库的生成开关决定是否列入候选
                    if (category.probs[i] >= 0f && inSpawnPool(category.classes[i]))
                        g.items.add((Class<? extends Item>) category.classes[i]);
                groups.add(g);
            }

            // 2-5阶投掷武器
            for (int t = 1; t < Generator.misTiers.length; t++) {
                category = Generator.misTiers[t];
                g = new ItemGroup((t + 1) + "阶" + Catalog.MISSILE_WEAPONS.title());
                g.items.add(Holder.missileHolder[t]);
                for (int i = 0; i < category.classes.length; i++)
                    if (category.probs[i] >= 0f)
                        g.items.add((Class<? extends Item>) category.classes[i]);
                groups.add(g);
            }

            // 2-5阶护甲
            category = Generator.Category.ARMOR;
            g = new ItemGroup(Catalog.ARMOR.title());
            g.items.add(Holder.ArmorHolder.class);
            for (int i = 0; i < category.classes.length; i++)
                if (category.probs[i] >= 0f)
                    g.items.add((Class<? extends Item>) category.classes[i]);
            //X 系列外骨骼：randomArmor 替换 T2-T4 护甲的产物，不在 ARMOR.classes 中，需手动列入候选
            //仅在外骨骼已解锁且替换比例不为 0 时才会产出
            if (exoInPool()) {
                g.items.add(X2Armor.class);
                g.items.add(X3Armor.class);
                g.items.add(X4Armor.class);
            }
            //B 系列防弹插板：同样由 randomArmor 替换 T2-T4 产出，与 X 共用替换预算
            if (bulletproofInPool()) {
                g.items.add(B2Armor.class);
                g.items.add(B3Armor.class);
                g.items.add(B4Armor.class);
            }
            groups.add(g);

            // wands
            category = Generator.Category.WAND;
            g = new ItemGroup(Catalog.WANDS.title());
            g.items.add(Holder.WandHolder.class);
            for (int i = 0; i < category.classes.length; i++)
                if (category.probs[i] >= 0f)
                    g.items.add((Class<? extends Item>) category.classes[i]);
            groups.add(g);

            // rings
            category = Generator.Category.RING;
            g = new ItemGroup(Catalog.RINGS.title());
            g.items.add(Holder.RingHolder.class);
            for (int i = 0; i < category.classes.length; i++)
                if (category.probs[i] >= 0f)
                    g.items.add((Class<? extends Item>) category.classes[i]);
            groups.add(g);

            // artifacts
            category = Generator.Category.ARTIFACT;
            g = new ItemGroup(Catalog.ARTIFACTS.title());
            for (int i = 0; i < category.classes.length; i++)
                if (category.defaultProbs[i] >= 0f)
                    g.items.add((Class<? extends Item>) category.classes[i]);
            if (!g.items.isEmpty())
                groups.add(g);

            ScrollingGridPane grid = new ScrollingGridPane(false);
            for (ItemGroup gr : groups) {
                grid.addHeader(gr.header);
                for (Class<? extends Item> cl : gr.items)
                    grid.addItem(new PickGridItem(cl));
            }
            grid.scrollTo(0, 0);
            return grid;
        }

        //第三页消耗品
        @SuppressWarnings("unchecked")
        private Component stackablePage() {
            ArrayList<ItemGroup> groups = new ArrayList<>();
            Generator.Category category;
            ItemGroup g;

            category = Generator.Category.POTION;
            g = new ItemGroup(Catalog.POTIONS.title());
            g.items.add(Holder.PotionHolder.class);
            for (int i = 0; i < category.classes.length; i++)
                if (category.probs[i] >= 0f)
                    g.items.add((Class<? extends Item>) category.classes[i]);
            groups.add(g);

            category = Generator.Category.SCROLL;
            g = new ItemGroup(Catalog.SCROLLS.title());
            g.items.add(Holder.ScrollHolder.class);
            for (int i = 0; i < category.classes.length; i++)
                if (category.probs[i] >= 0f)
                    g.items.add((Class<? extends Item>) category.classes[i]);
            groups.add(g);

            category = Generator.Category.STONE;
            g = new ItemGroup(Catalog.STONES.title());
            g.items.add(Holder.StoneHolder.class);
            for (int i = 0; i < category.classes.length; i++)
                if (category.probs[i] >= 0f)
                    g.items.add((Class<? extends Item>) category.classes[i]);
            groups.add(g);

            category = Generator.Category.TRINKET;
            g = new ItemGroup(Catalog.TRINKETS.title());
            for (int i = 0; i < category.classes.length; i++)
                if (category.defaultProbs[i] >= 0f)
                    g.items.add((Class<? extends Item>) category.classes[i]);
            if (!g.items.isEmpty())
                groups.add(g);

            category = Generator.Category.FOOD;
            g = new ItemGroup(Catalog.FOOD.title());
            for (int i = 0; i < category.classes.length; i++)
                if (category.probs[i] >= 0f)
                    g.items.add((Class<? extends Item>) category.classes[i]);
            groups.add(g);

            ScrollingGridPane grid = new ScrollingGridPane(false);
            for (ItemGroup gr : groups) {
                grid.addHeader(gr.header);
                for (Class<? extends Item> cl : gr.items)
                    grid.addItem(new PickGridItem(cl));
            }
            grid.scrollTo(0, 0);
            return grid;
        }

        //第四页物品清单
        private Component listPage() {
            return listPage;
        }
        listPageWrapper listPage = new listPageWrapper();
        private class listPageWrapper extends Component {
            listPane pane = new listPane();
            RedButton removeAllBtn;

            listPageWrapper() {
                super();
                add(pane);
                removeAllBtn = new RedButton("移除全部") {
                    @Override
                    protected void onClick() {
                        wantedItems.clear();
                        updateList();
                    }
                };
                add(removeAllBtn);
            }

            @Override
            protected void layout() {
                // 下方常驻"移除全部"按钮(24px)，上方为滚动列表
                pane.setRect(0, 0, width, Math.max(0, height - 24));
                removeAllBtn.setRect(0, Math.max(0, height - 22), width, 20);
            }
            private class listPane extends ScrollPane {
                int lastCount = -1;
                ArrayList<WndRanking.canScrollItemButton> buttons = new ArrayList<>();

                public listPane() {
                    super(new Component());
                }

                @Override
                public void update() {
                    super.update();
                    int count = wantedItems.size();
                    if (count != lastCount) {
                        resetButton();
                        lastCount = count;
                    }
                }

                void resetButton() {
                    for (WndRanking.canScrollItemButton button : buttons)
                        button.destroy();
                    content.clear();
                    buttons.clear();

                    float pos = 0;
                    for (Item item : wantedItems.toArray(new Item[0])) {
                        String[] actions = item.quantity() > 1 ? new String[]{"移除一个", "移除全部", "取消"} : new String[]{"移除", "取消"};
                        WndRanking.canScrollItemButton button = new WndRanking.canScrollItemButton(item, true) {
                            @Override
                            public void onClick() {
                                GirlsFrontlinePixelDungeon.scene().addToFront(
                                        new WndOptions(item.toString(), item.desc(), actions) {
                                            @Override
                                            public void onSelect(int index) {
                                                if (item.quantity() == 1)
                                                    index++;

                                                if (index == 0) {
                                                    item.quantity(item.quantity() - 1);
                                                    updateList();
                                                    hide();
                                                } else if (index == 1) {
                                                    removeItem(item);
                                                    updateList();
                                                    hide();
                                                } else if (index == 2)
                                                    hide();
                                            }
                                        });
                            }
                        };
                        button.setRect(0, pos, width, 23);
                        content.add(button);
                        buttons.add(button);
                        pos += button.height() + 1;
                    }
                    content.setSize(width, pos - 1);
                }
            }
        }


        //第六页仓库生成设置：直接复用 0 层储存仓库的界面组件，确认后刷新本窗口的物品页与清单
        private Component warehousePage() {
            return new WndWarehouse.Pane() {
                @Override
                protected void onConfirm() {
                    //生成池已由确认按钮回写并刷新，这里重建物品页并过滤不再合规的已选项
                    rebuildItemPages();
                    filterWantedItems();
                }
            };
        }

        //重建第 2/3 页（装备、堆叠物），使候选物品跟随最新的生成池
        private void rebuildItemPages() {
            replacePage(1, equipmentPane());
            replacePage(2, stackablePage());
        }

        //替换指定页：页签数量与切页逻辑不变，只换页面内容
        private void replacePage(int index, Component page) {
            Component old = pages[index];
            if (old instanceof ScrollingGridPane) {
                //GridItem 内部有 PointerArea，必须显式 clear 才能真正注销点击区，否则残留幽灵点击区域
                ((ScrollingGridPane) old).clear();
            }
            if (old.parent != null) remove(old);
            old.destroy();

            pages[index] = page;
            add(page);
            //重建时停留在仓库页，新页保持隐藏，等切换页签时由 Tab 的 select 回调显示
            page.visible = page.active = false;
            page.setRect(0, 0, winW, winH);
        }

        //按当前生成池过滤已选清单：生成被关闭的物品不再可能产出，直接移除
        private void filterWantedItems() {
            boolean changed = false;
            for (Item item : wantedItems.toArray(new Item[0])) {
                if (item instanceof P90 && !p90InPool()) {
                    removeItem(item);
                    changed = true;
                } else if (item instanceof XArmor && !exoItemInPool((XArmor) item)) {
                    removeItem(item);
                    changed = true;
                } else if (item instanceof BArmor && !bulletproofItemInPool((BArmor) item)) {
                    removeItem(item);
                    changed = true;
                }
            }
            if (changed)
                updateList();
        }

        //第五页文字清单+开始查询
        private Component startFindingPane() {
            return summary;
        }
        summaryPane summary = new summaryPane();
        private class summaryPane extends ScrollPane {
            int lastCount = -1;
            RedButton startBtn;

            public summaryPane() {
                super(new Component());
            }

            @Override
            public void update() {
                super.update();
                int count = wantedItems.size();
                if (count != lastCount) {
                    resetButton();
                    lastCount = count;
                }
            }

            void resetButton() {
                Component content = this.content();
                content.clear();
                float w = width;

                StringBuilder sb = new StringBuilder();
                sb.append("角色：").append(Messages.capitalize(currentHero.title())).append("\n");
                sb.append("挑战：").append(challengeText()).append("\n");
                sb.append("最深楼层：").append(currentFloor).append("\n");
                sb.append("物品需求（共 ").append(wantedItems.size()).append(" 件）：\n");
                for (int i = 0; i < wantedItems.size(); i++)
                    sb.append(i + 1).append(". ").append(wantedItems.get(i).toString()).append("\n");

                RenderedTextBlock summary = PixelScene.renderTextBlock("", 6);
                summary.text(sb.toString(), (int) w);
                content.add(summary);
                summary.setRect(1, 1, w - 2, 0);
                float pos = summary.bottom() + 4;

                // 线程数滑条：控制查种 worker 数量
                OptionSlider threadSlider = new OptionSlider("线程数量", "1", "8", 1, 8) {
                    @Override
                    protected void onChange() {
                        SPDSettings.seedFinderThreads(getSelectedValue());
                    }
                };
                threadSlider.setSelectedValue(SPDSettings.seedFinderThreads());
                content.add(threadSlider);
                threadSlider.setRect(1, pos, w - 2, 24);
                pos = threadSlider.bottom() + 4;

                // 允许缺少数滑条：0 表示必须集齐全部物品，N 表示可少找 N 件
                OptionSlider missingSlider = new OptionSlider("允许缺少物品数", "0", "4", 0, 4) {
                    @Override
                    protected void onChange() {
                        SPDSettings.seedFinderMissing(getSelectedValue());
                    }
                };
                missingSlider.setSelectedValue(SPDSettings.seedFinderMissing());
                content.add(missingSlider);
                missingSlider.setRect(1, pos, w - 2, 24);
                pos = missingSlider.bottom() + 4;

                // —— 仓库生成开关已移到「仓库」页签（复用 0 层储存仓库界面，确认后才生效） ——
                RenderedTextBlock spawnHint = PixelScene.renderTextBlock(
                        "P90 与 X 外骨骼的生成设置已移至「仓库」页签，修改后点确认生效。", 6);
                content.add(spawnHint);
                spawnHint.maxWidth((int) w - 2);
                spawnHint.setRect(1, pos, w - 2, 0);
                pos = spawnHint.bottom() + 4;

                startBtn = new RedButton("开始查找") {
                    @Override
                    protected void onClick() {
                        startSearch();
                    }
                };
                content.add(startBtn);
                startBtn.setRect(1, pos, w - 2, 18);
                pos = startBtn.bottom() + 4;

                RedButton stressBtn = new RedButton("压力测试") {
                    @Override
                    protected void onClick() {
                        GirlsFrontlinePixelDungeon.scene().addToFront(new WndStressConfirm());
                    }
                };
                content.add(stressBtn);
                stressBtn.setRect(1, pos, w - 2, 18);
                pos = stressBtn.bottom() + 4;

                content.setSize(w, pos);
            }
        }
        private void updateList() {
            summary.lastCount = listPage.pane.lastCount = -1;
        }
        @Override
        public void onBackPressed() {

        }
    }

    // ======================== 压力测试确认窗 ========================
    private class WndStressConfirm extends Window {
        private static final int WIDTH_P = 120;
        private static final int WIDTH_L = 144;
        private static final int MARGIN = 2;
        private static final int BTN_H = 18;

        WndStressConfirm() {
            super();
            int width = PixelScene.landscape() ? WIDTH_L : WIDTH_P;
            float pos = MARGIN;

            RenderedTextBlock title = PixelScene.renderTextBlock("压力测试", 9);
            title.hardlight(TITLE_COLOR);
            title.setPos(MARGIN, pos);
            title.maxWidth(width - MARGIN * 2);
            add(title);
            pos = title.bottom() + 2 * MARGIN;

            RenderedTextBlock message = PixelScene.renderTextBlock("", 6);
            message.text("以当前配置开始查询，会累计多线程查询种子数量。在查询出来结果或者200秒时停止。", width - MARGIN * 2);
            message.setPos(MARGIN, pos);
            add(message);
            pos = message.bottom() + 2 * MARGIN;

            RedButton confirmBtn = new RedButton("确认") {
                @Override
                protected void onClick() {
                    hide();
                    startStressTest();
                }
            };
            add(confirmBtn);
            float btnW = (width - MARGIN * 3) / 2f;
            confirmBtn.setRect(MARGIN, pos, btnW, BTN_H);

            RedButton cancelBtn = new RedButton("取消") {
                @Override
                protected void onClick() {
                    hide();
                }
            };
            add(cancelBtn);
            cancelBtn.setRect(MARGIN + btnW + MARGIN, pos, btnW, BTN_H);

            resize(width, (int) (cancelBtn.bottom() + MARGIN));
        }
    }
    // 常规查找与压力测试统一使用的线程数
    private static int searchThreads() {
        return SPDSettings.seedFinderThreads();
    }

    public static class WndFinderSettings extends WndStartGame {
        // 与父类窗口同宽；底部按钮行位于 HEIGHT(150)-20
        private static final int WIN_W = 117;
        private static final int ROW_Y = 130;

        private int tempFloor = currentFloor;

        public WndFinderSettings() {
            super(WndStartGame.slot, true, WndStartGame.mode);
        }

        @Override
        public void addStartButton() {
            RedButton confirmBtn = new RedButton("确认") {
                @Override
                public void onClick() {
                    if (GamesInProgress.selectedClass == null) return;
                    super.onClick();
                    SeedFindScene.currentHero = GamesInProgress.selectedClass;
                    currentFloor = tempFloor;
                    //依据更新后的楼层过滤一遍物品，防止以不合适的楼层搜索过高等级的装备。
                    Item[] list = wantedItems.toArray(new Item[0]);
                    for (Item item : list)
                        removeItem(item);
                    wantedItems.clear();
                    for (Item item : list)
                        if (item.trueLevel() <= getMaxLevelForClass(item))
                            addWantedItem(item);

                    Dungeon.init("");
                    mainWindow.refreshPage1Info();
                    hide();
                }

                @Override
                public void update() {
                    if (!visible && GamesInProgress.selectedClass != null) {
                        visible = true;
                    }
                    super.update();
                }
            };
            confirmBtn.visible = false;
            confirmBtn.setRect(0, ROW_Y, WIN_W, 20);
            add(confirmBtn);
        }

        @Override
        public void addLeftButton(boolean ignored) {
            StyledButton floorBtn = new FloorButton();
            floorBtn.setRect(0, ROW_Y, 20, 20);
            floorBtn.visible = false;
            add(floorBtn);
        }

        @Override
        public void addRightButton(boolean ignore, boolean ignored) {
            super.addRightButton(false, true);
        }

        public final class FloorButton extends StyledButton {
            public FloorButton() {
                super(Chrome.Type.GEM, String.valueOf(currentFloor), 8);
            }

            @Override
            protected void onClick() {
                GirlsFrontlinePixelDungeon.scene().addToFront(new WndSelectLevel());
            }

            @Override
            public void update() {
                // 与父类种子/挑战按钮一致：选中角色后才显现
                if (!visible && GamesInProgress.selectedClass != null) {
                    visible = true;
                }
                super.update();
            }

            public final class WndSelectLevel extends Window {
                private static final int PICKER_W = 120;
                private static final int GAP = 2;
                private static final int BTN_SIZE = 16;
                private static final int PANE_MAX_HEIGHT = 96;

                private int selectedFloor = tempFloor;
                final public RedButton confirm;

                WndSelectLevel() {
                    super();
                    ScrollPane sp = new ScrollPane(new Component());
                    add(sp);

                    confirm = new RedButton(Messages.get(SeedFindScene.class, "setFloor", selectedFloor)) {
                        @Override
                        protected void onClick() {
                            tempFloor = selectedFloor;
                            FloorButton.this.text(String.valueOf(selectedFloor));
                            hide();
                        }
                    };
                    add(confirm);

                    Component content = sp.content();
                    float xPos = (PICKER_W - 5 * BTN_SIZE - GAP * 8) / 2f;
                    float each = GAP * 2 + BTN_SIZE;
                    for (int i = 0; i < Constants.MAX_DEPTH; ++i) {
                        StyledButton btn = floorBtn(i);
                        btn.setRect(xPos + (i % 5) * each, (i / 5) * each, BTN_SIZE, BTN_SIZE);
                        PixelScene.align(btn);
                        content.add(btn);
                    }

                    int rows = (Constants.MAX_DEPTH - 1) / 5 + 1;
                    float contentHeight = rows * each - GAP * 2;
                    content.setSize(PICKER_W, contentHeight);
                    sp.setRect(0, 0, PICKER_W, contentHeight);
                    confirm.setRect(0, PANE_MAX_HEIGHT + GAP * 2, PICKER_W, BTN_SIZE);
                    resize(PICKER_W, (int) confirm.bottom());
                    sp.setRect(0, 0, PICKER_W, PANE_MAX_HEIGHT);
                    sp.scrollTo(0, 0);
                }

                private StyledButton floorBtn(int i) {
                    final int j = i + 1;
                    return new StyledButton(Chrome.Type.GEM, String.valueOf(j), 8) {
                        {
                            hotArea.blockLevel = PointerArea.NEVER_BLOCK;
                        }

                        @Override
                        protected void onClick() {
                            selectedFloor = j;
                            confirm.text(Messages.get(SeedFindScene.class, "setFloor", selectedFloor));
                        }
                    };
                }
            }
        }
    }
    private static final class PickGridItem extends ScrollingGridPane.GridItem {
        private final Class<? extends Item> cls;
        private final boolean direct;   // 神器/饰品：单击直接加入，无配置窗
        private final boolean single;   // 饰品：只允许一个

        PickGridItem(Class<? extends Item> cls) {
            super(image(cls));
            this.cls = cls;
            single = Trinket.class.isAssignableFrom(cls);
            direct = single || Artifact.class.isAssignableFrom(cls);
        }

        private boolean isWanted() {
            for (Item item : wantedItems)
                if (cls.isInstance(item)) return true;
            return false;
        }

        @Override
        public void update() {
            super.update();
            if (direct && isWanted())
                hardLightBG(0.25f, 0.7f, 0.3f);
            else
                bg.resetColor();
        }

        @Override
        public void onClick() {
            super.onClick();
            if (meleeT1.contains(cls) && hasImpReward())
                return;
            if (enableAdd.containsKey(cls) && !enableAdd.get(cls).getBooleanValue())
                return;
            if (!direct) {
                GirlsFrontlinePixelDungeon.scene().addToFront(new ItemConfigWindow(cls));
                return;
            }
            if (isWanted()) {
                for (Item item : wantedItems.toArray(new Item[0]))
                    if (cls.isInstance(item)) {
                        removeItem(item);
                        break;
                    }
                return;
            }
            // 饰品只允许一个，选中新的前先清除已有饰品
            if (single)
                for (Item item : wantedItems.toArray(new Item[0]))
                    if (item instanceof Trinket)
                        removeItem(item);
            addWantedItem(newInstance(cls));
        }

        private final static class ItemConfigWindow extends Window {
            private static final int WIDTH = 120;
            private static final int GAP = 2;
            private static final int SLIDER_H = 22;
            private static final int AUG_MAX_LINES = 3; // 最多3行(8项/4每行=2行 + 当前1行)
            private Class<?>[][] pools;
            boolean isEnchant;
            int augRare, augId;
            RenderedTextBlock augInfo;

            ItemConfigWindow(Class<? extends Item> cls) {
                super();
                Item item = newInstance(cls);
                int maxLevel = getMaxLevelForClass(item);

                if (item instanceof Weapon) {
                    pools = enchant;
                    isEnchant = true;
                } else if (item instanceof Armor) {
                    pools = glyph;
                    isEnchant = false;
                }

                float pos = GAP;
                IconTitle title = new IconTitle(item);
                title.color(TITLE_COLOR);
                add(title);
                title.setRect(0, pos, WIDTH, 0);
                pos = title.bottom() + 2F;

                OptionSlider levelSlider = getSlider(maxLevel, item);
                add(levelSlider);
                levelSlider.setRect(0, pos, WIDTH, SLIDER_H);
                pos = levelSlider.bottom() + GAP;
                if (pools != null) {
                    augInfo = PixelScene.renderTextBlock("", 6);
                    updateAugText();
                    add(augInfo);
                    augInfo.setRect(0, pos, WIDTH, augInfo.height());
                    pos = augInfo.bottom() + GAP;

                    OptionSlider rareSlider = new OptionSlider(
                            "", "", "", 0, 4) {
                        @Override
                        protected void onChange() {
                            augRare = getSelectedValue();
                            updateAugText();
                        }
                    };
                    rareSlider.setSelectedValue(0);
                    add(rareSlider);
                    rareSlider.setRect(0, pos, WIDTH, SLIDER_H);
                    pos = rareSlider.bottom() + GAP;

                    OptionSlider idSlider = new OptionSlider(
                            "", "1", "8", 0, 7) {
                        @Override
                        protected void onChange() {
                            augId = getSelectedValue();
                            updateAugText();
                        }
                    };
                    idSlider.setSelectedValue(0);
                    add(idSlider);
                    idSlider.setRect(0, pos, WIDTH, SLIDER_H);
                    pos = idSlider.bottom() + GAP;
                }

                RedButton confirmBtn = new RedButton("添加") {
                    @Override
                    protected void onClick() {
                        if (item.stackable && !(item instanceof MissileWeapon)) {
                            Item same = null;
                            for (Item i : wantedItems)
                                if (cls.isInstance(i))
                                    same = i;
                            if (same != null) {
                                same.quantity(same.quantity() + item.quantity());
                                mainWindow.updateList();
                            }
                            else
                                addWantedItem(item);
                        } else {
                            if (augRare > 0) {
                                Class<?>[] pool = pools[augRare - 1];
                                if (augId < pool.length) {
                                    Object aug = Reflection.newInstance(pool[augId]);
                                    if (aug instanceof Weapon.Enchantment)
                                        ((Weapon) item).enchant((Weapon.Enchantment) aug);
                                    else if (aug instanceof Armor.Glyph)
                                        ((Armor) item).inscribe((Armor.Glyph) aug);
                                }
                            }
                            addWantedItem(item);
                        }
                        hide();
                    }
                };
                add(confirmBtn);
                confirmBtn.setRect(0, pos, WIDTH / 2f - 1, BTN_H);

                RedButton cancelBtn = new RedButton("取消") {
                    @Override
                    protected void onClick() {
                        hide();
                    }
                };
                add(cancelBtn);
                cancelBtn.setRect(WIDTH / 2f + 1, pos, WIDTH / 2f - 1, BTN_H);
                pos = cancelBtn.bottom() + GAP;

                resize(WIDTH, (int) pos);

            }

            private OptionSlider getSlider(int maxLevel, Item item) {
                OptionSlider slider;
                if (maxLevel > 0) {
                    slider = new OptionSlider("等级", "0", "+" + maxLevel, 0, maxLevel) {
                        @Override
                        protected void onChange() {
                            item.level(getSelectedValue());
                        }
                    };
                    slider.setSelectedValue(0);
                } else {
                    slider = new OptionSlider("数量", "1", "10", 1, 10) {
                        @Override
                        protected void onChange() {
                            int value = getSelectedValue();
                            if (value > 0)
                                item.quantity(value);
                        }
                    };
                    slider.setSelectedValue(1);
                }
                return slider;
            }

            private String getAugName(Class<?> augClass) {
                return Messages.get(augClass, "name", "");
            }

            private void updateAugText() {
                StringBuilder info = new StringBuilder();
                int lines = 0;
                if (augRare == 0) {
                    info.append("无");
                    lines = 1;
                } else {
                    Class<?>[] pool = pools[augRare - 1];
                    for (int i = 0; i < pool.length; i++) {
                        info.append(i + 1).append(":").append(getAugName(pool[i])).append(" ");
                        if ((i + 1) % 4 == 0 || i == pool.length - 1) {
                            info.append("\n");
                            lines++;
                        }
                    }
                    if (augId < pool.length)
                        info.append("当前: ").append(getAugName(pool[augId]));
                    else
                        info.append("当前: 无");
                    lines++;
                }
                // 填充到最大行数，保证高度恒定不变
                while (lines < AUG_MAX_LINES) {
                    info.append("\n");
                    lines++;
                }
                augInfo.text(info.toString(), WIDTH);
                // 触发 layout 重排文字并更新高度
                augInfo.setRect(augInfo.left(), augInfo.top(), augInfo.width(), augInfo.height());
            }
        }
    }
    private interface BooleanSupplier{
        boolean getBooleanValue();
    }
    static final HashSet<Class<?>> meleeT1 = new HashSet<>(Arrays.asList(Generator.Category.WEP_T1.classes));
    static final HashMap<Class<?>, BooleanSupplier> enableAdd = new HashMap<>();
    static {
        meleeT1.add(Holder.Tier1MeleeHolder.class);
        enableAdd.put(Maccol.class, new BooleanSupplier() {
            @Override
            public boolean getBooleanValue() {
                return currentFloor >= 6;
            }
        });
        enableAdd.put(SaltyZongzi.class, new BooleanSupplier() {
            @Override
            public boolean getBooleanValue() {
                return currentHero == HeroClass.Dandelion || currentHero == HeroClass.TYPE561 || currentHero == HeroClass.TYPE561_OLD;
            }
        });
    }
    static final Class<?>[][] enchant = {
            Weapon.Enchantment.common,
            Weapon.Enchantment.uncommon,
            Weapon.Enchantment.rare,
            Weapon.Enchantment.curses
    };
    static final Class<?>[][] glyph = {
            Armor.Glyph.common,
            Armor.Glyph.uncommon,
            Armor.Glyph.rare,
            Armor.Glyph.curses
    };

    private static Item newInstance(Class<? extends Item> cls) {
        Item item = Reflection.newInstance(cls);
        assert item != null;
        item.quantity(1);
        if (item instanceof ColorItem)
            ((ColorItem) item).anonymize();
        else
            item.identify();
        item.levelKnown = true;
        return item;
    }

    private static Image image(Class<? extends Item> cls) {
        Item item = newInstance(cls);
        if (item instanceof ColorItem && !(item instanceof Holder))
            return Icons.Notice((ColorItem) item);
        return new ItemSprite(item.image, item.glowing());
    }

    // ---- 物品分组（懒构建，全局复用） ----
    private static final class ItemGroup {
        final String header;
        final ArrayList<Class<? extends Item>> items = new ArrayList<>();

        ItemGroup(String header) {
            this.header = header;
        }
    }

    private static int getMaxLevelForClass(Item item) {
        if (item instanceof Wand) {
            if (hasImpReward())
                return wand1 != null || currentFloor < 7 ? 2 : 3;
            else
                return 4;
        }
        if (item instanceof Ring)
            return hasImpReward() ? 2 : 4;

        if (item instanceof Armor)
            //仅PlateArmor可产出+4
            return hasImpReward() || !(item instanceof PlateArmor) && item.getClass() != ArmorHolder.class ? 3 : 4;
        if (item instanceof Weapon) {
            //排除无法从宝库获取的情况。
            if (hasImpReward())
                return 3;

            Weapon wep = (Weapon) item;
            //T1有额外1级可以产出+3
            //仅T4、T5、T6可以产出+4
            if (wep.tier < 4 && wep.getClass() != WeaponHolder.class && wep.getClass() != MeleeWeaponHolder.class && wep.getClass() != MissileWeaponHolder.class)
                return 3;

            //T4投武可产出3-5级，T5可产出2-4级。
            if (wep instanceof MissileWeapon)
                return wep.tier == 5 ? 4 : 5;
            //T4近武可产出3-5级，T5在过渡区间可产出2-4或3-5，T6可产出2-4
            else
                return wep.tier == 6 ? 4 : 5;
        }
        return 0;
    }

    // ======================== update() / 查找状态节流刷新 ========================
    @Override
    public void update() {
        super.update();
        // 查找结果（不节流——查找一结束就立刻展示）
        if (text != null && !text.isEmpty()) {
            String result = text;
            text = "";
            if (!activeFinder.lastFloors.isEmpty()) {
                // Tab 弹窗结果（搜索模式：总览+楼层分组；测试种子模式：仅楼层分组）
                buildResultTabs(activeFinder);
                showResultSheet(0);
            } else {
                // 无结构化数据（NONE / 异常信息）→ 纯文本回退视图
                showSearchResult(result);
            }
        }
        // 查找状态：各线程当前种子 + 累计耗时（节流到 4 次/秒，避免与查找线程争抢 CPU）
        seedDisplayCooldown += Game.elapsed;
        if (seedDisplayCooldown >= 0.25f) {
            seedDisplayCooldown = 0f;
            if (searchViewVisible && !stopThread && !searchDone && curResultWnd == null
                    && activeFinder != null && (text == null || text.isEmpty())) {
                StringBuilder sb = new StringBuilder("正在查找…… 耗时 ")
                        .append(String.format("%.1f", (System.currentTimeMillis() - searchStartMs) / 1000.0))
                        .append(" 秒");
                for (int i = 0; i < activeFinder.workerCount(); i++) {
                    long s = activeFinder.workerSeed(i);
                    if (s >= 0)
                        sb.append("\n线程 ").append(i + 1).append("：").append(s);
                    String err = activeFinder.workerError(i);
                    if (err != null)
                        sb.append("\n线程 ").append(i + 1).append(" ").append(err);
                }
                if (activeFinder.stressTest)
                    sb.append("\n已累计查询 ").append(activeFinder.stressSeedCount())
                            .append(" 个种子（上限 ").append(STRESS_TEST_MS / 1000).append(" 秒）");
                currentSeedText.text(sb.toString());
            }
        }
    }

    public static SeedFindScene INSTANCE = null;
    volatile String text = "";

    @Override
    public void destroy() {
        super.destroy();
        stopSearch();
    }

    private static WndFinder mainWindow;
    private Thread findSeedThread;

    private void startSearch() {
        // 防御：即使 TEST_MODE 曾在 debug 菜单里被写入，种子查找也一律不带它
        SPDSettings.challenges(SPDSettings.challenges() & ~Challenges.TEST_MODE);

        final int threads = searchThreads();
        final SeedFinder finder = new SeedFinder(wantedItems, currentFloor, currentHero) {
            @Override
            public void run() {
                Dungeon.resetTest();
                String str = findSeed(threads);
                SeedFindScene.INSTANCE.text = str;
            }
        };
        launchFinder(finder);
    }

    // 压力测试：查种流程与正常查找一致，额外累计查询种子数，并在 200 秒或命中时停止
    private void startStressTest() {
        SPDSettings.challenges(SPDSettings.challenges() & ~Challenges.TEST_MODE);

        final int threads = searchThreads();
        final SeedFinder finder = new SeedFinder(wantedItems, currentFloor, currentHero) {
            @Override
            public void run() {
                Dungeon.resetTest();
                String str = stressFindSeed(threads, STRESS_TEST_MS);
                SeedFindScene.INSTANCE.text = str;
            }
        };
        launchFinder(finder);
    }

    // 测试种子：与 startSearch 完全独立，无视已添加物品，
    // 始终单线程进入查种上下文，直接生成输入种子码的物品清单
    private void startTestSeed() {
        // 防御：测试种子同样不带 TEST_MODE
        SPDSettings.challenges(SPDSettings.challenges() & ~Challenges.TEST_MODE);
        ArrayList<Item> list = new ArrayList<>();
        for (Item item : wantedItems)
            if (item instanceof Trinket)
                list.add(item);
        final SeedFinder finder = new SeedFinder(list, currentFloor, currentHero) {
            @Override
            public void run() {
                Dungeon.resetTest();
                Dungeon.enterSearchContext();
                try {
                    String str = logSeedItems(DungeonSeed.convertFromText(SeedFindScene.seedCode));
                    SeedFindScene.INSTANCE.text = str;
                } finally {
                    Dungeon.exitSearchContext();
                }
            }
        };
        launchFinder(finder);
    }

    // 查找/测试共用的线程启动与状态重置
    private void launchFinder(final SeedFinder finder) {
        stopThread = false;
        searchDone = false;
        resultTabs = null;

        showSearchView();
        activeFinder = finder;
        searchStartMs = System.currentTimeMillis();
        findSeedThread = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    finder.run();
                } catch (Exception e) {
                    SeedFinderErrorLog.record("查种主线程", e);
                    GirlsFrontlinePixelDungeon.saveCrashReport(e);
                    e.printStackTrace();
                    if (!stopThread) {
                        text = "查找失败：" + e.getMessage();
                    }
                }
            }
        });
        findSeedThread.start();
    }

    private void stopSearch() {
        stopThread = true;
        SeedFinder.SeedFinding = false;
        SeedFinder.running = false;
        Thread t = findSeedThread;
        if (t != null && t.isAlive()) {
            t.interrupt();
            //等 worker 真正退出后再销毁场景/重开查找，避免残留线程继续改动全局生成状态
            try {
                t.join(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    // ======================== CreditsBlock（保留原样） ========================
    public static class CreditsBlock extends Component {
        boolean large;
        RenderedTextBlock body;

        public CreditsBlock(boolean large, int highlight, String body) {
            this.large = large;
            this.body = PixelScene.renderTextBlock(body, 6);
            if (highlight != -1) {
                this.body.setHightlighting(true, highlight);
            }

            if (large) {
                this.body.align(2);
            }

            this.add(this.body);
        }

        protected void layout() {
            super.layout();
            float topY = this.top();
            if (this.large) {
                this.body.maxWidth((int) this.width());
                this.body.setPos(this.x + (this.width() - this.body.width()) / 2.0F, topY);
            } else {
                ++topY;
                this.body.maxWidth((int) this.width());
                this.body.setPos(this.x, topY);
            }

            topY += this.body.height();
            this.height = Math.max(this.height, topY - this.top());
        }
    }
}
