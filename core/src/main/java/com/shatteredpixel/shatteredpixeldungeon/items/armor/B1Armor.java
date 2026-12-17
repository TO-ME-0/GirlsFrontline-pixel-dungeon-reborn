package com.shatteredpixel.shatteredpixeldungeon.items.armor;

import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class B1Armor extends BArmor {

	{
		image = ItemSpriteSheet.ARMOR_B1;
	}

	public B1Armor() {
		super( 1 );
	}

	@Override
	public int tier() {
		return 1;
	}
}
