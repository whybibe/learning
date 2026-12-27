package com.demo.loopwhile;

public class FoldingPaperDemo {
    public static void main(String[] args) {
        double mountEverest = 8848860.0;
        double paper = 0.1;
        int count = 0;
        while(paper < mountEverest){
            paper += paper;
            count++;
        }
        System.out.println("需要折叠" + count + "次才能超过珠穆朗玛峰的高度");
    }
}
