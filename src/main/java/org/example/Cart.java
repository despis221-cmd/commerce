package org.example;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Cart {
    private List<CartItem> cartItemList;

    public Cart() { // 리스트 생성
        this.cartItemList = new ArrayList<>();
    }

    public void add(Product product, int quantity) {

        for (CartItem item : cartItemList) {
            if (item.getProduct().getName().equals(product.getName())) { // 이름으로 비교
                if (item.getQuantity() + quantity > product.getStock()) {
                    int remain = product.getStock() - item.getQuantity();
                    System.out.println("재고가 부족합니다. (현재 장바구니: " + item.getQuantity() + "개, 남은 수량: " + remain + "개)");
                    return;
                }

                item.addQuantity(quantity);
                System.out.println("\n" + product.getName() + "의 수량이 " + quantity + "개 추가되었습니다.");
                return;
            }
        }

        if (quantity > product.getStock()) {
            System.out.println("재고가 부족합니다. (현재 재고: " + product.getStock() + "개)");
            return;
        }

        CartItem newItem = new CartItem(product, quantity);
        this.cartItemList.add(newItem); // 리스트에 추가
        System.out.println("\n" + product.getName() + "가 " + quantity + "개 장바구니에 추가되었습니다.");
    }

    public boolean empty() {
        return cartItemList.isEmpty();
    }

    public void clear() {
        cartItemList.clear();
    }

    public void removeProduct(Product product) {
        cartItemList.removeIf(item -> item.getProduct().equals(product));
    }

    public void showCart() {
        DecimalFormat formatter = new DecimalFormat("###,###");
        System.out.println("\n[ 장바구니 내역 ]");

        int totalPrice = 0; // 총 금액을 담을 변수
        for (CartItem item : cartItemList) {
            Product p = item.getProduct();
            int quantity = item.getQuantity();
            System.out.println(p.getName() + " | " + formatter.format(p.getPrice()) + "원 | " + p.getDescription() + " | 수량: " + quantity + "개");
            totalPrice += p.getPrice() * quantity; // 총 금액 합계
        }

        System.out.println("\n[ 총 주문 금액 ]");
        System.out.println(formatter.format(totalPrice) + "원");
    }

    public void order() {
        Scanner scanner = new Scanner(System.in);
        DecimalFormat formatter = new DecimalFormat("###,###");

        System.out.println("\n고객 이메일을 입력해주세요.");
        String email = scanner.nextLine();

        Grade userGrade;

        if (email.equals("despis221@gmail.com")) {
            userGrade = Grade.BRONZE; // 회원 등급
        } else {
            System.out.println("\n>> 등록되지 않은 이메일입니다. 비회원으로 진행합니다.");
            userGrade = Grade.BRONZE;
        }

        System.out.println("\n해당 유저는 " + userGrade + " 등급 이므로 " + userGrade.getDiscountRate() + "% 할인이 적용됩니다.");
        System.out.println("주문 하시겠습니까?");
        System.out.println("1. 주문 확정      2. 메인으로 돌아가기");

        String confirm = scanner.nextLine();

        if (confirm.equals("1")) {
            int totalOriginalPrice = 0;
            for (CartItem item : cartItemList) {
                totalOriginalPrice += item.getProduct().getPrice() * item.getQuantity();
            }

            int discountAmount = userGrade.calculateDiscount(totalOriginalPrice);
            int finalPrice = totalOriginalPrice - discountAmount;

            System.out.println("\n주문이 완료되었습니다!");
            System.out.println("할인 전 금액: " + formatter.format(totalOriginalPrice) + "원");
            System.out.println(userGrade + " 등급 할인(" + userGrade.getDiscountRate() + "%): -" + formatter.format(discountAmount) + "원");
            System.out.println("최종 결제 금액: " + formatter.format(finalPrice) + "원");

            for (CartItem item : cartItemList) {
                Product p = item.getProduct();
                int quantity = item.getQuantity();

                int oldStock = p.getStock();
                p.decreaseStock(quantity);
                System.out.println(p.getName() + " 재고가 " + oldStock + "개 -> " + p.getStock() + "개로 업데이트되었습니다.");
            }
            cartItemList.clear(); // 장바구니 비우기
        } else {
            System.out.println("주문이 취소되었습니다.");
        }
    }

    public boolean removeProductByName(String name) {
        int oldSize = cartItemList.size();

        // 같지 않은 것만 남기기
        this.cartItemList = cartItemList.stream()
                .filter(item -> !item.getProduct().getName().equals(name))
                .collect(Collectors.toList());

        return cartItemList.size() < oldSize;
    }
}
