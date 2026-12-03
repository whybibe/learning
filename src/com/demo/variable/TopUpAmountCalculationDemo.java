package com.demo.variable;

import java.util.Scanner;

public class TopUpAmountCalculationDemo {
    public static void main(String[] args) {
        /*
         * 1. 获取用户输入的充值金额
         * 2. 计算充值金额
         * 充值1000送200，门票39元/位
         * 充值2000送500，门票35元/位
         * 充值3000送700，门票35元/位
         * 充值5000送1300，门票35元/位
         * 充值10000送2500，门票30元/位
         * 充值20000送6000，门票30元/位
         * 充值50000送15000，门票30元/位
         */
        Scanner scanner = new Scanner(System.in);
        System.out.print("请输入充值金额：");
        double topUpAmount = scanner.nextDouble();
        double totalAmount = topUpAmount;
        if (totalAmount > 0) {
            if (totalAmount >= 1000 && totalAmount < 2000) totalAmount += 200;
            else if (totalAmount < 3000) totalAmount += 500;
            else if (totalAmount < 5000) totalAmount += 700;
            else if (totalAmount < 10000) totalAmount += 1300;
            else if (totalAmount < 20000) totalAmount += 2500;
            else if (totalAmount < 50000) totalAmount += 6000;
            else totalAmount += 15000;
        } else {
            System.out.println("输入金额有误");
        }
        System.out.printf("充值金额为：%.2f元%n", totalAmount);
    }
}
