package org.example;

import java.text.DecimalFormat;
import java.util.List;


public class Order {
    private final Cart cart;

    public Order (Cart cart) {
        this.cart = cart;
    }
    private Customer savedMember = new Customer("despis221@gmail.com");

    public void order() {

        DecimalFormat formatter = new DecimalFormat("###,###");
        String email = Input.getString("\n고객 이메일을 입력해주세요.\n");

        Grade userGrade;
        Customer currentCustomer = null;

        if (email.equals(savedMember.getEmail())) {
            currentCustomer = savedMember;
            userGrade = currentCustomer.getGrade();
        } else {
            System.out.println("\n>> 등록되지 않은 이메일입니다. 비회원으로 진행합니다.");
            userGrade = Grade.BRONZE;
        }

        System.out.println("\n해당 유저는 " + userGrade + " 등급 이므로 " + userGrade.getDiscountRate() + "% 할인이 적용됩니다.");
        System.out.println("주문 하시겠습니까?");
        System.out.println("1. 주문 확정      2. 메인으로 돌아가기");

        String confirm = Input.getString("");

        if (confirm.equals("1")) {
            int totalOriginalPrice = 0;
            List<CartItem> cartItemList = cart.getCartItemList();
            for (CartItem item : cartItemList) {
                totalOriginalPrice += item.getProduct().getPrice() * item.getQuantity();
            }

            int discountAmount = userGrade.calculateDiscount(totalOriginalPrice);
            int finalPrice = totalOriginalPrice - discountAmount;

            System.out.println("\n주문이 완료되었습니다!");
            System.out.println("할인 전 금액: " + formatter.format(totalOriginalPrice) + "원");
            System.out.println(userGrade + " 등급 할인(" + userGrade.getDiscountRate() + "%): -" + formatter.format(discountAmount) + "원");
            System.out.println("최종 결제 금액: " + formatter.format(finalPrice) + "원");

            if (currentCustomer != null) { // 등급 변경
                currentCustomer.addOrderAmount(finalPrice);
            }

            for (CartItem item : cartItemList) {
                Product p = item.getProduct();
                int quantity = item.getQuantity();

                int oldStock = p.getStock();
                p.decreaseStock(quantity);
                System.out.println(p.getName() + " 재고가 " + oldStock + "개 -> " + p.getStock() + "개로 업데이트되었습니다.");
            }
            cart.clear(); // 장바구니 비우기
        } else {
            System.out.println("주문이 취소되었습니다.");
        }
    }
}