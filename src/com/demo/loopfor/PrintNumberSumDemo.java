package com.demo.loopfor;

public class PrintNumberSumDemo {
    public static void main(String[] args) {
        for(int num1 = 1; num1 < 6; num1++){
            for(int num2 = 1; num2 < 6; num2++) System.out.println(num1 + " + " + num2 + " = " + (num1 + num2));
        }
        for(int num3 = 1, result = 0; num3 < 6; num3++) {
            result +=  num3;
            System.out.println(result);
        }
    }
}
