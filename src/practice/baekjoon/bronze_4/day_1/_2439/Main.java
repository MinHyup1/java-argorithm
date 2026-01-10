package src.practice.baekjoon.bronze_4.day_1._2439;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int spaceCnt = 0;
        int startCnt = 0;

        for (int i = 1; i < n +1 ; i++) {
            startCnt = i;
            spaceCnt = n - i;

            // 공백의 갯수
            for (int j = 0; j < spaceCnt; j++) {
                System.out.print(" ");
            }

            // 별의 갯수
            for (int k = 0; k < startCnt; k++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
