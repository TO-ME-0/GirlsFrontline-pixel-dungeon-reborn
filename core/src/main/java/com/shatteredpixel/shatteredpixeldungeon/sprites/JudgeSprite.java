/*
 * Pixel Dungeon
 * Copyright (C) 2012-2015 Oleg Dolya
 *
 * Shattered Pixel Dungeon
 * Copyright (C) 2014-2022 Evan Debenham
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>
 */

package com.shatteredpixel.shatteredpixeldungeon.sprites;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.effects.MagicMissile;
import com.shatteredpixel.shatteredpixeldungeon.effects.Speck;
import com.watabou.noosa.TextureFilm;
import com.watabou.noosa.particles.Emitter;

public class JudgeSprite extends FistSprite {

	private static final float SLAM_TIME	= 0.33f;

	{
		boltType = MagicMissile.TOXIC_VENT;
	}

	public JudgeSprite() {
		super();

		texture( Assets.Sprites.JUDGE );

		TextureFilm frames = new TextureFilm( texture, 24, 21 );

		idle = new Animation( 2, true );
		idle.frames( frames, 0, 1, 2, 3 );

		run = new Animation( 3, true );
		run.frames( frames, 4, 5, 6, 7 );

		attack = new Animation( Math.round(1 / SLAM_TIME), false );
		attack.frames( frames, 8, 9, 10, 11, 12 );

		zap = new Animation( 8, false );
		zap.frames( frames, 8, 9, 10, 11, 12 );

		die = new Animation( 10, false );
		die.frames( frames, 13, 14, 15, 16, 17 );

		play( idle );
	}

	@Override
	protected int texOffset() {
		return 0;
	}

	@Override
	protected Emitter createEmitter() {
		Emitter emitter = emitter();
		emitter.pour( Speck.factory( Speck.TOXIC ), 0.25f );
		return emitter;
	}

	@Override
	public int blood() {
		return 0xFFB8BBA1;
	}

}
