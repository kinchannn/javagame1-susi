/**
 * 敵３.
 */
public class KSpriteGroupSUSI01 extends KSpriteGroup implements KConstant {

	/**
	 * パラメータ（未使用）.
	 */
	private		String		storyParam	= null;

	/**
	 * コンストラクタ.
	 * @param panel KPanel
	 * @param storyParam パラメータ。未使用。
	 */
	public KSpriteGroupSUSI01(KPanel panel, String storyParam){
		super(panel);
		this.storyParam = storyParam;
	}

	/**
	 * 実行.
	 * <pre>
	 * 当オブジェクトのふるまいを決定します。
	 * <pre>
	 */
	public void run(){

		// 一定時間経過の場合、
		if((time % 20) == 0){
			// スプライトを生成
			KSpriteSUSI01 kSpriteSUSI01 = new KSpriteSUSI01(super.getKPanel());
			// スプライトを追加
			super.getKPanel().addSprite(LAYOUT_TEKI, kSpriteSUSI01);
		}

		// 30回出たら、
		if(time == 580){
			// スプライトグループを消す
			super.getKPanel().removeSpriteGroup(this);
		}

	} // end run

}
