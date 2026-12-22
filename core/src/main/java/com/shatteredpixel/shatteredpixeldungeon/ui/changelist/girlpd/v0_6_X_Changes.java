package com.shatteredpixel.shatteredpixeldungeon.ui.changelist.girlpd;

import com.shatteredpixel.shatteredpixeldungeon.actors.hero.HeroClass;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.scenes.ChangesScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.BlacksmithSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.CharSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.DragunSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.GnollSWAPSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.GuardSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ProwlerSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.StrikerSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.VespidSprite;
import com.shatteredpixel.shatteredpixeldungeon.ui.Icons;
import com.shatteredpixel.shatteredpixeldungeon.ui.Window;
import com.shatteredpixel.shatteredpixeldungeon.ui.changelist.ChangeButton;
import com.shatteredpixel.shatteredpixeldungeon.ui.changelist.ChangeInfo;

import java.util.ArrayList;

//v0.6.X 版本更新日志，内容整理自 0.5.9v2 之后的提交记录
public class v0_6_X_Changes {

    public static void addAllChanges(ArrayList<ChangeInfo> changeInfos) {
        add_0_6_0_v2_Changes(changeInfos);
        add_0_6_0_v1_Changes(changeInfos);
        add_0_6_0_Changes(changeInfos);
    }

    public static void add_0_6_0_v2_Changes( ArrayList<ChangeInfo> changeInfos ) {
        ChangeInfo changes = new ChangeInfo("v0.6.0v2", true,
                "本次为 0.6.0 的第二轮补丁：新增四把霰弹枪与 B1~B4 防弹插板，重做霰弹枪的弹药与装填规则，并修复了金库、附魔与卡组相关的若干问题。");
        changes.hardlight(Window.TITLE_COLOR);
        changeInfos.add(changes);

        //新增
        changes = new ChangeInfo(Messages.get(ChangesScene.class, "new"), false, null);
        changes.hardlight(Window.TITLE_COLOR);
        changeInfos.add(changes);

        changes.addButton(new ChangeButton(
                new Object[]{new ItemSprite(ItemSpriteSheet.COLT_DEFENDER_MK1), new ItemSprite(ItemSpriteSheet.SPAS12),
                        new ItemSprite(ItemSpriteSheet.SPAS15), new ItemSprite(ItemSpriteSheet.FOSTECH_ORIGIN12)},
                new String[]{"Colt 防卫者 MK1", "SPAS-12", "SPAS-15", "Fostech Origin-12"},
                new String[]{
                        "_-_ T4 霰弹枪，武器技能_射击手法_：在普通射击与_齐射_之间切换；齐射模式下每次攻击耗尽全部弹量，每发弹量结算一次伤害。\n",

                        "_-_ T4 霰弹枪，武器技能_荆棘护盾_：开启后，下一次射击附带等同于当前护盾值的额外伤害。\n",

                        "_-_ T5 霰弹枪，武器技能_音籁共鸣_：按当前总防御（护甲、武器、树肤）的 _2 倍_获得护盾，至少 2 点，消耗 1 回合。\n",

                        "_-_ T5 霰弹枪，被动_临界星爆_：10 回合内连续击杀可叠加活跃度，每层提供 1 点穿甲；叠满 20 层后不再消耗弹量。\n"+
                        "_-_ 活跃度在进入上一层或下一层时清空。\n"
                }, 0.8F));

        changes.addButton(new ChangeButton(new ItemSprite(ItemSpriteSheet.ARMOR_B1),
                "B1~B4 防弹插板",
        "_-_ 新增_IOP B1~B4 防弹插板_：基础抵挡 0-1 / 0-2 / 0-3 / 0-4，升级上限分别 +1 / +2 / +2 / +3。\n"+
        "_-_ 受到攻击时抵挡伤害会_额外判定一次_，每升 5 级再 +1 次；每多一次额外判定，移速与闪避 -10%（最多 3 次）。\n"+
        "_-_ 可在_0 层商店_获得，并已加入_图鉴_与_测试模式护甲生成器_。\n"+
        "_-_ 护甲嬗变改为固定对应：_X1~X4 → B1~B4 → T1~T4_，不会再随机换型。\n"));

        //调整
        changes = new ChangeInfo(Messages.get(ChangesScene.class, "changes"), false, null);
        changes.hardlight( CharSprite.POSITIVE );
        changeInfos.add(changes);

        changes.addButton(new ChangeButton(Icons.get(Icons.STATS),
                "霰弹枪弹药与装填",
        "_-_ 弹量不再自动回复：持续接敌不会自动装填，每一发都要自己补。\n"+
        "_-_ 攻击前先消耗一发弹量，_命中、被闪避或被格挡都算射出这一发_，同样消耗弹药。\n"+
        "_-_ 装填只有两种方式：弹量耗尽后继续攻击会_原地装填_（本回合无伤害），或在武器动作中_主动装填_。\n"+
        "_-_ 主动装填的耗时为战斗中紧急装填的 _2 倍_。\n"));

        changes.addButton(new ChangeButton(new ItemSprite(ItemSpriteSheet.THUNDER),
                "雷电手枪",
        "_-_ _雷电手枪_现在也能触发 _.50_ 子弹（飞镖）的效果。\n"));

        changes.addButton(new ChangeButton(Icons.get(Icons.BUFFS),
                "撕裂附魔稀有度",
        "_-_ _撕裂_附魔的稀有度由 _uncommon_ 上调为 _rare_，单个抽取概率由 6.67% 降至 _2.5%_。\n"+
        "_-_ 流血强度维持不变，仍是本次伤害的 _1/3_。\n"));

        changes.addButton(new ChangeButton(Icons.get(Icons.dandeline),
                "丹德莱插卡",
        "_-_ _SPAS-12_ 与 _Colt 防卫者 MK1_ 现在可以在_丹德莱抽卡器_中插入，换取各自的卡牌。\n"));

        changes.addButton(new ChangeButton(Icons.get(Icons.STATS),
                "其他调整",
        "_-_ 四把新霰弹枪的掉落权重设为 _0_：不会在地牢中自然生成，只出现在武器生成器、图鉴与测试模式中。\n"+
        "_-_ 圣诞活动时间调整为 _12.24 ~ 12.27_，共四天。\n"));

        //BUG修复
        changes = new ChangeInfo(Messages.get(ChangesScene.class, "bugfixes"), false, null);
        changes.hardlight( CharSprite.NEGATIVE );
        changeInfos.add(changes);

        changes.addButton(new ChangeButton(
                new Object[]{Icons.get(Icons.SKULL), Icons.get(Icons.BACKPACK)},
                new String[]{"金库", "战斗与物品"},
                new String[]{
                        "_-_ 修复了可以通过_手枪套_（未来之星的副手）把武器带进金库的问题：进库时副手会随背包一起暂存，出库原样归还。\n"+
                        "_-_ 修复了_金库 BOSS 战_中使用_传送磁盘_会被传到房间外、且再也回不去的问题：封印期间随机传送只会落在封锁区域内，旧档若已在房外会自动重新打开入口门。\n",

                        "_-_ 修复了 _56-2 式_榴弹没有冷却的问题。\n"+
                        "_-_ 修复了_法师法杖_在 imbueWand 时可能出现的空指针。\n"+
                        "_-_ 修正了 _SPAS-15 音籁共鸣_日志中总防御与护盾数值顺序颠倒的问题。\n"
                }, 0.8F));
    }

