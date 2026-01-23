package org.example;

import java.text.DecimalFormat;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class CategoryMenu {
    private final Cart cart;

    public CategoryMenu(Cart cart) {
        this.cart = cart;
    }

    public void showCategoryMenu(Category category) {
        // 카테고리 내부
        while (true) {
            System.out.println("\n[ " + category.getCategoryName() + " 카테고리 ]");

            System.out.println("1. 전체 상품 보기");
            System.out.println("2. 가격대별 필터링 (100만원 이하)");
            System.out.println("3. 가격대별 필터링 (100만원 초과)");
            System.out.println("0. 뒤로가기");

            int filter = Input.getInt("");

            if (filter == 0) {
                return;
            }
            if (filter == -1) {
                continue;
            }

            List<Product> products;

            switch (filter) {
                case 1:
                    products = category.getProducts();
                    System.out.print("\n[ 전체 상품 목록 ]");
                    break;
                case 2:
                    products = category.getProducts().stream()
                            .filter(p -> p.getPrice() <= 1000000)
                            .collect(Collectors.toList());
                    System.out.println("\n[ 100만원 이하 상품 목록 ]");
                    break;
                case 3: // 100만원 초과
                    products = category.getProducts().stream()
                            .filter(p -> p.getPrice() > 1000000)
                            .collect(Collectors.toList());
                    System.out.println("\n[ 100만원 초과 상품 목록 ]");
                    break;
                default:
                    System.out.println("잘못된 입력입니다.");
                    continue;
            }

            // 필터링된 목록이 비어있을 경우
            if (products.isEmpty()) {
                System.out.println("조건에 맞는 상품이 없습니다.");
                continue;
            }

            // 상품 목록 출력
            while (true) {
                System.out.println();
                IntStream.range(0, products.size())
                        .forEach(i -> {
                            Product p = products.get(i);
                            DecimalFormat df = new DecimalFormat("###,###");
                            System.out.println((i + 1) + ". " + p.getName() + " | " + df.format(p.getPrice()) + "원 | " + p.getDescription()+ " | 재고: " + p.getStock() + "개");
                        });

                System.out.println("0. 뒤로가기");

                int product = Input.getInt("");

                if (product == 0) {
                    break;
                }
                if (product == -1) {
                    continue;
                }

                // 상품 번호 선택 시 상세 정보 출력
                if (product > 0 && product <= products.size()) {
                    Product selected = products.get(product - 1);
                    DecimalFormat formatter = new DecimalFormat("###,###");
                    System.out.println("\n" + selected.getName() + " | " + formatter.format(selected.getPrice()) + "원 | " + selected.getDescription());
                    System.out.println("\n위 상품을 장바구니에 추가하시겠습니까?");
                    System.out.println("1. 확인        2. 취소");

                    int choice = Input.getInt("선택 : ");
                    if (choice == -1) {
                        continue;
                    }
                    if (choice == 1) {
                        int quantity = Input.getInt("\n담을 수량을 입력해 주세요.\n");

                        if (quantity == -1) {
                            continue;
                        }
                        cart.add(selected, quantity);
                    } else if (choice == 2) {
                        System.out.println("취소되었습니다.");
                    } else {
                        System.out.println("잘못된 입력입니다.");
                    }
                } else {
                    System.out.println("잘못된 입력입니다.");
                }
            }
        }
    }
}
