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

package com.shatteredpixel.shatteredpixeldungeon.windows;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.Badges;
import com.shatteredpixel.shatteredpixeldungeon.Challenges;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.GamesInProgress;
import com.shatteredpixel.shatteredpixeldungeon.GirlsFrontlinePixelDungeon;
import com.shatteredpixel.shatteredpixeldungeon.SPDSettings;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.HeroClass;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.HeroSubClass;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfHealing;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfRemoveCurse;
import com.shatteredpixel.shatteredpixeldungeon.items.DandelionOwner.ThrowingSkill;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.LR.GSH18;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.M4A1;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.scenes.InterlevelScene;
import com.shatteredpixel.shatteredpixeldungeon.scenes.IntroScene;
import com.shatteredpixel.shatteredpixeldungeon.scenes.PixelScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.HeroSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.shatteredpixel.shatteredpixeldungeon.ui.Button;
import com.shatteredpixel.shatteredpixeldungeon.ui.HeroIcon;
import com.shatteredpixel.shatteredpixeldungeon.ui.IconButton;
import com.shatteredpixel.shatteredpixeldungeon.ui.Icons;
import com.shatteredpixel.shatteredpixeldungeon.ui.RedButton;
import com.shatteredpixel.shatteredpixeldungeon.ui.RenderedTextBlock;
import com.shatteredpixel.shatteredpixeldungeon.ui.Window;
import com.shatteredpixel.shatteredpixeldungeon.ui.ActionIndicator;
import com.shatteredpixel.shatteredpixeldungeon.ui.Toolbar;
import com.shatteredpixel.shatteredpixeldungeon.ui.WndTextInput;
import com.shatteredpixel.shatteredpixeldungeon.utils.DungeonSeed;
import com.watabou.noosa.ColorBlock;
import com.watabou.noosa.Game;
import com.watabou.noosa.Image;
import com.watabou.noosa.RenderedText;
import com.watabou.noosa.ui.Component;
import com.watabou.utils.DeviceCompat;

import java.util.ArrayList;

public class WndStartGame extends Window {

	private static final int WIDTH	= 117;
	private static final int HEIGHT	= 150;

	// 定义每页显示的角色数量
	private static final int ROLES_PER_PAGE = 4;

