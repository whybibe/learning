package com.demo.loopfor;

import java.util.Scanner;

public class NumberCountingDemo {
    public static void main(String[] args) {
        System.out.println("请输入两个整数用来表示范围：");
        Scanner scanner = new Scanner(System.in);
        int number1 = scanner.nextInt(), number2 = scanner.nextInt();
        // 这里缺少了对于输入的范围的判断，包括是否合法以及大小顺序是否争取
        if(number1 >= 0 && number2 >= 0){
            if(number1 > number2){
                int temp = number1;
                number1 = number2;
                number2 = temp;

            }
            System.out.println("您输入的范围是：" + number1 + "到" + number2);
        }
        else{
            System.out.println("输入的范围不合法");
            return;
        }
        int count1 = 0, count2 = 0;
        for (int i = number1; i <= number2; i++){
            if(i % 3 == 0) count1++;
            if(i % 5 == 0) count2++;
        }
        System.out.println("在" + number1 + "到" + number2 + "之间能被3整除的数字有" + count1 + "个");
        System.out.println("在" + number1 + "到" + number2 + "之间能被5整除的数字有" + count2 + "个");
    }
}
