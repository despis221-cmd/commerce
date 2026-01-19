package org.example;

import java.util.List;

class Category {
    private String name;
    private List<Product> products;

    // 카테고리 이름, 상품 리스트 초기화
    public Category(String categoryName, List<Product> products) {
        this.name = categoryName;
        this.products = products;
    }

    public void addProduct(Product product) {
        this.products.add(product);
    }

    // 상품 리스트 반환
    public List<Product> getProducts() {
        return products;
    }

    // 카테고리 이름 반환
    public String getCategoryName() {
        return name;
    }
}