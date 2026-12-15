package com.demo.loopwhile;

public class WhileJumpDemo {
    public static void main(String[] args) {
        int count = 0;
        while (count < 10) {
            System.out.println("跳跃第" + (count + 1) + "次");
            count++;
        }
    }
}
