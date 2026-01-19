package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Product> products = new ArrayList<>(); // Product를 담을 리스트 생성

        // 상품 목록 추가
        products.add(new Product("Galaxy S25", 1200000, "최신 안드로이드 스마트폰", 10));
        products.add(new Product("iPhone 16", 1350000, "Apple의 최신 스마트폰", 5));
        products.add(new Product("MacBook Pro", 2400000, "M3 칩셋이 탑재된 노트북", 3));
        products.add(new Product("AirPods Pro", 350000, "노이즈 캔슬링 무선 이어폰", 20));

        while (true) {
            System.out.println("\n[ 실시간 커머스 플랫폼 - 전자제품 ]");

            // 목록 출력
            for (int i = 0; i < products.size(); i++) { // 반복문으로 목록 출력
                Product p = products.get(i); // i 위치에 있는 목록 출력
                System.out.printf("%d. %-15s | %,11d원 | %s\n", i + 1, p.name, p.price, p.description);
            }
            System.out.println("0. 종료             | 프로그램 종료");

            System.out.print("입력: ");
            int choice = scanner.nextInt();

            if (choice == 0) {
                System.out.println("커머스 플랫폼을 종료합니다.");
                break;
            }
        }

        scanner.close();
    }
}