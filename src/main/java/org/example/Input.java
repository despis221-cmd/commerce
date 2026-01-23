package org.example;

import java.util.Scanner;

public class Input { // 입력 분리
    private static final Scanner scanner = new Scanner(System.in);

    public static String getString(String text) {
        System.out.println(text);
        return scanner.nextLine();
    }

    public static int getInt(String text) {
        System.out.println(text);
        String input = scanner.nextLine();
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            System.out.println("숫자를 입력해주세요.");
            return -1; // 에러 발생 시 -1
        }
    }

}
