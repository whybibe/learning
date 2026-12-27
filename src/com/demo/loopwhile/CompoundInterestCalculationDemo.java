package com.demo.loopwhile;

public class CompoundInterestCalculationDemo {
    public static void main(String[] args) {
        double principal = 100000;
        double rate = 0.017;
        int count = 0;
        while (principal < 200000){
            principal += principal * rate;
            count++;
        }
        System.out.println(count + "年之后能实现本金翻倍");
    }
}