	// 翻页功能相关成员变量
	private ArrayList<HeroBtn> heroButtons;
	private int currentPage = 0;
	private int totalPages = 0;
	private ArrayList<HeroClass> visibleClasses;
	private RedButton prevButton;
	private RedButton nextButton;
	public enum GameMode{
		NONE(0),
		CHRISTMAS(1),
		IDENTIFY(2),
		DAYNIGHT(3);
		final int code;
        GameMode(int code) {
            this.code = code;
        }
		public int code() {
			return code;
		}
	}
	public static WndStartGame INSTANCE = null;
	public static int slot;
	public static boolean HiddenSeed;
	public static GameMode mode = GameMode.NONE;
	public WndStartGame() {
		this(slot, HiddenSeed, mode);
	}
	@Override
	public void hide() {
		super.hide();
		INSTANCE = null;
	}
	public WndStartGame(final int slot, boolean HiddenSeed, GameMode mode){
		super();
		if (INSTANCE != null)
			INSTANCE.hide();
		INSTANCE = this;
		WndStartGame.slot = slot;
		WndStartGame.HiddenSeed = HiddenSeed;
		WndStartGame.mode = mode;

		// 渲染标题文本
		RenderedTextBlock title = PixelScene.renderTextBlock(Messages.get(this, "title"), 12 );
		title.hardlight(Window.TITLE_COLOR);
		title.setPos((WIDTH - title.width())/2f, 3); // 稍微调整标题位置
		add(title);

		// 收集所有可见角色（排除NONE）
		visibleClasses = new ArrayList<>();
		for (HeroClass cl : HeroClass.values())
			if (cl.show())
				visibleClasses.add(cl);

		addPageButton();

		heroButtons = new ArrayList<>();

		// 动态计算角色按钮间距
		// 间距公式：(总宽度 - 所有按钮总宽度)/(按钮数量 + 1)

		int btnCurPage = 1;
		float heroBtnSpacing = 0;
		float curX = 0;
		for (int i = 0; i < visibleClasses.size(); i++) {
			if (i % btnCurPage == 0) {
				btnCurPage = Math.min(ROLES_PER_PAGE, visibleClasses.size() - heroButtons.size());
				heroBtnSpacing = (WIDTH - btnCurPage * HeroBtn.WIDTH) / (btnCurPage + 1f);
				curX = heroBtnSpacing;
			}
			HeroBtn button = new HeroBtn(visibleClasses.get(i));
			button.setRect(curX, title.height() + 4, HeroBtn.WIDTH, HeroBtn.HEIGHT); // 角色按钮在标题下方
			curX += HeroBtn.WIDTH + heroBtnSpacing;
			add(button);
			heroButtons.add(button);
		}
		updateHeroButtons();

		ColorBlock separator = new ColorBlock(1, 1, 0xFF222222);
		separator.size(WIDTH, 1);
		separator.x = 0;
		separator.y = title.height() + 6 + HeroBtn.HEIGHT; // 分隔线在角色按钮下方
		add(separator);

		HeroPane ava = new HeroPane();
		ava.setRect(20, separator.y + 15, WIDTH-30, 80);
		add(ava);

		addStartButton();
		addLeftButton(HiddenSeed || !Badges.isUnlocked(Badges.Badge.KILL_CALC) && !DeviceCompat.isDebug());
		addRightButton(!Badges.isUnlocked(Badges.Badge.KILL_CALC) && !DeviceCompat.isDebug(), false);
		resize(WIDTH, HEIGHT);

	}
	private void addPageButton() {
		// 添加翻页按钮（固定在顶部左右角）
		prevButton = new RedButton("<") {
			@Override
			protected void onClick() {
				if (currentPage > 0) {
					currentPage--;
					updateHeroButtons();
				}
			}
		};
		prevButton.setRect(1, 2, 12, 12); // 固定在左上角，大小10x10
		add(prevButton);

		nextButton = new RedButton(">") {
			@Override
			protected void onClick() {
				if (currentPage < totalPages - 1) {
					currentPage++;
					updateHeroButtons();
				}
			}
		};
		nextButton.setRect(WIDTH - 11, 2, 12, 12); // 固定在右上角，大小10x10
		add(nextButton);

		// 计算总页数
		totalPages = (int)Math.ceil((float)visibleClasses.size() / ROLES_PER_PAGE);

		// 设置翻页按钮的可见性和激活状态
		prevButton.visible = currentPage > 0; // 第一页时隐藏上一页按钮
		prevButton.active = currentPage > 0;
		nextButton.visible = currentPage < totalPages - 1; // 最后一页时隐藏下一页按钮
		nextButton.active = currentPage < totalPages - 1;

	}
	public void addStartButton() {
		RedButton start = new RedButton(Messages.get(this, "start")){
			@Override
			protected void onClick() {
				if (GamesInProgress.selectedClass == null) return;
				super.onClick();

				Dungeon.hero(null);
				Dungeon.challenges = 0;
				ActionIndicator.clearAll();
				Toolbar.swappedQuickSlots = false; //新游戏重置快捷栏切换状态
				GamesInProgress.curSlot = slot;
				InterlevelScene.seedCode=SPDSettings.seedCode();
				Dungeon.GameMode = (long) Math.pow(2, mode.code());
				//昼夜模式只在新存档创建时写入，旧存档加载时不会应用
				if (SPDSettings.dayNightMode()) {
					Dungeon.GameMode |= (long) Math.pow(2, GameMode.DAYNIGHT.code());
				}
				InterlevelScene.mode = InterlevelScene.Mode.DESCEND;
				InterlevelScene.isStart=DeviceCompat.isDebug()|| SPDSettings.isChallenged(Challenges.TEST_MODE);
				if (SPDSettings.intro()) {
					SPDSettings.intro( false );
					Game.switchScene( IntroScene.class );
				} else {
					Game.switchScene( InterlevelScene.class );
				}
				WndStartGame.this.hide();
			}

			@Override
			public void update() {
				if( !visible && GamesInProgress.selectedClass != null){
					visible = true;
				}
				super.update();
			}
		};
		start.visible = false;
		start.setRect(0, HEIGHT - 20, WIDTH, 20);
		add(start);
	}
	public void addLeftButton( boolean hiddenSeed ) {
		if (hiddenSeed)
			SPDSettings.seedCode(null);
		else{
			IconButton seedButton = new IconButton(new ItemSprite(ItemSpriteSheet.SEED_SUNGRASS)){
				@Override
				protected void onClick() {
					GirlsFrontlinePixelDungeon.scene().addToFront(
							new WndTextInput(
									Messages.get(WndStartGame.class, "set_seed_title"),
									Messages.get(WndStartGame.class, "set_seed_desc"),
									SPDSettings.seedCode(),
									20,
									false,
									Messages.get(WndStartGame.class, "set_seed_confirm"),
									Messages.get(WndStartGame.class, "set_seed_cancel")
							){
								@Override
								public void onSelect(boolean check, String text) {
									if(check){
										text = DungeonSeed.formatText(text);
										long seed = DungeonSeed.convertFromText(text);
										if (seed != -1){
											SPDSettings.seedCode(text);
										} else {
											SPDSettings.seedCode(SPDSettings.SEED_CODE_RANDOM);
										}
									}
								}
							}
					);
				}

				@Override
				public void update() {
					if( !visible && GamesInProgress.selectedClass != null){
						visible = true;
					}
					icon(!SPDSettings.seedCode().equals(SPDSettings.SEED_CODE_RANDOM) ? new ItemSprite(ItemSpriteSheet.SEED_SUNGRASS) :new ItemSprite(ItemSpriteSheet.SEED_FADELEAF));
					super.update();
				}
			};
			seedButton.setRect(0,HEIGHT-20,20,20);
			seedButton.visible = false;
			add(seedButton);
		}
	}
	public void addRightButton( boolean hiddenChallenges, boolean removeLast ) {
		if (hiddenChallenges) {
			Dungeon.challenges = 0;
			SPDSettings.challenges(0);
		}
		else {
			IconButton challengeButton = new IconButton(
					Icons.get( SPDSettings.challenges() > 0 ? Icons.CHALLENGE_ON :Icons.CHALLENGE_OFF)){
				@Override
				protected void onClick() {
					GirlsFrontlinePixelDungeon.scene().addToFront(new WndChallenges(SPDSettings.challenges(), true, removeLast) {
						public void onBackPressed() {
							super.onBackPressed();
							icon( Icons.get( SPDSettings.challenges() > 0 ?
									Icons.CHALLENGE_ON :Icons.CHALLENGE_OFF ) );
						}
					} );
				}

				@Override
				public void update() {
					if( !visible && GamesInProgress.selectedClass != null){
						visible = true;
					}
					super.update();
				}
			};
			challengeButton.setRect(WIDTH - 20, HEIGHT - 20, 20, 20);
			challengeButton.visible = false;
			add(challengeButton);
		}
	}
	// 更新角色按钮显示
	private void updateHeroButtons() {
		for (int i = 0; i < heroButtons.size(); i++)
			heroButtons.get(i).visible = heroButtons.get(i).active = i / ROLES_PER_PAGE == currentPage;

		prevButton.visible = currentPage > 0; // 第一页时隐藏上一页按钮
		prevButton.active = currentPage > 0;
		nextButton.visible = currentPage < totalPages - 1; // 最后一页时隐藏下一页按钮
		nextButton.active = currentPage < totalPages - 1;
	}

