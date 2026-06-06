import java.awt.*;
import java.awt.image.*;
import java.io.*;
import javax.imageio.*;

public class KImage {

	private static Container con = null;

	public static void setContainer(Container con){
		KImage.con = con;
	}

	/**
	 * イメージをファイルから取り込む.
	 * @param Imgaeのファイル名
	 * @return 読み込んだイメージ
	 */
	public static BufferedImage getImage(String fileName) throws IOException {

		// FileInputStreamを生成
		InputStream is = KImage.con.getClass().getResourceAsStream(fileName);

		// イメージを取り込む
		BufferedImage bi = ImageIO.read(is);

		// 閉じる
		is.close();

		// 戻り値に読み込んだイメージをセット
		return bi;

	} // getImage

}
