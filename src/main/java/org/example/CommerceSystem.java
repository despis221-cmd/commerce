package org.example;

import java.util.List;
import java.util.Scanner;

class CommerceSystem {
    private List<Product> products;
    private Scanner scanner;

    public CommerceSystem(List<Product> products) {
        this.products = products;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        while (true) {
            System.out.println("\n[ 실시간 커머스 플랫폼 - 전자제품 ]");

            // 목록 출력
            for (int i = 0; i < products.size(); i++) {
                Product p = products.get(i);
                System.out.printf("%d. %-15s | %,11d원 | %s\n", i + 1, p.name, p.price, p.description);
            }
            System.out.println("0. 종료             | 프로그램 종료");

            System.out.print("입력: ");
            int choice = scanner.nextInt();

            if (choice == 0) { // 0 입력 시 종료
                System.out.println("커머스 플랫폼을 종료합니다.");
                break;
            }
        }
        scanner.close();
    }
}
