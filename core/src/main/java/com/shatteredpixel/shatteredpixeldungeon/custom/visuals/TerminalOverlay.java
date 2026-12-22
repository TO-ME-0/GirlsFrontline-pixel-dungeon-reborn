package com.shatteredpixel.shatteredpixeldungeon.custom.visuals;

import com.watabou.glscripts.Script;
import com.watabou.glwrap.Uniform;
import com.watabou.noosa.ColorBlock;
import com.watabou.noosa.Game;
import com.watabou.noosa.NoosaScript;

/**
 * 少前风格的战术终端叠层：扫描线、暗角、噪点和缓慢下移的扫描带。
 * 直接用一块半透明全屏 quad 覆盖，不依赖 FBO，成本主要在填充率。
 * 需要由调用方设置 camera（通常是 PixelScene.uiCamera）并放在绘制流程最后。
 */
public class TerminalOverlay extends ColorBlock {

	private float intensity = 0.55f;

	public TerminalOverlay( float width, float height ) {
		super( width, height, 0x000000 );
	}

	public TerminalOverlay intensity( float value ) {
		this.intensity = Math.max( 0f, Math.min( 1f, value ) );
		return this;
	}

	@Override
	protected NoosaScript script() {
		TerminalScript script = Script.use( TerminalScript.class );
		script.uResolution.value2f( Game.width, Game.height );
		script.uTime.value1f( Game.timeTotal );
		script.uIntensity.value1f( intensity );
		return script;
	}

	public static class TerminalScript extends NoosaScript {

		public Uniform uResolution;
		public Uniform uTime;
		public Uniform uIntensity;

		public TerminalScript() {
			super();
			uResolution = uniform( "uResolution" );
			uTime = uniform( "uTime" );
			uIntensity = uniform( "uIntensity" );
		}

		@Override
		protected String shader() {
			return SHADER;
		}

		private static final String SHADER =

			//顶点着色器
			"uniform mat4 uCamera;\n" +
			"uniform mat4 uModel;\n" +
			"attribute vec4 aXYZW;\n" +
			"attribute vec2 aUV;\n" +
			"varying vec2 vUV;\n" +
			"void main() {\n" +
			"  gl_Position = uCamera * uModel * aXYZW;\n" +
			"  vUV = aUV;\n" +
			"}\n" +

			//顶点与片元着色器的分隔符（见 Script.compile）
			"//\n" +

			//片元着色器
			"#ifdef GL_ES\n" +
			"  precision mediump float;\n" +
			"#endif\n" +
			"varying vec2 vUV;\n" +
			"uniform vec2 uResolution;\n" +
			"uniform float uTime;\n" +
			"uniform float uIntensity;\n" +
			"float hash( vec2 p ) {\n" +
			"  return fract( sin( dot( p, vec2( 12.9898, 78.233 ) ) ) * 43758.5453 );\n" +
			"}\n" +
			"void main() {\n" +
			"  vec2 px = vUV * uResolution;\n" +

			//扫描线：每 3 个虚拟像素一条暗线
			"  float scan = 0.5 + 0.5 * sin( px.y * 2.0943951 );\n" +
			"  float scanMask = smoothstep( 0.72, 1.0, scan );\n" +

			//暗角
			"  vec2 centered = vUV - 0.5;\n" +
			"  float vignette = smoothstep( 0.30, 0.78, length( centered ) );\n" +

			//缓慢下移的扫描带
			"  float sweepY = fract( uTime * 0.06 );\n" +
			"  float sweep = 1.0 - smoothstep( 0.0, 0.045, abs( vUV.y - sweepY ) );\n" +

			//噪点
			"  float grain = hash( px + vec2( uTime * 61.0, uTime * 37.0 ) ) - 0.5;\n" +

			"  float dark = scanMask * 0.10 + vignette * 0.38 + grain * 0.05;\n" +
			"  dark = clamp( dark, 0.0, 1.0 );\n" +

			"  vec3 tint = vec3( 0.55, 1.0, 0.72 );\n" +
			"  vec3 color = mix( vec3( 0.01, 0.03, 0.02 ), tint, sweep * 0.5 );\n" +
			"  float alpha = clamp( dark + sweep * 0.06, 0.0, 1.0 ) * uIntensity;\n" +
			"  gl_FragColor = vec4( color, alpha );\n" +
			"}\n";
	}
}
