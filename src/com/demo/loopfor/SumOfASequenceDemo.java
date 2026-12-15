package com.demo.loopfor;

import java.util.Scanner;

public class SumOfASequenceDemo {
    public static void main(String[] args) {
        int sum = 0;
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入需要计算的项数：");
        int number = scanner.nextInt();
        if(number <= 0) {
            System.out.println("请输入一个大于0的整数");
            return;
        }
        for (int i = 1; i<=number; i++){
            if(i % 2 == 0) sum -= i;
            else sum += i;
        }
        System.out.println("前" + number + "项的结果为：" + sum);
    }
}