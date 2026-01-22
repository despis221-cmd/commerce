package org.example;

import java.text.DecimalFormat;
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
            System.out.println("0. 종료           | 프로그램 종료");
            System.out.println("6. 관리자 모드");

            if (!cart.empty()) {
                System.out.println("\n[ 주문 관리 ]");
                System.out.println("4. 장바구니 확인    | 장바구니를 확인 후 주문합니다.");
                System.out.println("5. 주문 취소       | 진행 중인 주문을 취소합니다.");
            }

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
            } else if (input == 4 || input == 5) {
                if (cart.empty()) {
                    System.out.println("잘못된 입력입니다.");
                    continue;
                }

                if (input == 4) {
                    System.out.println("\n아래와 같이 주문 하시겠습니까?");
                    cart.showCart();

                    System.out.println("\n1. 주문 확정      2. 메인으로 돌아가기");
                    int orderChoice = inputNum();

                    if (orderChoice == 1) {
                        cart.order();
                    }

                } else if (input == 5) {
                    cart.clear(); // 장바구니 비우기
                    System.out.println("진행 중인 주문이 취소되었습니다.");
                }
            } else if (input == 6) { // 관리자
                Admin admin = new Admin(this.categories, this.cart); // 6 선택 시에만 생성
                admin.adminLogin();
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

                DecimalFormat formatter = new DecimalFormat("###,###");
                System.out.println("\n" + selected.getName() + " | " + formatter.format(selected.getPrice()) + "원 | " + selected.getDescription());
                System.out.println("\n위 상품을 장바구니에 추가하시겠습니까?");
                System.out.println("1. 확인        2. 취소");

                int choice = inputNum();
                if (choice == 1) {
                    System.out.println("\n담을 수량을 입력해 주세요.");
                    int quantity = inputNum();

                    // 재고 부족 시 경고
                    if (selected.getStock() < quantity) {
                        System.out.println("재고가 부족합니다.");
                    } else {
                        cart.add(selected, quantity);
                        System.out.println("\n" + selected.getName() + "(이)가 " + quantity + "개 장바구니에 추가되었습니다.");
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
