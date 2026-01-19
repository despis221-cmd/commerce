package org.example;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Product> products = new ArrayList<>(); // Product를 담을 리스트 생성

        // 상품 목록 추가
        products.add(new Product("Galaxy S25", 1200000, "최신 안드로이드 스마트폰", 10));
        products.add(new Product("iPhone 16", 1350000, "Apple의 최신 스마트폰", 5));
        products.add(new Product("MacBook Pro", 2400000, "M3 칩셋이 탑재된 노트북", 3));
        products.add(new Product("AirPods Pro", 350000, "노이즈 캔슬링 무선 이어폰", 20));

        // CommerceSystem 객체 생성 및 실행
        CommerceSystem commerceSystem = new CommerceSystem(products);
        commerceSystem.start();

    }
}