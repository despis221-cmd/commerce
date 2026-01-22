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
}
