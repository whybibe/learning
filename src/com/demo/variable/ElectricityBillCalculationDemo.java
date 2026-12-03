package com.demo.variable;

import java.util.Scanner;

public class ElectricityBillCalculationDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入电费使用量（度）：");
        int electricityUsage = scanner.nextInt();
        if (electricityUsage <= 0) System.out.println("输入的电费使用量有误");
        else {
            double electricityBill = calculateElectricityBill(electricityUsage);
            System.out.printf("电费使用量为：%d度，电费为：%.2f元%n", electricityUsage, electricityBill);
        }
    }

    public static double calculateElectricityBill(int electricityUsage) {
        if (electricityUsage <= 0) {
            return 0;
        } else if (electricityUsage <= 100) {
            return electricityUsage * 0.5;
        } else if (electricityUsage <= 200) {
            return 50 + (electricityUsage - 100) * 0.8;
        } else {
            return 50 + 80 + (electricityUsage - 200) * 1.2;
        }
    }
}
