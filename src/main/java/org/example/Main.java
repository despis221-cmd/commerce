package org.example;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        // Product를 담을 리스트 생성
        List<Product> electronicProducts = new ArrayList<>();
        Category electronics = new Category("전자제품", electronicProducts);
        // 상품 목록 추가
        electronicProducts.add(new Product("Galaxy S25", 1200000, "최신 안드로이드 스마트폰", 10));
        electronicProducts.add(new Product("iPhone 16", 1350000, "Apple의 최신 스마트폰", 5));
        electronicProducts.add(new Product("MacBook Pro", 2400000, "M3 칩셋이 탑재된 노트북", 3));
        electronicProducts.add(new Product("AirPods Pro", 350000, "노이즈 캔슬링 무선 이어폰", 20));

        List<Product> clothingProducts = new ArrayList<>();
        Category clothing = new Category("의류", clothingProducts);
        clothingProducts.add(new Product("Jeans", 35000, "와이드핏 청바지", 50));
        clothingProducts.add(new Product("Outer", 89000, "추운 날 입을 아우터", 30));

        List<Product> foodProducts = new ArrayList<>();
        Category food = new Category("식품", foodProducts);
        foodProducts.add(new Product("Apple", 3000, "충남 예산 사과", 100));
        foodProducts.add(new Product("Milk", 2500, "1등급 저지방 우유", 50));

        // 전체 카테고리 리스트 생성
        List<Category> allCategories = new ArrayList<>();
        allCategories.add(electronics);
        allCategories.add(clothing);
        allCategories.add(food);

        CommerceSystem system = new CommerceSystem(allCategories);
        system.start(); // 실행
    }
}