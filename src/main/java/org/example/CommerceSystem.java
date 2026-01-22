package org.example;

import java.util.List;
import java.util.Scanner;

class CommerceSystem {
    private List<Category> categories; // 카테고리 관리
    private Scanner scanner;
    private Cart cart;

    // 카테고리 데이터 받기
    public CommerceSystem(List<Category> categories) {
        this.categories = categories;
        this.scanner = new Scanner(System.in);
        this.cart = new Cart();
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

            int input = inputNum();

            // 0 입력 시 프로그램 종료
            if (input == 0) {
                System.out.println("커머스 플랫폼을 종료합니다.");
                break;
            }

            if (input == -1) {
                continue;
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

            int input = inputNum();

            // 0 입력 시 전체 메뉴
            if (input == 0) {
                return;
            }

            if (input == -1) {
                continue;
            }

            // 상품 번호 선택 시 상세 정보 출력
            if (input > 0 && input <= products.size()) {
                Product selected = products.get(input - 1);
                selected.printDetail(); // 출력을 Product로 위임

                System.out.println("\n위 상품을 장바구니에 추가하시겠습니까?");
                System.out.println("1. 확인        2. 취소");

                int choice = inputNum();
                if (choice == 1) {
                    System.out.println("담을 수량을 입력해 주세요.");
                    int quantity = inputNum();

                    // 재고 부족 시 경고
                    if (selected.getStock() < quantity) {
                        System.out.println("재고가 부족합니다.");
                    } else {
                        cart.add(selected, quantity);
                        System.out.println(selected.getName() + "(이)가 " + quantity + "개 장바구니에 추가되었습니다.");
                    }
                }
            } else {
                System.out.println("잘못된 입력입니다.");
            }
        }
    }

    private int inputNum() { // 중복되는 try-catch 로직을 분리
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("숫자를 입력해주세요.");
            return -1; // 에러 발생 시 -1
        }
    }
}
