package com.shatteredpixel.shatteredpixeldungeon.windows;

import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.MedicalKit;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.scenes.PixelScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSprite;
import com.shatteredpixel.shatteredpixeldungeon.ui.RenderedTextBlock;
import com.shatteredpixel.shatteredpixeldungeon.ui.Window;

// 医疗包专属 UI 窗口：展示当前状态、填入药水槽位
// 贴图区域已预留，待后续补充特殊 UI 贴图
public class WndMedicalKit extends Window {

	private static final int WIDTH = 180;
	private static final float GAP = 2;

	public WndMedicalKit( final MedicalKit kit ) {

		super();

		// 标题栏
		IconTitle titlebar = new IconTitle();
		titlebar.icon( new ItemSprite( kit.image(), null ) );
		titlebar.label( kit.name() );
		titlebar.setRect( 0, 0, WIDTH, 0 );
		add( titlebar );

		float pos = titlebar.bottom() + GAP;

		// —— 贴图占位区域 ——
		// 后续在此处绘制医疗包的特殊 UI 贴图，目前用文本占位说明
		RenderedTextBlock msg;
		if (kit.level() >= 3) {
			msg = PixelScene.renderTextBlock( Messages.get(this, "panel_desc_unlocked", kit.level()), 6 );
		} else {
			msg = PixelScene.renderTextBlock( Messages.get(this, "panel_desc_locked", kit.level()), 6 );
		}
		msg.maxWidth( WIDTH );
		msg.setPos( 0, pos );
		add( msg );

		pos = msg.bottom() + GAP * 2;

		// —— 药水槽位区域（占位） ——
		// 第三级后解锁，可填入已鉴定药水获得特殊效果
		// 目前效果未实装，仅展示解锁状态
		if (kit.level() >= 3) {
			RenderedTextBlock slotsMsg = PixelScene.renderTextBlock(
					Messages.get(this, "slots_placeholder"), 6 );
			slotsMsg.maxWidth( WIDTH );
			slotsMsg.setPos( 0, pos );
			add( slotsMsg );

			pos = slotsMsg.bottom() + GAP;

			// TODO: 药水槽位 UI（槽位格子 + 药水效果展示）待后续补充
			// 目前仅占位，后续将在此处添加 Slot 组件与药水填入逻辑
		} else {
			RenderedTextBlock lockedMsg = PixelScene.renderTextBlock(
					Messages.get(this, "slots_locked", 3 - kit.level()), 6 );
			lockedMsg.maxWidth( WIDTH );
			lockedMsg.setPos( 0, pos );
			add( lockedMsg );

			pos = lockedMsg.bottom() + GAP;
		}

		resize( WIDTH, (int) pos );
	}
}
