package com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.SPDSettings;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.GhostSprite;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndOptions;
import com.watabou.noosa.Game;
import com.watabou.utils.Callback;

/**
 * 0层营地的昼夜模式开关NPC。
 * 贴图暂时使用幽灵作为占位，后续替换为正式立绘。
 */
public class DayNightNpc extends NPC {

	{
		spriteClass = GhostSprite.class;
		flying = true;
	}

	@Override
	public boolean interact(Char c) {
		if (c != Dungeon.hero()) {
			return super.interact(c);
		}

		sprite.turnTo(pos, c.pos);

		Game.runOnRenderThread(new Callback() {
			@Override
			public void call() {
				final boolean enabled = SPDSettings.dayNightMode();
				GameScene.show(new WndOptions(
						sprite(),
						Messages.titleCase(name()),
						Messages.get(DayNightNpc.this, "prompt"),
						Messages.get(DayNightNpc.this, enabled ? "disable" : "enable"),
						Messages.get(DayNightNpc.this, "cancel")
				) {
					@Override
					protected void onSelect(int index) {
						if (index == 0) {
							toggleDayNightMode();
						}
					}
				});
			}
		});

		return true;
	}

	private void toggleDayNightMode() {
		boolean enabled = !SPDSettings.dayNightMode();
		SPDSettings.dayNightMode(enabled);
		GLog.i(Messages.get(this, enabled ? "enabled" : "disabled"));
	}

	@Override
	public int defenseSkill(Char enemy) {
		return INFINITE_EVASION;
	}

	@Override
	public void damage(int dmg, Object src) {
	}
}
