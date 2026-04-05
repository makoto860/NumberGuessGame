import java.util.Random;
import java.util.Scanner;

public class NumberGuessGame {
    public static void main(String[] args) {
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        int answer = random.nextInt(100) + 1; // 1〜100
        int guess = 0;
        int count = 0;

        System.out.println("1〜100の数字を当ててください！");

        while (guess != answer) {
            System.out.print("数字を入力: ");
            guess = scanner.nextInt();
            count++;

            if (guess < answer) {
                System.out.println("もっと大きいです！");
            } else if (guess > answer) {
                System.out.println("もっと小さいです！");
            } else {
                System.out.println("正解！ 回数: " + count + "回");
            }
        }

        scanner.close();
    }
}
