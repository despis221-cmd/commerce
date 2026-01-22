package org.example;

import java.text.DecimalFormat;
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
        DecimalFormat formatter = new DecimalFormat("###,###");

        int totalPrice = 0;
        for (CartItem item : cartItemList) {
            totalPrice += item.getProduct().getPrice() * item.getQuantity();
        }
        System.out.println("주문이 완료되었습니다! 총 금액: " + formatter.format(totalPrice) + "원");

        for (CartItem item : cartItemList) {
            Product p = item.getProduct();
            int quantity = item.getQuantity();

            int oldStock = p.getStock();
            p.decreaseStock(quantity); // 재고 차감
            System.out.println(p.getName() + " 재고가 " + oldStock + "개 -> " + p.getStock() + "개로 업데이트되었습니다.");
        }
        cartItemList.clear();
    }
}
