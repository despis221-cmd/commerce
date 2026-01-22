package org.example;

import java.util.ArrayList;
import java.util.List;

public class Cart {
    private List<CartItem> cartItemList;

    public Cart() { // 리스트 생성
        this.cartItemList = new ArrayList<>();
    }

    public void add(Product product, int quantity) {
        CartItem newItem = new CartItem(product, quantity);
        this.cartItemList.add(newItem); // 리스트에 추가
    }

    public void showCart() {
        System.out.println("\n[ 장바구니 내역 ]");

        int totalPrice = 0; // 총 금액을 담을 변수

        for (CartItem item : cartItemList) {
            Product p = item.getProduct();
            int quantity = item.getQuantity();
            System.out.println(p.getName() + " | " + p.getPrice() + "원 | " + p.getDescription() + " | 수량: " + quantity + "개");
            totalPrice += p.getPrice() * quantity; // 총 금액 합계
        }

        System.out.println("\n[ 총 주문 금액 ]");
        System.out.println(totalPrice + "원");
    }
}
