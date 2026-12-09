
import java.util.Scanner;
import java.util.Locale;

public class ImageIntervalCalculator {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US);

        System.out.println("=== 画像インターバル計算 ===");

        System.out.print("動画の長さ（分）：");
        int minutes = scanner.nextInt();

        System.out.print("動画の長さ（秒）：");
        double seconds = scanner.nextDouble();

        System.out.print("画像の枚数：");
        int imageCount = scanner.nextInt();

        double totalSeconds = minutes * 60.0 + seconds;

        if (minutes < 0 || seconds < 0 || seconds >= 60
                || totalSeconds <= 0 || imageCount <= 0) {
            System.out.println("入力値が正しくありません。");
            scanner.close();
            return;
        }

        double interval = totalSeconds / imageCount;

        System.out.println("----------------------------");

        System.out.printf("動画の総秒数：%.3f 秒%n",
                totalSeconds);

        System.out.printf("画像の枚数：%d 枚%n",
                imageCount);

        System.out.printf(Locale.US,
                "インターバル：%.6f 秒%n", interval);

        System.out.println("----------------------------");

        scanner.close();
    }
}