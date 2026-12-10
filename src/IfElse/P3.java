package IfElse;

import java.util.Scanner;

public class P3 {
    static void main(String[] args) {
        Scanner SC1=new Scanner(System.in);
        System.out.print("Enter the First Number:");

        long first= SC1.nextLong();

        Scanner SC2=new Scanner(System.in);
        System.out.print("Enter the second Number:");

        long Second= SC2.nextLong();

        if(first>Second){
            System.out.println(first+" Number is greater");
        }

        else if(first<Second){
            System.out.println(Second+" Number is greater");
        }

        else {
            System.out.println("Number is equal");
        }


    }
}
