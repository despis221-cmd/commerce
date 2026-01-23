package org.example;

import java.util.List;

public class Admin {
    private final AdminProduct manager;

    public Admin(List<Category> categories, Cart cart) {
        this.manager = new AdminProduct(categories, cart);
    }

    public void adminLogin() {
        for (int i = 0; i < 3; i++) {
            String input = Input.getString("관리자 비밀번호를 입력해 주세요: ");
            if (input.equals("admin123")) {
                System.out.println("\n관리자 모드에 접속합니다.");
                adminMenu();
                return;
            } else {
                int remain = 2 - i;
                if (remain > 0) {
                    System.out.println("비밀번호가 일치하지 않습니다. 다시 입력해 주세요. (남은 기회: " + remain + "번)");
                } else {
                    System.out.println("\n비밀번호 3회 오류. 메인 메뉴로 돌아갑니다.");
                }
            }
        }
    }

    // 관리자 메뉴
    private void adminMenu() {
        while (true) {
            System.out.println("\n[ 관리자 모드 ]");
            System.out.println("1. 상품 추가");
            System.out.println("2. 상품 수정");
            System.out.println("3. 상품 삭제");
            System.out.println("4. 전체 상품 현황");
            System.out.println("0. 메인으로 돌아가기");

            int choice = Input.getInt("");
            if (choice == -1) {
                continue;
            }

            if (choice == 0) {
                System.out.println("\n메인 메뉴로 돌아갑니다.");
                break; // 관리자 모드 종료
            }

            switch (choice) {
                case 1:
                    manager.addProduct();
                    break;
                case 2:
                    manager.editProduct();
                    break;
                case 3:
                    manager.deleteProduct();
                    break;
                case 4:
                    manager.printProducts();
                    break;
                default:
                    System.out.println("잘못된 입력입니다.");
            }
        }
    }


}
