package com.demo.switchdemo;

import java.util.Scanner;

public class SeasonJudgmentDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入月份：");
        int month = scanner.nextInt();
        // 使用switch穿透知识点来优化代码
        switch (month) {
            case 3:
            case 4:
            case 5:
                System.out.println("春季");
                break;
            case 6:
            case 7:
            case 8:
                System.out.println("夏季");
                break;
            case 9:
            case 10:
            case 11:
                System.out.println("秋季");
                break;
            case 12:
            case 1:
            case 2:
                System.out.println("冬季");
                break;
            default:
                System.out.println("输入的月份有误");
        }
        /*JDK14引入的switch表达式新特性
        包括箭头->
        case后可以写入多个值
        switch可以有运行结果
        yield关键字*/
        String season = switch (month) {
            case 3, 4, 5 -> {
                yield "春季";
            }
            // 需要运行的语句只有一句时，可以省略大括号和yield关键字
            case 6, 7, 8 -> "夏季";
            // 自带break，不会发生穿透
            case 9, 10, 11 -> "秋季";
            case 12, 1, 2 -> "冬季";
            default -> "输入的月份有误";
        };
        System.out.println(season);
    }
}
