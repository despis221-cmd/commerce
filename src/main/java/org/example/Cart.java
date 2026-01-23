package org.example;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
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

    public List<CartItem> getCartItemList() {
        return this.cartItemList;
    }

    public int calculate() {
        int total = 0;
        for (CartItem item : cartItemList) {
            total += item.getProduct().getPrice() * item.getQuantity();
        }
        return total;
    }



    public void showCart() {
        DecimalFormat formatter = new DecimalFormat("###,###");
        System.out.println("\n[ 장바구니 내역 ]");

        for (CartItem item : cartItemList) {
            Product p = item.getProduct();
            int quantity = item.getQuantity();
            System.out.println(p.getName() + " | " + formatter.format(p.getPrice()) + "원 | " + p.getDescription() + " | 수량: " + quantity + "개");
        }

        System.out.println("\n[ 총 주문 금액 ]");
        System.out.println(formatter.format(calculate()) + "원");
    }

    public boolean removeProductByName(String name) {
        int oldSize = cartItemList.size();
        this.cartItemList = cartItemList.stream()
                .filter(item -> !item.getProduct().getName().equals(name))
                .collect(Collectors.toList());
        return cartItemList.size() < oldSize;
    }
}
