package org.example;

public class Customer {
    String customerName;
    String email;
    String grade;
    int totalAmount;

    // 고객 초기화
    public Customer(String customerName, String email) {
        this.customerName = customerName;
        this.email = email;
        this.totalAmount = 0; // 초기 주문 금액
        this.grade = "브론즈"; // 초기 등급
    }

    // 주문 발생 시 금액 합산, 등급 업데이트
    public void addOrderAmount(int amount) {
        this.totalAmount += amount;
        updateGrade();
    }

    // 등급 업데이트 (호출 불필요 private 사용)
    private void updateGrade() {
        if (totalAmount < 500000) {
            this.grade = "브론즈";
        } else if (totalAmount < 1000000) {
            this.grade = "실버";
        } else if (totalAmount < 2000000) {
            this.grade = "골드";
        } else {
            this.grade = "플레티넘";
        }
    }
}
