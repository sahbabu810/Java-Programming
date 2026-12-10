package NestedIfElse;

import java.util.Scanner;

public class P3 {
    static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Employe regular or not ");
        char reg=sc.next().charAt(0);

        System.out.println("Enter Your Experice: ");
        int exp=sc.nextInt();

        System.out.println("Enter your performance rating :");
        int perf=sc.nextInt();

        if(reg=='y'){
            if(exp>=2){
                if(perf>=4 && perf==5){
                    System.out.println("Salary increase");
                }
                else {
                    System.out.println("Performance Improvement Required ");
                }

            }
            else {
                System.out.println("Experience Not Sufficient ");
            }

        }
        else{
            System.out.println("Permanent Employee Required ");
        }
    }
}
