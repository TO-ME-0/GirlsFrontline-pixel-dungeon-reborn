package com.shatteredpixel.shatteredpixeldungeon.journal;

/**
 * 图鉴注解接口。
 * 所有会被收入图鉴的内容（物品、敌人、植物、陷阱等）都继承本接口，
 * 在类内重写 {@link #property()} 返回“纸条”式的机制说明：
 * 返回 null 时图鉴详情页不显示感叹号，返回非 null 时显示感叹号并可查看该内容。
 */
public interface CatalogProperty {

	/**
	 * 图鉴详情页“纸条”内容。
	 * 默认不提供，返回 null 即表示该类暂无注解。
	 */
	default String property() {
		return null;
	}
}