	private static class HeroBtn extends Button {

		private HeroClass cl;

		private Image heroIcon;
		private static final int WIDTH = HeroSprite.FRAME_WIDTH;
		private static final int HEIGHT = HeroSprite.FRAME_HEIGHT;

		HeroBtn ( HeroClass cl ){
			super();

			this.cl = cl;
			heroIcon = new Image(cl.spritesheet(), 0, HeroSprite.FRAME_HEIGHT * 2, HeroSprite.FRAME_WIDTH, HeroSprite.FRAME_HEIGHT);
			add(heroIcon);
		}

		@Override
		protected void layout() {
			super.layout();
			if (heroIcon != null){
				heroIcon.x = x + (width - heroIcon.width()) / 2f;
				heroIcon.y = y + (height - heroIcon.height()) / 2f;
				PixelScene.align(heroIcon);
			}
		}

		@Override
		public void update() {
			super.update();
			if (cl != GamesInProgress.selectedClass){
				if (!cl.isUnlocked()){
					heroIcon.brightness(0.1f);
				} else {
					heroIcon.brightness(0.6f);
				}
			} else {
				heroIcon.brightness(1f);
			}
		}

		@Override
		protected void onClick() {
            if(active){
                if( !cl.isUnlocked() ){
                    GirlsFrontlinePixelDungeon.scene().addToFront( new WndMessage(cl.unlockMsg()));
                } else if (GamesInProgress.selectedClass == cl) {
                    GirlsFrontlinePixelDungeon.scene().add(new WndHeroInfo(cl));
                } else if (cl == HeroClass.HK416) {
                    // HK416 重做提示：左侧返回空选，右侧仍要试玩
                    GirlsFrontlinePixelDungeon.scene().addToFront(new WndOptions(
                            Messages.get(WndStartGame.class, "hk416_wip_title"),
                            Messages.get(WndStartGame.class, "hk416_wip_desc"),
                            false, 2,
                            Messages.get(WndStartGame.class, "hk416_wip_back"),
                            Messages.get(WndStartGame.class, "hk416_wip_try")
                    ){
                        @Override
                        protected void onSelect(int index) {
                            GamesInProgress.selectedClass = index == 1 ? cl : null;
                        }
                    });
                } else {
                    GamesInProgress.selectedClass = cl;
                }
            }
		}

