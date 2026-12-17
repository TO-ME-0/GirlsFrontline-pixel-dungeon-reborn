package com.shatteredpixel.shatteredpixeldungeon.items.armor;

import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class B3Armor extends BArmor {

	{
		image = ItemSpriteSheet.ARMOR_B3;
	}

	public B3Armor() {
		super( 3 );
	}

	@Override
	public int tier() {
		return 3;
	}
}
