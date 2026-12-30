package hw01;

import java.util.Scanner;

// [문제 1] 카페 음료 주문 계산기
public class CafeOrderSolve {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int totalPrice = 0;

        while (true) {
            System.out.println("1. 아메리카노(3000) | 2. 카페라떼(3500) | 3. 바닐라라떼(4000) | 0. 주문 종료");
            System.out.print("메뉴 번호 입력: ");
            int menu = scanner.nextInt();

            if (menu == 0) {
                break;
            }

            int unitPrice = switch (menu) {
                case 1 -> 3000;
                case 2 -> 3500;
                case 3 -> 4000;
                default -> -1;
            };

            if (unitPrice == -1) {
                System.out.println("잘못된 메뉴 번호입니다.");
                continue;
            }

            System.out.print("수량 입력: ");
            int count = scanner.nextInt();
            if (count < 1) {
                System.out.println("수량은 1개 이상 입력해 주세요.");
                continue;
            }

            totalPrice += unitPrice * count;
        }

        int discount = (totalPrice >= 15000) ? (int) (totalPrice * 0.1) : 0;
        int finalPrice = totalPrice - discount;
        System.out.println("총 주문 금액: " + totalPrice + "원");
        System.out.println("할인 금액: " + discount + "원");
        System.out.println("최종 결제 금액: " + finalPrice + "원");

        scanner.close();
    }
}
