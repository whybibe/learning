package com.demo.loopwhile;

import java.util.Scanner;

public class SumOfDigitsDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入一个整数：");
        int number = scanner.nextInt();
        int sum = 0;
        if (number < 0) number = -number;
        while (number > 0) {
            sum += number % 10;
            number /= 10;
        }
        System.out.println("各位数字之和为：" + sum);
    }
}