		@Override
		protected boolean onLongClick(){
			if (active){
				if( !cl.isUnlocked() )
					GamesInProgress.selectedClass = cl;
				else
					GirlsFrontlinePixelDungeon.scene().add(new WndHeroInfo(cl));
                return true;
            }
			return false;
		}
	}

	private static class HeroPane extends Component {

		private HeroClass cl;
		private Image avatar;

		private IconButton heroItem;
		private IconButton heroLoadout;
		private IconButton heroMisc;
		private IconButton heroSubclass;

		private RenderedText name;

		private static final int BTN_SIZE = 17;

		@Override
		protected void createChildren() {
			super.createChildren();

			avatar = new Image(Assets.Sprites.AVATARS);
			avatar.scale.set(2.093f);
			add(avatar);

			heroItem = new IconButton(){
				@Override
				protected void onClick() {
					if (cl == null) return;
					GirlsFrontlinePixelDungeon.scene().add(new WndMessage(Messages.get(cl, cl.name() + "_desc_item")));
				}
			};
			heroItem.setSize(BTN_SIZE, BTN_SIZE);
			add(heroItem);

			heroLoadout = new IconButton(){
				@Override
				protected void onClick() {
					if (cl == null) return;
					GirlsFrontlinePixelDungeon.scene().add(new WndMessage(Messages.get(cl, cl.name() + "_desc_loadout")));
				}
			};
			heroLoadout.setSize(BTN_SIZE, BTN_SIZE);
			add(heroLoadout);

			heroMisc = new IconButton(){
				@Override
				protected void onClick() {
					if (cl == null) return;
					GirlsFrontlinePixelDungeon.scene().add(new WndMessage(Messages.get(cl, cl.name() + "_desc_misc")));
				}
			};
			heroMisc.setSize(BTN_SIZE, BTN_SIZE);
			add(heroMisc);

			heroSubclass = new IconButton(new ItemSprite(ItemSpriteSheet.MASTERY, null)){
				@Override
				protected void onClick() {
					if (cl == null) return;
					String msg = Messages.get(cl, cl.name() + "_desc_subclasses");
					for (HeroSubClass sub : cl.subClasses()){
						msg += "\n\n" + sub.desc();
					}
					GirlsFrontlinePixelDungeon.scene().add(new WndMessage(msg));
				}
			};
			heroSubclass.setSize(BTN_SIZE, BTN_SIZE);
			add(heroSubclass);

			name = PixelScene.renderText(12);
			add(name);

			visible = false;
		}