    public static void add_0_6_0_v1_Changes( ArrayList<ChangeInfo> changeInfos ) {
        ChangeInfo changes = new ChangeInfo("v0.6.0v1", true,
                "本次为 0.6.0 的补丁更新：为六种铁血单位补上了各自的战斗机制，新增查种器仓库页签与图鉴注解，并修复了一批崩溃与显示问题。");
        changes.hardlight(Window.TITLE_COLOR);
        changeInfos.add(changes);

        //新增
        changes = new ChangeInfo(Messages.get(ChangesScene.class, "new"), false, null);
        changes.hardlight(Window.TITLE_COLOR);
        changeInfos.add(changes);

        changes.addButton(new ChangeButton(Icons.get(Icons.STATS),
                "查种器仓库页签",
        "_-_ _查种器_新增_仓库页签_：可以直接沿用存档仓库中的物品参与查询。\n"+
        "_-_ 相关数值默认取自 SPD 记录，点击_确认_后才会统一写入，避免误改。\n"+
        "_-_ 确认后会按新的生成池重建第 2、3 页的相关按钮，并过滤第 4 页中已不合规的已选物品。\n"));

        changes.addButton(new ChangeButton(Icons.get(Icons.MAGNIFY),
                "图鉴注解",
        "_-_ 新增图鉴注解接口：物品在收入图鉴后可以自行提供展示用的数值与说明，图鉴里看到的就是局内真实数值。\n"+
        "_-_ 从主界面进入图鉴时会使用预览角色，不再因缺少英雄而显示异常或感叹号误显示。\n"));

        //铁血单位补强：把原来的「新增机制」和「后续调整」合并，按怪物逐个排列，图标用各自的贴图
        changes = new ChangeInfo("铁血单位补强", false, null);
        changes.hardlight( CharSprite.POSITIVE );
        changeInfos.add(changes);

        changes.addButton(new ChangeButton(new ProwlerSprite(), 0.7F,
                "巡游者",
        "_-_ 新增_增伤光环_：周围 1 格内与自身同阵营的存活铁血单位，攻击伤害 +0~1；观察怪物时可以看到光环状态。\n"+
        "_-_ 光环现在同时校验_阵营_与_立场_：被_海壬协议_策反或腐化的单位不再享受敌方巡游者的光环，反之亦然。\n"+
        "_-_ 新增_巡游者光环_状态，被光环覆盖的单位在观察窗口中可以看到。\n"));

        changes.addButton(new ChangeButton(new GnollSWAPSprite(), 0.7F,
                "切割者",
        "_-_ 可以在 2 格外发起攻击（需要路径通畅），并区分_警惕_与_进攻_两种警戒状态。\n"));

        changes.addButton(new ChangeButton(new VespidSprite(), 0.7F,
                "胡蜂",
        "_-_ 每累计命中 3 次，给目标附加 2 回合_虚弱_（攻击 -33%）与 2 回合_眩晕_（移动方向错乱）；未命中不计数。\n"));

        changes.addButton(new ChangeButton(new StrikerSprite(), 0.7F,
                "痛击者",
        "_-_ 进入战斗后的前 8 个回合，攻击无视目标 10 点护甲；战斗中会进入_精神集中_状态，命中时会缴械英雄手中未诅咒的武器。\n"+
        "_-_ _破甲窗口_改为整场只开启一次：脱战后重新进入战斗不会再次获得破甲。\n"+
        "_-_ 修复了读档后_精神集中_冷却被截断小数的问题。\n"));

        changes.addButton(new ChangeButton(new GuardSprite(), 0.7F,
                "护卫者",
        "_-_ 首次被命中时获得相当于当前生命 20% 的护盾，并开始蓄能_护盾反击_。\n"+
        "_-_ _护盾反击_改为附加在护卫者的下一次攻击上，不再是一到时间就无视距离的穿甲打击。\n"+
        "_-_ 蓄能 10 回合后进入_蓄势就绪_，在护卫者头顶飘字并播放蓄力音效作为预兆。\n"+
        "_-_ 这一次攻击_必定命中_，附加等同于护盾值的额外伤害，射程固定为 2 格（不与索敌精英叠加）。\n"+
        "_-_ 每次脱战后再进入战斗都可以重新触发一次；蓄力期间被策反或腐化时会清空护盾与蓄力并丢失目标。\n"));

        changes.addButton(new ChangeButton(new DragunSprite(), 0.7F,
                "龙骑兵",
        "_-_ 移动速度是普通单位的两倍，进入战斗后的前 4 个回合攻击距离 +1 格。\n"+
        "_-_ 生命 20 → _25_，单次伤害 30~35 → _20~25_，攻击间隔 0.5 → _1_，护甲 0~5 → _0_。\n"+
        "_-_ 定位调整为高速追击型：移动依旧每回合 2 格，但爆发大幅降低。\n"));

        //BUG修复
        changes = new ChangeInfo(Messages.get(ChangesScene.class, "bugfixes"), false, null);
        changes.hardlight( CharSprite.NEGATIVE );
        changeInfos.add(changes);

        changes.addButton(new ChangeButton(
                new Object[]{Icons.get(Icons.SKULL), Icons.get(Icons.GOLD), Icons.get(Icons.BACKPACK)},
                new String[]{"战斗与怪物", "金库与物品", "界面与显示"},
                new String[]{
                        "_-_ 修复了 20 层_小恶魔商店_刷新出空货架、探查时崩溃的问题。\n"+
                        "_-_ 修复了_背包_遍历过程中偶发 _NoSuchElementException_ 导致的崩溃。\n",

                        "_-_ 修复了_金库_内的物品可以被脚踢或裂隙带走、从而绕过「只能选一种」限制的问题。\n"+
                        "_-_ 金库物品的落位会校验可达性，掉进裂隙的物品不再直接销毁。\n"+
                        "_-_ 修复了复活后丢失_矿镐_的问题。\n",

                        "_-_ 修复了全窗口下_蜕变天赋_窗口整体错位的问题。\n"+
                        "_-_ 修复了 _0 层储存仓库_窗口不适配屏幕尺寸的问题。\n"+
                        "_-_ 修复了查种总览页中同名目标被重复匹配的问题。\n"+
                        "_-_ 未开启辅助鉴定时不再显示误导性的 _+0?_ 提示。\n"
                }, 0.8F));
    }

