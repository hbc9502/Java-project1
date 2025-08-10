package org.example;

import java.util.Scanner;
import java.util.InputMismatchException;
//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
public class Main {
    public static void main(String[] args) {
        System.out.println("Hello and welcome!");

        //데모출력
        for (int i = 1; i <= 5; i++) {
            System.out.println("i = " + i);
        }

        // 사용자 입력 받아 숫자 출력
        try {
            Scanner sc = new Scanner(System.in);
            while (true) {
                System.out.print("Enter a number (0 exit): ");

                int n;


                try {
                    n = sc.nextInt();

                } catch (InputMismatchException e) {
                    System.out.println("Please enter a number");
                    sc.nextInt();
                    continue;
                }

                if (n == 0) {
                    System.out.println("exit");
                    break;
                }

                if (n < 0) {
                    System.out.println("Number must be greater than or equal to zero");
                    continue;
                }

                int sum = sumFromOne(n);
                System.out.println("합계 : " + sum);

            }
        } catch (Exception e) {}
    }

    public static int sumFromOne(int n) {
        if (n < 0) throw new IllegalArgumentException("n must be >= 0");
        return n * (n + 1) / 2;
    }
}