		@Override
		protected void layout() {
			super.layout();

			avatar.x = x;
			avatar.y = y + (height - avatar.height() - name.baseLine() - 0)/2f;
			PixelScene.align(avatar);

			name.x = x + (avatar.width() - name.width())/2f;
			name.y = avatar.y + avatar.height() + -77;
			PixelScene.align(name);

			heroItem.setPos(x + width - BTN_SIZE, y);
			heroLoadout.setPos(x + width - BTN_SIZE, heroItem.bottom());
			heroMisc.setPos(x + width - BTN_SIZE, heroLoadout.bottom());
			heroSubclass.setPos(x + width - BTN_SIZE, heroMisc.bottom());
		}

		@Override
		public synchronized void update() {
			super.update();
			if (GamesInProgress.selectedClass != cl) {
				cl = GamesInProgress.selectedClass;
				if (cl != null) {
					// 集中在 HeroClass.avatarFrame() 显式声明每个角色的立绘槽位
					int[] frame = cl.avatarFrame();
					int row = frame[0];
					int col = frame[1];
					avatar.frame(col * 24, row * 32, 24, 32);

					name.text(Messages.capitalize(cl.title()));

					switch (cl) {
						case WARRIOR:
							heroItem.icon(new ItemSprite(ItemSpriteSheet.SEAL, null));
							heroLoadout.icon(new ItemSprite(ItemSpriteSheet.UMP45, null));
							heroMisc.icon(new ItemSprite(ItemSpriteSheet.POTION_AMBER, null));
							break;
						case MAGE:
							heroItem.icon(new ItemSprite(ItemSpriteSheet.MAGESSTAFF, null));
							heroLoadout.icon(new ItemSprite(ItemSpriteSheet.HOLDER, null));
							heroMisc.icon(new ItemSprite(ItemSpriteSheet.WAND_MAGIC_MISSILE, null));
							break;
						case ROGUE:
							heroItem.icon(new ItemSprite(ItemSpriteSheet.ARTIFACT_CLOAK, null));
							heroLoadout.icon(new ItemSprite(ItemSpriteSheet.DAGGER, null));
							heroMisc.icon(Icons.get(Icons.DEPTH));
							break;
						case HUNTRESS:
							heroItem.icon(new ItemSprite(ItemSpriteSheet.SPIRIT_BOW, null));
							heroLoadout.icon(new ItemSprite(ItemSpriteSheet.M9, null));
							heroMisc.icon(new ItemSprite(ItemSpriteSheet.SEED_SUNGRASS, null));
							break;
						case TYPE561:
						case TYPE561_OLD:
							heroItem.icon(new ItemSprite(ItemSpriteSheet.SALTYZONGZI, null));
							heroLoadout.icon(new ItemSprite(ItemSpriteSheet.GUN561, null));
							heroMisc.icon(new ItemSprite(ItemSpriteSheet.REDBOOK, null));
							break;
						case HK416:
							heroItem.icon(new ItemSprite(ItemSpriteSheet.SPIRIT_BOW, null));
							heroLoadout.icon(new ItemSprite(ItemSpriteSheet.M9, null));
							heroMisc.icon(new ItemSprite(ItemSpriteSheet.SEED_SUNGRASS, null));
							break;
						case GSH18:
							//展示角色实际携带的道具与武器：疫苗磁盘、GSh-18手枪、治疗药水
							heroItem.icon(new ItemSprite(new ScrollOfRemoveCurse()));
							heroLoadout.icon(new ItemSprite(new GSH18()));
							heroMisc.icon(new ItemSprite(new PotionOfHealing()));
							break;
						case Dandelion:
							//展示角色实际携带的道具与武器：指令·卡牌部署、M4A1突击步枪、技能·投掷
							heroItem.icon(new HeroIcon(HeroIcon.CARD_DRAW_RANDOM));
							heroLoadout.icon(new ItemSprite(new M4A1()));
							heroMisc.icon(new ItemSprite(new ThrowingSkill()));
							break;
					}

					layout();

					visible = true;
				}
				else
					visible = false;
			}
		}
	}

}