package org.example;

import java.text.DecimalFormat;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

class CommerceSystem {
    private List<Category> categories; // 카테고리 관리
    private Scanner scanner;
    private Cart cart;

    // 카테고리 데이터 받기
    public CommerceSystem(List<Category> categories) {
        this.categories = categories;
        this.scanner = new Scanner(System.in);
        this.cart = new Cart();
    }

    // Getter
    public List<Category> getCategories() {
        return categories;
    }

    public void start() { // 비지니스 로직
        while (true) {
            System.out.println("\n[ 실시간 커머스 플랫폼 메인 ]");
            // 카테고리 출력
            for (int i = 0; i < categories.size(); i++) {
                System.out.println((i + 1) + ". " + categories.get(i).getCategoryName());
            }
            System.out.println("0. 종료           | 프로그램 종료");
            System.out.println("6. 관리자 모드");

            if (!cart.empty()) {
                System.out.println("\n[ 주문 관리 ]");
                System.out.println("4. 장바구니 확인    | 장바구니를 확인 후 주문합니다.");
                System.out.println("5. 주문 취소       | 진행 중인 주문을 취소합니다.");
            }

            int input = inputNum();

            // 0 입력 시 프로그램 종료
            if (input == 0) {
                System.out.println("커머스 플랫폼을 종료합니다.");
                break;
            }

            if (input == -1) {
                continue;
            }

            // 카테고리 번호 선택 시 해당 카테고리 메뉴
            if (input > 0 && input <= categories.size()) {
                showCategoryMenu(categories.get(input - 1));
            } else if (input == 4 || input == 5) {
                if (cart.empty()) {
                    System.out.println("잘못된 입력입니다.");
                    continue;
                }

                if (input == 4) {
                    while (true) {
                        System.out.println("\n[ 장바구니 확인 ]");
                        System.out.println("1. 주문 하기");
                        System.out.println("2. 상품 제거");
                        System.out.println("3. 메인으로 돌아가기");

                        int cartChoice = inputNum();

                        if (cartChoice == -1) {
                            continue;
                        }

                        if (cartChoice == 1) {
                            System.out.println("\n아래와 같이 주문 하시겠습니까?");
                            cart.showCart();

                            System.out.println("\n1. 주문 확정      2. 메인으로 돌아가기");
                            int orderChoice = inputNum();

                            if (orderChoice == 1) {
                                cart.order();
                                break;
                            }
                        } else if (cartChoice == 2) {
                            System.out.print("제거할 상품의 이름을 입력해주세요: ");
                            String removeName = scanner.nextLine();

                            boolean isRemoved = cart.removeProductByName(removeName);
                            if (isRemoved) {
                                System.out.println("\n" + removeName + " 상품이 장바구니에서 제거되었습니다.");
                            } else {
                                System.out.println("\n해당 상품이 장바구니에 없습니다.");
                            }
                        } else if (cartChoice == 3) {
                            break;
                        } else {
                            System.out.println("잘못된 입력입니다.");
                        }

                        if (cart.empty()) {
                            break;
                        }

                    }
                } else if (input == 5) {
                    cart.clear(); // 장바구니 비우기
                    System.out.println("진행 중인 주문이 취소되었습니다.");
                }
            } else if (input == 6) { // 관리자
                Admin admin = new Admin(this.categories, this.cart); // 6 선택 시에만 생성
                admin.adminLogin();
            } else {
                System.out.println("잘못된 입력입니다.");
            }
        }
    }

    private void showCategoryMenu(Category category) { // 서브 로직
        // 카테고리 내부
        while (true) {
            System.out.println("\n[ " + category.getCategoryName() + " 카테고리 ]");

            System.out.println("1. 전체 상품 보기");
            System.out.println("2. 가격대별 필터링 (100만원 이하)");
            System.out.println("3. 가격대별 필터링 (100만원 초과)");
            System.out.println("0. 뒤로가기");

            int filter = inputNum();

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
                    System.out.println("\n[ 전체 상품 목록 ]");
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
                IntStream.range(0, products.size())
                        .forEach(i -> {
                            Product p = products.get(i);
                            DecimalFormat df = new DecimalFormat("###,###");
                            System.out.println((i + 1) + ". " + p.getName() + " | " + df.format(p.getPrice()) + "원 | " + p.getDescription()+ " | 재고: " + p.getStock() + "개");
                        });

                System.out.println("0. 뒤로가기");

                int product = inputNum();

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

                    int choice = inputNum();
                    if (choice == 1) {
                        System.out.println("\n담을 수량을 입력해 주세요.");
                        int quantity = inputNum();

                        // 재고 부족 시 경고
                        if (selected.getStock() < quantity) {
                            System.out.println("재고가 부족합니다.");
                        } else {
                            cart.add(selected, quantity);
                            System.out.println("\n" + selected.getName() + "(이)가 " + quantity + "개 장바구니에 추가되었습니다.\n");
                        }
                    }
                    else if (choice == 2) {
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

    private int inputNum() { // 중복되는 try-catch 로직을 분리
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("숫자를 입력해주세요.");
            return -1; // 에러 발생 시 -1
        }
    }
}
