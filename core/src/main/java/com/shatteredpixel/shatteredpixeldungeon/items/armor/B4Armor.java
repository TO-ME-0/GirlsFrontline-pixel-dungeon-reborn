package com.shatteredpixel.shatteredpixeldungeon.items.armor;

import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class B4Armor extends BArmor {

	{
		image = ItemSpriteSheet.ARMOR_B4;
	}

	public B4Armor() {
		super( 4 );
	}

	@Override
	public int tier() {
		return 4;
	}
}
