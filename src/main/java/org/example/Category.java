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

    // Getter
    public String getCategoryName() {
        return name;
    }

    public List<Product> getProducts() {
        return products;
    }

    // Setter
    public void setCategoryName(String name) {
        this.name = name;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }

    // 리스트에 상품 추가
    public void addProduct(Product product) {
        this.products.add(product);
    }
}