package org.example;

public class Customer {
    private String email;
    private Grade grade;
    private int totalAmount;


    // 고객 초기화
    public Customer(String email) {
        this.email = email;
        this.totalAmount = 0; // 초기 주문 금액
        this.grade = Grade.BRONZE; // 초기 등급
    }

    public String getEmail() {
        return email;
    }

    public Grade getGrade() {
        return grade;
    }

    public int getTotalAmount() {
        return totalAmount;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // 금액과 등급은 내부에서 변경
    // 주문 발생 시 금액 합산, 등급 업데이트
    public void addOrderAmount(int amount) {
        this.totalAmount += amount;
        this.grade = Grade.decideGrade(this.totalAmount);
    }
}
