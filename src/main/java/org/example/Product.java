package org.example;

public class Product {
    private String name;
    private int price;
    private String description;
    private int stock;

    // 상품 정보 초기화
    public Product(String name, int price, String description, int stock) {
        this.name = name;
        this.price = price;
        this.description = description;
        this.stock = stock;
    }

    // Getter
    public String getName() {
        return name;
    }
    public int getPrice() {
        return price;
    }
    public String getDescription() {
        return description;
    }
    public int getStock() {
        return stock;
    }

    // Setter
    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public void decreaseStock(int quantity) {
        this.stock -= quantity;
    }

    // 상품 출력
    public void printProduct() {
        System.out.printf("%-15s | %,11d원 | %s\n", name, price, description);
    }

    // 선택한 상품
    public void printDetail() {
        System.out.printf("선택한 상품: %s | %,d원 | %s | 재고: %d개\n", name, price, description, stock);
    }
}