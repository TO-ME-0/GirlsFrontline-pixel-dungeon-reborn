package com.shatteredpixel.shatteredpixeldungeon.custom.daynight;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.SPDSettings;
import com.shatteredpixel.shatteredpixeldungeon.Statistics;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Light;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndStartGame;

/**
 * 昼夜模式：按全局回合数在白天/夜晚之间循环，不依赖楼层的黑暗氛围。
 * 夜晚视野降为2格，火把成为探索夜晚的关键。
 */
public final class DayNightMode {

	//夜晚视野距离
	public static final int NIGHT_VIEW_DISTANCE = 2;

	//当前昼夜阶段：-1未初始化，0白天，1夜晚
	private static int lastPhase = -1;

	private DayNightMode() {
	}

	//模式是否已开启（保存在本局存档的GameMode中）
	public static boolean isEnabled() {
		return Dungeon.isGameMode(WndStartGame.GameMode.DAYNIGHT);
	}

	//0层营地不受昼夜影响
	public static boolean isActive() {
		return isEnabled() && Dungeon.depth() > 0;
	}

	public static int dayLength() {
		return SPDSettings.dayNightDayLength();
	}

	public static int nightLength() {
		return SPDSettings.dayNightNightLength();
	}

	//按全局回合数计算当前是否为夜晚，跨楼层连续
	public static boolean isNight() {
		if (!isActive()) {
			return false;
		}
		int cycle = dayLength() + nightLength();
		int turn = (int) Statistics.duration % cycle;
		return turn >= dayLength();
	}

	//夜晚视野降到2格；其它修正（火把、天赋等）仍会在基础上叠加
	public static int effectiveViewDistance(int base) {
		if (!isActive() || !isNight()) {
			return base;
		}
		return Math.min(base, NIGHT_VIEW_DISTANCE);
	}

	//Dungeon.observe()每回合调用，负责昼夜切换时的视野刷新与提示
	public static void update() {
		if (Dungeon.hero() == null) {
			return;
		}

		if (!isActive()) {
			//模式被关闭时恢复本层基础视野
			if (lastPhase != -1) {
				lastPhase = -1;
				applyViewDistance();
			}
			return;
		}

		int phase = isNight() ? 1 : 0;

		//首次检查（读档/新层）只同步状态，不刷屏
		if (lastPhase == -1) {
			lastPhase = phase;
			applyViewDistance();
			return;
		}

		if (phase != lastPhase) {
			lastPhase = phase;
			applyViewDistance();
			if (phase == 1) {
				GLog.w(Messages.get("daynight.night"));
			} else {
				GLog.i(Messages.get("daynight.day"));
			}
		}
	}

	//新开一局时重置阶段记录
	public static void reset() {
		lastPhase = -1;
	}

	private static void applyViewDistance() {
		if (Dungeon.hero() == null || Dungeon.level == null) {
			return;
		}
		int base = effectiveViewDistance(Dungeon.level.viewDistance);
		Light light = Dungeon.hero().buff(Light.class);
		Dungeon.hero().viewDistance = light == null ? base : Math.max(Light.DISTANCE, base);
	}
}
