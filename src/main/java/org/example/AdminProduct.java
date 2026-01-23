package org.example;

import java.text.DecimalFormat;
import java.util.List;

public class AdminProduct {

    private final List<Category> categories;
    private final Cart cart;

    public AdminProduct(List<Category> categories, Cart cart) {
        this.categories = categories;
        this.cart = cart;
    }

    public void addProduct() {
        System.out.println("\n어느 카테고리에 상품을 추가하시겠습니까?");
        for (int i = 0; i < categories.size(); i++) {
            System.out.println((i + 1) + ". " + categories.get(i).getCategoryName());
        }

        int index = Input.getInt("");
        if (index == -1) return; // 숫자 아님

        if (index < 1 || index > categories.size()) {
            System.out.println("잘못된 카테고리 번호입니다.");
            return;
        }

        // 선택한 카테고리
        Category targetCategory = categories.get(index - 1);

        System.out.println("\n[ " + targetCategory.getCategoryName() + " 카테고리에 상품 추가 ]");

        String name = Input.getString("상품명을 입력해 주세요: ");

        // 중복 검사
        for (Product p : targetCategory.getProducts()) {
            if (p.getName().equals(name)) {
                System.out.println("\n" + name + "은(는) 이미 존재하는 상품입니다. 필요한 경우 수정을 시도하세요.");
                return;
            }
        }

        int price = Input.getInt("가격을 입력해 주세요: ");
        if (price == -1) return;

        String desc = Input.getString("상품 설명을 입력해 주세요: ");

        int stock = Input.getInt("재고수량을 입력해 주세요: ");
        if (stock == -1) return;

        DecimalFormat formatter = new DecimalFormat("###,###");
        System.out.println();
        System.out.println(name + " | " + formatter.format(price) + "원 | " + desc + " | 재고: " + stock + "개");
        System.out.println("위 정보로 상품을 추가하시겠습니까?");
        System.out.println("1. 확인    2. 취소");

        int confirm = Input.getInt("");

        if (confirm == 1) {
            Product newProduct = new Product(name, price, desc, stock);
            targetCategory.addProduct(newProduct);
            System.out.println("\n상품이 성공적으로 추가되었습니다!");
        } else {
            System.out.println("\n취소되었습니다. 메뉴로 돌아갑니다.");
        }
    }

    public void editProduct() {
        String searchName = Input.getString("\n수정할 상품명을 입력해 주세요: ");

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

        int choice = Input.getInt("");
        if (choice == -1) {
            return;
        }

        switch (choice) {
            case 1:
                System.out.println("현재 가격: " + formatter.format(target.getPrice()) + "원");
                int newPrice = Input.getInt("새로운 가격을 입력해 주세요: ");
                if (newPrice != -1) {
                    int oldPrice = target.getPrice();
                    target.setPrice(newPrice);
                    System.out.println("\n" + target.getName() + "의 가격이 " + formatter.format(oldPrice) + "원 → " + formatter.format(newPrice) + "원으로 수정되었습니다.");
                }
                break;

            case 2:
                System.out.println("현재 설명: " + target.getDescription());
                String newDesc = Input.getString("새로운 설명을 입력해 주세요: ");
                target.setDescription(newDesc);
                System.out.println("\n" + target.getName() + "의 설명이 수정되었습니다.");
                break;

            case 3:
                System.out.println("현재 재고: " + target.getStock() + "개");
                int newStock = Input.getInt("새로운 재고 수량을 입력해 주세요: ");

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

    public void deleteProduct() {
        String searchName = Input.getString("\n삭제할 상품명을 입력해 주세요: ");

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

        int choice = Input.getInt("");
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

    public void printProducts() {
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
