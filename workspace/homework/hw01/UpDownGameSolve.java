package hw01;

import java.util.Scanner;

// [문제 3] 숫자 맞히기 게임
public class UpDownGameSolve {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int answer = (int) (Math.random() * 50) + 1;
        int attempts = 0;

        while (true) {
            System.out.print("1~50 사이 숫자 입력: ");
            int guess = scanner.nextInt();

            if (guess < 1 || guess > 50) {
                System.out.println("1부터 50 사이의 숫자를 입력해 주세요.");
                continue;
            }

            attempts++;
            if (guess > answer) {
                System.out.println("DOWN");
            } else if (guess < answer) {
                System.out.println("UP");
            } else {
                System.out.println("정답입니다! " + attempts + "번 만에 맞혔습니다.");
                break;
            }
        }

        scanner.close();
    }
}