    public static void add_0_6_0_Changes( ArrayList<ChangeInfo> changeInfos ) {
        ChangeInfo changes = new ChangeInfo("v0.6.0", true,
                "本次更新以 4.0 内容迁移为主：新增小恶魔金库、铁匠矿洞、黑色模仿者与饰品、IOP 外骨骼、HK416、超级小爱等大量内容，并补完了阵营、0 层与国际象棋等系统。");
        changes.hardlight(Window.TITLE_COLOR);
        changeInfos.add(changes);

        //新增
        changes = new ChangeInfo(Messages.get(ChangesScene.class, "new"), false, null);
        changes.hardlight(Window.TITLE_COLOR);
        changeInfos.add(changes);

        changes.addButton(new ChangeButton(Icons.get(Icons.SKULL),
                "小恶魔金库任务",
        "_-_ 移植了 4.0 的_有野心的小恶魔_支线：17~19 层会出现 9×9 的专属房间，与_小恶魔_对话后可进入独立的_金库层_。\n"+
        "_-_ 金库由 16 个宝库房、10 个宝藏房、9 种金库怪物和 4 种机关 NPC 组成；击败怪物会掉落_矮人令牌_，用于打开令牌门继续深入。\n"+
        "_-_ 金库采用计分制：带着_小恶魔雕像_撤离可直接获得 4000 分；探索楼层最多 +1000 分，收集令牌与开门最多 +1250 分。\n"+
        "_-_ 使用_逃脱水晶_撤离时结算分数，分数越高可选的奖励越好（共 6 件高级装备备选）；分数超过 2000 会解锁_小恶魔商店_。\n"+
        "_-_ 当前流程已可完整游玩，文案仍是 4.0 旧称、尚未少前化，部分金库怪物暂用替代贴图。\n"));

        changes.addButton(new ChangeButton(new BlacksmithSprite(),
                "铁匠矿洞任务",
        "_-_ 移植了 4.0 的_铁匠矿洞_任务：铁匠会在 12~14 层出现，且出现概率随深度递增。\n"+
        "_-_ 首次对话会直接送你一把_钻石镐_，用它开采本层的_暗金_交给铁匠换取_贡献度_（最多累计 2000 点，击败本层 Boss 额外 +1000）。\n"+
        "_-_ 贡献度可用于：_重铸_两件同类装备（500+1000n）、永久_硬化_附魔/铭文（500+1000n）、_免费强化_一次（1000+1000n）、_打造_随机装备（2000）。\n"+
        "_-_ 贡献度用完后铁匠会停止服务；未领取旧版奖励的存档会自动迁移到新版任务。\n"));

        changes.addButton(new ChangeButton(new ItemSprite(ItemSpriteSheet.MIMIC_TOOTH),
                "黑色模仿者与饰品",
        "_-_ 新增_黑色模仿者_（黑檀宝箱怪）：它伪装成宝箱，更隐蔽、战利品更丰厚，是隐藏起来的宝箱怪。\n"+
        "_-_ 同步迁移了 4.0 的_饰品_系统：饰品按等级提供成长性加成，可通过饰品生成器获得，部分饰品会与宝箱怪、子弹戒指等机制联动。\n"+
        "_-_ 新饰物_？地格召唤器_（名称待少前化）会让所有宝箱怪更常见、更难识别，掉落更好，并使每层有概率额外生成一只隐藏的黑檀宝箱怪。\n"+
        "_-_ 投掷武器也一并迁移完成，现在可以在查种器中查询。\n"));

        changes.addButton(new ChangeButton(new ItemSprite(ItemSpriteSheet.ARMOR_X4),
                "IOP X 系列外骨骼",
        "_-_ 新增_IOP X1~X4 外骨骼_，四件护甲的防护能力依次为 0-1 / 0-2 / 0-3 / 0-4，升级上限分别 +1 / +2 / +2 / +3。\n"+
        "_-_ X 系列的核心特性是_额外闪避判定_：每次闪避会多判定一次，且每 5 级再 +1 次；但其_抵挡_仅为同阶普通护甲的一半。\n"+
        "_-_ 目前数值强度尚未经过完整测试，后续会继续调整。\n"));

        changes.addButton(new ChangeButton(Icons.get(Icons.MAGNIFY),
                "推理鉴定",
        "_-_ 新增_推理鉴定_：未鉴定的物品在信息窗口中会多出一个_猜测_按钮，可以主动给出一个判断。\n"+
        "_-_ 猜对时物品名称会显示为「? 真名」；猜错时会提示_仍可能 / 已排除 / 证据不足_，并记录已经排除的选项。\n"+
        "_-_ _解谜药水_等辅助鉴定手段会提供额外证据，帮助缩小范围；相关界面与判定仍在完善中。\n"));

        changes.addButton(new ChangeButton(Icons.get(HeroClass.HK416),
                "HK416",
        "_-_ _HK416_ 已可作为自机角色选择，但正如设计文档所述，_能力尚不完整，仅供测试体验_。\n"+
        "_-_ 初始携带 _M320_ 榴弹发射器与 _HK MP7_ 手枪：M320 可打击视野内 3×3 区域、破坏草地/门/木障碍并自动装填，HK MP7 射程为 2。\n"+
        "_-_ 选择 HK416 时会先提示_重做中_，可以返回或直接试玩；丹德莱暂时不会抽到 HK416 天赋。\n"+
        "_-_ 已预置两个子职业：_寄生榴弹_（HK269、侵蚀、死亡时 3×3 自爆）与_特工_（黏弹、不惊醒敌人、50 回合间隔）。\n"+
        "_-_ 解锁条件：_单局使用任意一种手雷_。数值与天赋仍在打磨。\n"));

        changes.addButton(new ChangeButton(new ItemSprite(ItemSpriteSheet.SuperAIDLC),
                "超级小爱",
        "_-_ 隼的新转职_汉阳造88式-超级小爱_正式实装，配件与天赋已基本完善，数值仍可能继续调整。\n"+
        "_-_ 开启_飞行_后持续 2 回合，需要 20 点能量门槛；能量上限 200，飞行期间移动速度 -20%、饱食度消耗翻倍。\n"+
        "_-_ 支持以 _1:5_ 的比例用炼金能量为装备装填，并新增了专属贴图。\n"));

        changes.addButton(new ChangeButton(Icons.get(HeroClass.GSH18),
                "GSh-18 新增天赋与字体",
        "_-_ GSh-18 新增 T3 通用天赋_急救药箱_：治疗量依次为 35% / 70% / 100%。\n"+
        "_-_ 新增一种可选_字体_，现在可在融合像素 / 方正像素 / 系统字体之间切换。\n"+
        "_-_ GSh-18 的天赋与状态面板同步完善，状态面板新增_经验条_。\n"));

        changes.addButton(new ChangeButton(Icons.get(Icons.STATS),
                "查种器重制",
        "_-_ _查种器_重制为_多线程_实现，查询速度大幅提升；物品名称改为懒加载，进一步减少卡顿。\n"+
        "_-_ 新增_模糊搜索_与_饰品_查询，可查看饰品等级与生成结果。\n"+
        "_-_ 修复了楼层设置按钮引用错误与退出按钮异常的问题。\n"));

        changes.addButton(new ChangeButton(Icons.get(Icons.DATA),
                "数据转移",
        "_-_ 新增_数据转移_功能，可将存档与设置迁移到其他设备。\n"+
        "_-_ 这是该功能的首次实现，后续会继续完善兼容性与提示。\n"));

        changes.addButton(new ChangeButton(Icons.get(Icons.BADGES),
                "徽章与战斗信息",
        "_-_ 重写了_徽章_的贴图引用与展示逻辑，徽章界面不再混乱，加载也更稳定。\n"+
        "_-_ 新增_伤害图标_显示，战斗中的伤害类型更直观。\n"+
        "_-_ 怪物获得_阵营标签_，图鉴中会标注所属阵营。\n"));

        changes.addButton(new ChangeButton(Icons.get(Icons.DISPLAY),
                "0 层扩建",
        "_-_ 继续扩建_0 层（前进营地）_，新增了一批设施与交互点位。\n"+
        "_-_ 新增_快捷返回 0 层_开关，默认关闭，可在_前进营地实时转播终端_中开启。\n"+
        "_-_ 修复了开启返回功能后无法正常返回 0 层的问题。\n"));

        changes.addButton(new ChangeButton(Icons.get(Icons.CHANGES),
                "国际象棋",
        "_-_ 0 层新增小游戏_国际象棋_，并针对操作手感与 AI 进行了优化。\n"+
        "_-_ 棋局界面与落子反馈已调整至正常效果，可作为纯休闲玩法体验。\n"));

        changes.addButton(new ChangeButton(Icons.get(Icons.SKULL),
                "阵营系统",
        "_-_ 怪物新增_阵营_系统：_帕拉蒂斯（PARA DEUS）_、_正规军（REGULAR ARMY）_、_铁血工造（SANGVIS FERRI）_，以及无阵营。\n"+
        "_-_ 同一阵营的怪物不会互相攻击，不同阵营的怪物会互相敌对；玩家未参与的战斗不会给予经验、击杀与图鉴记录。\n"+
        "_-_ 怪物生成器同步改为按阵营与贴图分组，原版地牢怪物贴图与空引用已清理。\n"));

        changes.addButton(new ChangeButton(Icons.get(Icons.ARROW),
                "单向行走（测试中）",
        "_-_ 新增_单向行走_地形：每格可设置 8 个方向的通行掩码，寻路与存读档均已支持。\n"+
        "_-_ 该功能目前_默认关闭_，尚无正式的关卡生成与箭头贴图，仅作为后续内容的底层支持。\n"));

        changes.addButton(new ChangeButton(Icons.get(Icons.DISPLAY),
                "昼夜模式",
        "_-_ 新存档可选择_昼夜模式_，0 层的_昼夜调度员_也可以开启或关闭（只影响之后新建的存档，旧存档不受影响）。\n"+
        "_-_ 开启后不再依赖黑暗层，而是按_全局回合数_在白天与夜晚之间循环，白天/夜晚时长可在设置中调整。\n"+
        "_-_ 夜晚视野降至 _2 格_，每层会随机刷新 _0~2_ 个火把，火把成为夜间探索的关键。\n"));

        changes.addButton(new ChangeButton(Icons.get(Icons.GOLD),
                "机密商店",
        "_-_ 0 层新增_机密商店_，使用_电池_购买永久解锁内容，解锁状态跨存档保留。\n"+
        "_-_ 目前可购买：_P90 解锁_、_X 系列外骨骼骨_、_圣诞入场券_、_超级小爱 DLC_，以及_排行榜页数_与_存档槽位_扩容。\n"+
        "_-_ 窗口按屏幕自适应：窄屏单列、横屏两列；商品卡片会显示价格与解锁状态，电池不足时给出提示。\n"));

        changes.addButton(new ChangeButton(new ItemSprite(ItemSpriteSheet.BONES),
                "外骨骼骨与护甲生成",
        "_-_ 在机密商店购买_外骨骼骨_（5 电池）后，X1~X4 外骨骼才会进入局内护甲生成池。\n"+
        "_-_ 解锁后可在 0 层_储存仓库_调整两项设置：是否用 _X1_ 替换角色初始护甲；X 系列替换 _T2~T4_ 护甲的概率（_不替换 / 50% / 100%_）。\n"+
        "_-_ 未解锁时设置显示为锁定状态；替换结果仍由种子决定，可以复现。\n"));

        changes.addButton(new ChangeButton(Icons.get(Icons.TALENT),
                "嬗变卷轴可转换护甲",
        "_-_ 嬗变卷轴现在可以对_护甲_使用：T1~T4 普通护甲与 X1~X4 外骨骼可在_同阶_之间互相转换。\n"+
        "_-_ 带_破碎纹章_或已经_复合外骨骼_的护甲暂不支持，避免纹章与内层数据丢失；T5 板甲没有对应外骨骼，无法转换。\n"));

        changes.addButton(new ChangeButton(new ItemSprite(ItemSpriteSheet.MEDICAL_KET),
                "便携医疗包窗口",
        "_-_ _便携医疗包_新增独立窗口，可直接查看并管理药水槽位。\n"+
        "_-_ _+3_ 后会解锁额外的药水槽位，充能与使用流程更直观。\n"));

        changes.addButton(new ChangeButton(Icons.get(Icons.BACKPACK),
                "楼层物品视图",
        "_-_ 新增_楼层物品视图_：可查看本层已生成的物品堆与所属房间，物品提示会显示_堆叠不透明度_（测试挑战下）。\n"+
        "_-_ 升降器新增_「楼层生成」_动作，会临时放开房间名显示，方便检查楼层生成结果。\n"));

        changes.addButton(new ChangeButton(Icons.get(Icons.MAGNIFY),
                "查种器增强",
        "_-_ 新增_错误记录_窗口与_注意事项_说明，查询异常时可以直接查看现场信息；设置页改为可滚动。\n"+
        "_-_ 新增_压力测试_入口（最长 200 秒），总览页显示累计查询数、用时与命中种子。\n"+
        "_-_ 奖励改为_按槽位匹配_（工匠 / 宝库 / 小恶魔），并用预生成池提前剪枝；_Maccol / 椒盐粽子_会按楼层与职业限制能否加入查询。\n"+
        "_-_ 修复多线程查种时静态状态被跨线程扣减、同一种子算出不同楼层的问题。\n"));

        changes.addButton(new ChangeButton(Icons.get(Icons.WARNING),
                "卡死日志",
        "_-_ 新增_卡死报告_：加载指示持续转圈超过 _120 秒_且不处于休息/深睡时，会记录一次现场，便于排查卡死。\n"));

        changes.addButton(new ChangeButton(Icons.get(Icons.dandeline),
                "丹德莱卡牌树",
        "_-_ 丹德莱的抽卡界面重做为_卡牌树_：按阵营与阶级展示卡牌，可查看已拥有、候选与失败卡牌。\n"+
        "_-_ 候选卡确认后才加入卡组，失败记录会保留；界面会随屏幕方向自适应尺寸。\n"+
        "_-_ 新增_卡牌冷却结束提示_：冷却归零且仍有空余卡位时会提示一次。\n"));

        changes.addButton(new ChangeButton(Icons.get(Icons.STATS),
                "矿洞水晶与金矿墙面",
        "_-_ 移植 3.3.8 的矿洞内容：新增_水晶簇_、_金矿内壁_与_悬垂_贴图，矿洞装饰墙改用矿脉贴图。\n"+
        "_-_ _水晶守卫_与_幽光_可以直接穿过水晶簇，穿过时照旧踩碎水晶。\n"));

        changes.addButton(new ChangeButton(Icons.get(Icons.BUFFS),
                "战斗归因图标",
        "_-_ 新增_伤害 / 精准 / 韧性归因图标_，同一条伤害可以同时显示多个来源。\n"+
        "_-_ 饥饿伤害不再显示立场盾（韧性）图标，改用饥饿图标表达。\n"));

        //其他新增与整理：小事件汇总为翻页内容，每页三条
        changes.addButton(new ChangeButton(
                new Object[]{Icons.get(Icons.DATA), null},
                new String[]{"其他新增", "其他整理"},
                new String[]{
                        "_-_ 补完了_全知药水_的相关逻辑与文案。\n"+
                        "_-_ 搬入_魔绫_的_护甲生成器_，护甲生成分布更合理。\n"+
                        "_-_ 补充了_德尔_的介绍文本。\n"+
                        "_-_ 节日馅饼拆分为独立道具（面包节 / 万圣节 / 中秋），各自拥有独立名称与描述。\n"+
                        "_-_ 新增了一批枪械与界面音效。\n",

                        "_-_ 优化了_隼_的复合弓描述文本。\n"+
                        "_-_ 粽子生成改为与_粽子相关天赋_挂钩，而不是绑定职业。\n"+
                        "_-_ 优化了节日显示，整理过长的万圣节文本。\n"
                }, 0.8F));

        //调整
        changes = new ChangeInfo(Messages.get(ChangesScene.class, "changes"), false, null);
        changes.hardlight( CharSprite.POSITIVE );
        changeInfos.add(changes);

        changes.addButton(new ChangeButton(
                new Object[]{Icons.get(Icons.DISPLAY), null, null, null},
                new String[]{"界面与显示", "交互与传送", "物品与天赋", "文本与整理"},
                new String[]{
                        "_-_ 万圣节节日显示与过长文本已整理。\n"+
                        "_-_ _望远镜_生成物品的透明度交互调整。\n"+
                        "_-_ 设置中新增_怪物位置显示_开关。\n",

                        "_-_ 携带_传送器_时可直接在冒险手册中跨层传送。\n"+
                        "_-_ _快捷返回 0 层_改为可开关设置，默认关闭。\n"+
                        "_-_ _灵刀_的星级显示优化。\n",

                        "_-_ _露水_拾取优化，可自动装瓶。\n"+
                        "_-_ _升级磁盘_支持连续使用。\n"+
                        "_-_ 新增天赋在读档时也会按顺序显示。\n",

                        "_-_ 为武器补全_枪种标签_（如 RF），供天赋等系统按类别判定。\n"+
                        "_-_ 粽子生成改为与_粽子相关天赋_挂钩。\n"+
                        "_-_ 对游戏内大量文本与贴图路径进行了整理与校正。\n"
                }, 0.8F));

        changes.addButton(new ChangeButton(
                new Object[]{Icons.get(Icons.DISPLAY), Icons.get(Icons.SKULL), Icons.get(Icons.GOLD)},
                new String[]{"探索与传送", "怪物预警与归因", "金库战利品"},
                new String[]{
                        "_-_ 未探索物品的不透明度改为_渐进提升_：升级卷轴 / 力量药水 / 钥匙生成时有保底可见度；_先见、探明、透视、明示_只提升_已发现_物品的不透明度（+0.1 / 0.15 / 0.25），不再一键拉满。\n"+
                        "_-_ _望远镜之链_对已发现的物品堆只提升不透明度，未发现的才给经验。\n"+
                        "_-_ 跨层传送统一走_门禁_：传送卷轴、回城信标、诅咒法杖、枯萎叶、日志跳层、劳埃德信标、跃迁信标使用同一套判定；锁层、矿洞/宝库内部以及目标为宝库层时禁止跨层传送。\n"+
                        "_-_ 劳埃德信标选中自身时以自身为目标，不再落空。\n",

                        "_-_ 怪物攻击预警支持_绝对到期时间_与存档：未到期保持可见，出手后淡出，切层清空、读档重建。\n"+
                        "_-_ 新增 _MobDamage_ 标记：怪物技能与环境造成的伤害不再计入玩家参与，避免环境击杀被算作玩家击杀。\n"+
                        "_-_ 电击、落石、光束、炸弹、Boss 场电能等来源逐个接入该标记，预警持续到实际出手为止。\n",

                        "_-_ 金库外围装备改为_按档位预生成_，与最终奖励彻底分离；最终奖励固定 6 件（神器占位 / 戒指 / 近战 / 投掷 / 护甲 / 法杖）。\n"+
                        "_-_ 近战与投掷改为 _12 分档掷点_，覆盖 T4/T5 组合；投武统一 2~4 强化，装备档次整体上调。\n"+
                        "_-_ 法杖与戒指使用独立去重集合，不会出现同类三件，也不会因类别耗尽而死循环。\n"+
                        "_-_ 房间权重与待生成表改为建层局部变量，修复多线程查种时同种子算出不同房间组合的问题。\n"
                }, 0.8F));

        changes.addButton(new ChangeButton(
                new Object[]{new ItemSprite(ItemSpriteSheet.ARMOR_X4), new ItemSprite(ItemSpriteSheet.SCROLL_HOLDER),
                        Icons.get(Icons.MAGNIFY), Icons.get(Icons.CHANGES)},
                new String[]{"护甲与刻印", "望远镜", "自动鉴定", "其他调整"},
                new String[]{
                        "_-_ _最外层_护甲的刻印始终生效；复合外骨骼后，_最内层带刻印_的那一层同样生效，中间层忽略。\n"+
                        "_-_ 修复没有刻印时判定刻印类型可能出现的空指针，并同步修正刻印等级加成。\n",

                        "_-_ _碎裂望远镜_的额外物资固定为 _4_ 件，等级只影响这些物资的_初始清晰度_（30% / 50% / 70% / 90% 上限内随机）。\n"+
                        "_-_ 望远镜在_工匠矿洞_任务层也会生成额外物资；额外掉落会记入_望远镜_房间，不再与普通物品堆混在一起。\n"+
                        "_-_ 先见协议与望远镜清晰度重掷只对_新揭示_的格子生效。\n",

                        "_-_ _推理鉴定 / 自动鉴定_在完成审查前_暂时关闭_：所有入口直接短路，不再写入存档，也不会在查种线程中争用全局状态。\n"+
                        "_-_ 审查通过后把总开关改回即可恢复全部功能。\n",

                        "_-_ 战斗日志中同一批次内的重复文本会合并为「文本 * 次数」，换行标记作为分段边界。\n"+
                        "_-_ _测试袋_在出逃结晶与物品继承流程中保留，不再随出逃丢失。\n"+
                        "_-_ 随机神器抽空时回退为_戒指_，抽到劳埃德信标会重抽；嬗变卷轴与小恶魔奖励同步适配。\n"+
                        "_-_ _丹德莱_暂时不会抽到 HK416 天赋，待 HK416 重做完成后再放开。\n"
                }, 0.8F));

        //增强
        changes = new ChangeInfo(Messages.get(ChangesScene.class, "buffs"), false, null);
        changes.hardlight( CharSprite.POSITIVE );
        changeInfos.add(changes);

        changes.addButton(new ChangeButton(
                new Object[]{Icons.get(Icons.STATS), null},
                new String[]{"节日蛋糕", "医疗包"},
                new String[]{
                        "_-_ _节日蛋糕_增加强力单局 buff：命中 +20%、发光常驻、视野 +1。\n",

                        "_-_ _被诅咒的医疗包_现在可以正常使用了。\n"
                }, 0.8F));

        //削弱
        changes = new ChangeInfo(Messages.get(ChangesScene.class, "nerfs"), false, null);
        changes.hardlight( CharSprite.NEGATIVE );
        changeInfos.add(changes);

        changes.addButton(new ChangeButton(Icons.get(Icons.SKULL),
                "节日蛋糕",
        "_-_ _节日蛋糕_的视野加成在_击杀 Boss 后失效_，避免后期视野过于宽裕。\n"));

        //BUG修复：翻页日志窗口，每页三条
        changes = new ChangeInfo(Messages.get(ChangesScene.class, "bugfixes"), false, null);
        changes.hardlight( CharSprite.NEGATIVE );
        changeInfos.add(changes);

        changes.addButton(new ChangeButton(
                new Object[]{Icons.get(Icons.CHANGES), null, null, null, null},
                new String[]{"战斗与装备", "任务与楼层", "界面与贴图", "快捷栏与查种器", "种子与生成"},
                new String[]{
                        "_-_ 修复了诅咒_荆棘斗篷_触发复活时角色直接死亡的问题。\n"+
                        "_-_ 修复了用已复合的外骨骼再复合另一件外骨骼时闪退的问题。\n"+
                        "_-_ 修复了_超频瞄准镜_依旧为投掷武器提供加成的问题。\n",

                        "_-_ 修复了_铁匠任务_提交后进度被重置的问题。\n"+
                        "_-_ 修复了开启返回功能后无法正常返回_0 层_的问题。\n"+
                        "_-_ 修复了_升降器 / 跳楼器_相关操作中的空指针异常。\n",

                        "_-_ 修复了_图鉴按钮_异常重置颜色的问题。\n"+
                        "_-_ 修复了_升降器_返回窗口中按钮偏移的问题。\n"+
                        "_-_ 修复了药水与魔药随机贴图出现空白的问题。\n",

                        "_-_ 修复了新建角色时_快捷栏_顺序被重置的问题。\n"+
                        "_-_ 修复了_查种器_楼层设置按钮引用错误的问题。\n"+
                        "_-_ 修复了_查种器_退出按钮异常的问题。\n",

                        "_-_ 修复了 20、25 层商店不随种子变化而固定的问题。\n"+
                        "_-_ 修复了_荒芜挑战_下新楼层触发种子荚时崩溃的问题。\n"+
                        "_-_ 修复了滚动网格面板按钮未销毁点击区域、导致无法点击移动的问题。\n"
                }, 0.8F));

        changes.addButton(new ChangeButton(
                new Object[]{new ItemSprite(ItemSpriteSheet.ARMOR_X4), Icons.get(Icons.SKULL),
                        Icons.get(Icons.DISPLAY), Icons.get(Icons.MAGNIFY)},
                new String[]{"护甲与装备", "任务与楼层", "界面与贴图", "查种与生成"},
                new String[]{
                        "_-_ 修复已装备物品可以投入炼金锅、取材料时产生_幽灵物品_的问题。\n"+
                        "_-_ 修复连击 buff 在选目标格或招架判定时已过期导致的_空指针_。\n"+
                        "_-_ 修复携带空 buff 项时背包遍历异常。\n"+
                        "_-_ 修复霜冻陷阱可以穿过_永恒之火_的问题。\n",

                        "_-_ 修复金库转职 buff 在出库/读档后丢失：现在进入正常楼层会统一补挂，金库层内不补。\n"+
                        "_-_ 铁匠重铸不再提前暴露_隐藏诅咒_，只拒绝已确认诅咒的装备。\n"+
                        "_-_ 修复_水晶门_无法被破坏的问题。\n"+
                        "_-_ 旧存档缺少 questScores 键时按全零处理，不再读取异常。\n",

                        "_-_ 护甲贴图接图：X 系列外骨骼与布/皮/锁/鳞甲移入新行，尺寸统一为 16×16。\n"+
                        "_-_ 修复_泉水_粒子效果离开视野后不消失的问题。\n"+
                        "_-_ 修复歌莉娅工厂光线音效过响，新增更柔和的扫描音。\n"+
                        "_-_ 物品详情窗口统一走物品/堆填充，并保留强化颜色。\n",

                        "_-_ 修复牌堆耗尽到下次翻转之间随机类别取到 null 导致的_空指针_。\n"+
                        "_-_ 修复移植饰品后_宝箱怪_生成异常的问题；拟态怪的隐秘状态改由饰品统一判定，不再逐只存档。\n"+
                        "_-_ 修复 UMP9 初始飞刀未鉴定、击败 Boss 抽卡冷却被重复扣减的问题。\n"+
                        "_-_ 修复存档仓库在旧系统上的兼容问题，并同步清理旧存档的楼层导入。\n"
                }, 0.8F));
    }
}
