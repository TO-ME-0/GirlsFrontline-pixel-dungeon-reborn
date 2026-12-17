package com.shatteredpixel.shatteredpixeldungeon.items.armor;

import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class B2Armor extends BArmor {

	{
		image = ItemSpriteSheet.ARMOR_B2;
	}

	public B2Armor() {
		super( 2 );
	}

	@Override
	public int tier() {
		return 2;
	}
}
