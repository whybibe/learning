package com.demo.variable;

import java.util.Scanner;

public class TriangleCheckDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入三角形的三条边长：");
        int sideOne = scanner.nextInt();
        int sideTwo = scanner.nextInt();
        int sideThree = scanner.nextInt();
        if (sideOne <= 0 || sideTwo <= 0 || sideThree <= 0) {
            System.out.println("输入的边长有误");
        } else {
            if (sideOne + sideTwo > sideThree && sideOne + sideThree > sideTwo && sideTwo + sideThree > sideOne){
                if (sideOne == sideTwo && sideTwo == sideThree)
                    System.out.println("输入的三条边可以构成等边三角形");
                else if (sideOne == sideTwo || sideOne == sideThree || sideTwo == sideThree)
                    System.out.println("输入的三条边可以构成等腰三角形");
                else if(sideOne*sideOne+sideTwo*sideTwo==sideThree*sideThree || sideOne*sideOne+sideThree*sideThree==sideTwo*sideTwo || sideTwo*sideTwo+sideThree*sideThree==sideOne*sideOne)
                    System.out.println("输入的三条边可以构成直角三角形");
                else
                    System.out.println("输入的三条边可以构成普通三角形");
            } else {
                System.out.println("输入的三条边不能构成三角形");
            }
        }
    }
}
