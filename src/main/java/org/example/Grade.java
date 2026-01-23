package org.example;

public enum Grade {
    BRONZE(0),
    SILVER(5),
    GOLD(10),
    PLATINUM(15);

    private final int discount;

    Grade(int discountRate) {
        this.discount = discountRate;
    }

    public int getDiscountRate() {
        return discount;
    }

    // 할인 금액 계산
    public int calculateDiscount(int price) {
        return (int) (price * (discount / 100.0));
    }

    public static Grade decideGrade(int totalAmount) {
        if (totalAmount >= 2000000) {
            return PLATINUM;
        } else if (totalAmount >= 1000000) {
            return GOLD;
        } else if (totalAmount >= 500000) {
            return SILVER;
        } else {
            return BRONZE;
        }
    }
}