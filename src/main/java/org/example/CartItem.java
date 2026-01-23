package org.example;

public class CartItem {
    private final Product product;
    private int quantity;

    public CartItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity; // 실제 재고와 장바구니 수량을 비교해야 해서 stock과 분리
    }

    public void addQuantity(int count) {
        this.quantity += count;
    }

    // Getter
    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }
}
