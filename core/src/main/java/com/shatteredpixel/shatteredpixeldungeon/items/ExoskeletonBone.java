package com.shatteredpixel.shatteredpixeldungeon.items;

import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

/**
 * X系列外骨骼骨：0层前进商店出售的永久解锁商品（展示用，不进入背包）。
 * 购买后永久解锁 X 系列外骨骼护甲的局内生成池，
 * 并可在储存仓库中调整替换 T2-T4 护甲的概率以及是否替换初始护甲。
 * 解锁状态跨存档保留，见 SPDSettings.exoArmorUnlocked。
 */
public class ExoskeletonBone extends Item {

	{
		image = ItemSpriteSheet.ARMOR_X1;
		stackable = true;
		bones = false;
	}

	public ExoskeletonBone() {
		this( 1 );
	}

	public ExoskeletonBone( int quantity ) {
		this.quantity = quantity;
	}

	@Override
	public boolean isUpgradable() {
		return false;
	}

	@Override
	public boolean isIdentified() {
		return true;
	}
}
