package com.demo.variable;

import java.util.Scanner;

public class PriceCalculateDemo {
    public static void main(String[] args) {
        /*全场商品满10减8
                满50减30
                满100减50
                满200减90
        会员卡全场8折，与上述减免活动不能同时使用*/
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入商品价格：");
        double price = scanner.nextDouble();
        if (price < 0){
            System.out.println("输入价格有误");
        }
        else if(price < 10){
            System.out.printf("最实惠的商品价格为会员价：%.2f元%n", price*0.8);
        }
        else if(price < 50){
            System.out.printf("最实惠的商品价格为：%.2f元%n", Math.min(price * 0.8, price - 8));
        }
        else if(price < 100){
            System.out.printf("最实惠的商品价格为：%.2f元%n", Math.min(price * 0.8, price - 30));
        }
        else if(price < 200){
            System.out.printf("最实惠的商品价格为：%.2f元%n", Math.min(price * 0.8, price - 50));
        }
        else if(price >= 200){
            System.out.printf("最实惠的商品价格为：%.2f元%n", Math.min(price * 0.8, price - 90));
        }
    }
}
