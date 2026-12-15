package com.demo.loopfor;

import java.util.Scanner;

public class TwoNumberSumDemo {
    public static void main(String[] args) {
        int num1 = 0, num2 = 1;
        System.out.println("请输入需要求得的项数：");
        Scanner scanner = new Scanner(System.in);
        int count = scanner.nextInt();
        if (count <= 3) {
            System.out.println("请输入一个大于3的整数");
            return;
        }
        int num3 = 0;
        for (int i = 0; i <= count - 3; i++) {
            num3 = num1 + num2;
            num1 = num2;
            num2 = num3;
        }
        System.out.println("第" + count + "项的值为：" + num3);
    }
}
