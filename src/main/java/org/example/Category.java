package org.example;

import java.util.List;

class Category {
    private final String name;
    private final List<Product> products;

    // 카테고리 이름, 상품 리스트 초기화
    public Category(String categoryName, List<Product> products) {
        this.name = categoryName;
        this.products = products;
    }

    // Getter
    public String getCategoryName() {
        return name;
    }

    public List<Product> getProducts() {
        return products;
    }

    // 리스트에 상품 추가
    public void addProduct(Product product) {
        this.products.add(product);
    }
}