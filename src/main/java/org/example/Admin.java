package org.example;

import java.text.DecimalFormat;
import java.util.List;
import java.util.Scanner;

public class Admin {

    private Scanner scanner;
    private List<Category> categories;
    private Cart cart;

    public Admin(List<Category> categories, Cart cart) {
        this.scanner = new Scanner(System.in);
        this.categories = categories;
        this.cart = cart;
    }

    public void adminLogin() {
        for (int i = 0; i < 3; i++) {
            System.out.print("관리자 비밀번호를 입력해 주세요: ");
            String input = scanner.nextLine();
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

            int choice = inputNum();
            if (choice == -1) {
                continue;
            }

            if (choice == 0) {
                System.out.println("\n메인 메뉴로 돌아갑니다.");
                break; // 관리자 모드 종료
            }

            switch (choice) {
                case 1:
                    addProduct();
                    break;
                case 2:
                    editProduct();
                    break;
                case 3:
                    deleteProduct();
                    break;
                case 4:
                    printProducts();
                    break;
                default:
                    System.out.println("잘못된 입력입니다.");
            }
        }
    }

    private int inputNum() { // try-catch 로직을 분리
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("숫자를 입력해 주세요.");
            return -1; // 에러 발생 시 -1
        }
    }

    private void addProduct() {
        System.out.println("\n어느 카테고리에 상품을 추가하시겠습니까?");
        for (int i = 0; i < categories.size(); i++) {
            System.out.println((i + 1) + ". " + categories.get(i).getCategoryName());
        }

        int index = inputNum();
        if (index == -1) return; // 숫자 아님

        if (index < 1 || index > categories.size()) {
            System.out.println("잘못된 카테고리 번호입니다.");
            return;
        }

        // 선택한 카테고리
        Category targetCategory = categories.get(index - 1);

        System.out.println("\n[ " + targetCategory.getCategoryName() + " 카테고리에 상품 추가 ]");

        System.out.print("상품명을 입력해 주세요: ");
        String name = scanner.nextLine();

        // 중복 검사
        for (Product p : targetCategory.getProducts()) {
            if (p.getName().equals(name)) {
                System.out.println("\n" + name + "은(는) 이미 존재하는 상품입니다. 필요한 경우 수정을 시도하세요.");
                return;
            }
        }

        System.out.print("가격을 입력해 주세요: ");
        int price = inputNum();
        if (price == -1) return;

        System.out.print("상품 설명을 입력해 주세요: ");
        String desc = scanner.nextLine();

        System.out.print("재고수량을 입력해 주세요: ");
        int stock = inputNum();
        if (stock == -1) return;

        DecimalFormat formatter = new DecimalFormat("###,###");
        System.out.println();
        System.out.println(name + " | " + formatter.format(price) + "원 | " + desc + " | 재고: " + stock + "개");
        System.out.println("위 정보로 상품을 추가하시겠습니까?");
        System.out.println("1. 확인    2. 취소");

        int confirm = inputNum();

        if (confirm == 1) {
            Product newProduct = new Product(name, price, desc, stock);
            targetCategory.addProduct(newProduct);
            System.out.println("\n상품이 성공적으로 추가되었습니다!");
        } else {
            System.out.println("\n취소되었습니다. 메뉴로 돌아갑니다.");
        }
    }

    private void editProduct() {
        System.out.print("\n수정할 상품명을 입력해 주세요: ");
        String searchName = scanner.nextLine();

        Product target = null;

        for (Category c : categories) {
            for (Product p : c.getProducts()) {
                if (p.getName().equals(searchName)) {
                    target = p;
                    break;
                }
            }
            if (target != null) break;
        }

        if (target == null) {
            System.out.println(searchName + " 상품을 찾을 수 없습니다.");
            return;
        }

        // 상품 정보 출력
        DecimalFormat formatter = new DecimalFormat("###,###");
        System.out.println("현재 상품 정보: " + target.getName() + " | " + formatter.format(target.getPrice()) + "원 | " + target.getDescription() + " | 재고: " + target.getStock() + "개");

        System.out.println("\n수정할 항목을 선택해 주세요:");
        System.out.println("1. 가격");
        System.out.println("2. 설명");
        System.out.println("3. 재고 수량");

        int choice = inputNum();
        if (choice == -1) {
            return;
        }

        switch (choice) {
            case 1:
                System.out.println("현재 가격: " + formatter.format(target.getPrice()) + "원");
                System.out.print("새로운 가격을 입력해 주세요: ");
                int newPrice = inputNum();
                if (newPrice != -1) {
                    int oldPrice = target.getPrice();
                    target.setPrice(newPrice);
                    System.out.println("\n" + target.getName() + "의 가격이 " + formatter.format(oldPrice) + "원 → " + formatter.format(newPrice) + "원으로 수정되었습니다.");
                }
                break;

            case 2:
                System.out.println("현재 설명: " + target.getDescription());
                System.out.print("새로운 설명을 입력해 주세요: ");
                String newDesc = scanner.nextLine();
                target.setDescription(newDesc);
                System.out.println("\n" + target.getName() + "의 설명이 수정되었습니다.");
                break;

            case 3:
                System.out.println("현재 재고: " + target.getStock() + "개");
                System.out.print("새로운 재고 수량을 입력해 주세요: ");
                int newStock = inputNum();

                if (newStock != -1) {
                    int oldStock = target.getStock();
                    target.setStock(newStock);
                    System.out.println("\n" + target.getName() + "의 재고가 " + oldStock + "개 → " + newStock + "개로 수정되었습니다.");
                }
                break;

            default:
                System.out.println("잘못된 입력입니다.");
        }
    }

    private void deleteProduct() {
        System.out.print("\n삭제할 상품명을 입력해 주세요: ");
        String searchName = scanner.nextLine();

        Product target = null;
        Category belongCategory = null;

        for (Category c : categories) {
            for (Product p : c.getProducts()) {
                if (p.getName().equals(searchName)) {
                    target = p;
                    belongCategory = c;
                    break;
                }
            }
            if (target != null) break;
        }

        if (target == null) {
            System.out.println(searchName + " 상품을 찾을 수 없습니다.");
            return;
        }

        System.out.println("\n상품명: " + target.getName());
        System.out.println("정말로 이 상품을 삭제하시겠습니까? 삭제된 상품은 복구할 수 없으며, 장바구니에서도 제거됩니다.");
        System.out.println("\n1. 예          2. 아니오");

        int choice = inputNum();
        if (choice == -1) return;

        if (choice == 1) {
            belongCategory.getProducts().remove(target);

            // 장바구니 삭제
            cart.removeProduct(target);

            System.out.println("\n상품이 성공적으로 삭제되었습니다.");
        } else {
            System.out.println("\n삭제가 취소되었습니다.");
        }
    }

    private void printProducts() {
        DecimalFormat formatter = new DecimalFormat("###,###");
        int totalCount = 0;

        for (Category c : categories) {
            System.out.println("\n[ " + c.getCategoryName() + " ]");
            List<Product> products = c.getProducts();

            // 해당 카테고리에 상품이 없을 경우
            if (products.isEmpty()) {
                System.out.println("등록된 상품이 없습니다.");
                continue;
            }

            for (Product p : products) {
                System.out.println("- " + p.getName() + " | " +
                        formatter.format(p.getPrice()) + "원 | " +
                        "재고: " + p.getStock() + "개 | " +
                        p.getDescription());
                totalCount++;
            }
        }

        System.out.println("\n총 등록된 상품 수: " + totalCount + "개");
    }

}
