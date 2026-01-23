package org.example;

import java.util.List;

class CommerceSystem {
    private final List<Category> categories; // 카테고리 관리
    private final Cart cart;
    private final Order order;
    private final CategoryMenu categoryMenu;

    // 카테고리 데이터 받기
    public CommerceSystem(List<Category> categories) {
        this.categories = categories;
        this.cart = new Cart();
        this.order = new Order(this.cart);
        this.categoryMenu = new CategoryMenu(this.cart);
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

            int input = Input.getInt("");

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
                categoryMenu.showCategoryMenu(categories.get(input - 1));
            } else if (input == 4 || input == 5) {
                if (cart.empty()) {
                    System.out.println("잘못된 입력입니다.");
                    continue;
                }

                if (input == 4) {
                    while (true) {
                        System.out.println("\n[ 장바구니 확인 ]");
                        System.out.println("1. 주문 하기");
                        System.out.println("2. 상품 제거");
                        System.out.println("3. 메인으로 돌아가기");

                        int cartChoice = Input.getInt("");

                        if (cartChoice == -1) {
                            continue;
                        }

                        if (cartChoice == 1) {
                            System.out.println("\n아래와 같이 주문 하시겠습니까?");
                            cart.showCart();

                            System.out.println("\n1. 주문 확정      2. 메인으로 돌아가기");
                            int orderChoice = Input.getInt("");

                            if (orderChoice == 1) {
                                order.order();
                                break;
                            }
                        } else if (cartChoice == 2) {
                            String removeName = Input.getString("제거할 상품의 이름을 입력해주세요: ");

                            boolean isRemoved = cart.removeProductByName(removeName);
                            if (isRemoved) {
                                System.out.println("\n" + removeName + " 상품이 장바구니에서 제거되었습니다.");
                            } else {
                                System.out.println("\n해당 상품이 장바구니에 없습니다.");
                            }
                        } else if (cartChoice == 3) {
                            break;
                        } else {
                            System.out.println("잘못된 입력입니다.");
                        }

                        if (cart.empty()) {
                            break;
                        }

                    }
                } else {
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
}
