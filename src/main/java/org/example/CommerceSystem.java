package org.example;

import java.util.List;
import java.util.Scanner;

class CommerceSystem {
    private List<Category> categories; // 카테고리 관리
    private Scanner scanner;

    // 카테고리 데이터 받기
    public CommerceSystem(List<Category> categories) {
        this.categories = categories;
        this.scanner = new Scanner(System.in);
    }

    // Getter
    public List<Category> getCategories() {
        return categories;
    }

    public void start() { // 비지니스 로직
        while (true) {
            System.out.println("\n[ 실시간 커머스 플랫폼 메인 ]");
            // 카테고리 출력
            for (int i = 0; i < categories.size(); i++) {
                System.out.println((i + 1) + ". " + categories.get(i).getCategoryName());
            }
            System.out.println("0. 종료      | 프로그램 종료");
            System.out.print("입력: ");

            int input = -1;

            // 입력 오류 처리
            try {
                input = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("숫자를 입력해주세요.");
                continue; // 다시 반복
            }

            // 0 입력 시 프로그램 종료
            if (input == 0) {
                System.out.println("커머스 플랫폼을 종료합니다.");
                break;
            }

            // 카테고리 번호 선택 시 해당 카테고리 메뉴
            if (input > 0 && input <= categories.size()) {
                showCategoryMenu(categories.get(input - 1));
            } else {
                System.out.println("잘못된 입력입니다.");
            }
        }
    }

    private void showCategoryMenu(Category category) { // 서브 로직
        // 카테고리 내부
        while (true) {
            System.out.println("\n[ " + category.getCategoryName() + " 카테고리 ]");
            List<Product> products = category.getProducts();

            // 상품 목록 출력
            for (int i = 0; i < products.size(); i++) {
                Product p = products.get(i);
                System.out.print((i+1) + ". "); // 상품 번호 출력
                p.printProduct(); // 출력 책임 위임
            }
            System.out.println("0. 뒤로가기");

            System.out.print("입력: ");
            int input = -1;

            // 입력 오류 방지
            try {
                input = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("숫자를 입력해주세요.");
                continue;
            }

            // 0 입력 시 전체 메뉴
            if (input == 0) {
                return;
            }

            // 상품 번호 선택 시 상세 정보 출력
            if (input > 0 && input <= products.size()) {
                Product selected = products.get(input - 1);
                System.out.printf("선택한 상품: %s | %,d원 | %s | 재고: %d개\n",
                        selected.getName(), selected.getPrice(), selected.getDescription(), selected.getStock());
            } else {
                System.out.println("잘못된 입력입니다.");
            }
        }
    }
}
