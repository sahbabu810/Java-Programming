package NestedIfElse;

import java.util.Scanner;

public class P1 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter Your Percentage : ");
        byte per=sc.nextByte();

        System.out.println("You have tc: ");
        char ch=sc.next().charAt(0);

        System.out.println("Enter your pcm marks: ");
        byte marks=sc.nextByte();

        if(per>50){
            if(ch=='Y'){
                if(marks>=60){
                    System.out.println("You are eligible ");
                }

            }
            else {
                System.out.println("U have not eligible for Tc reason ");
            }

        }
        else{
            System.out.println("Not eligible for percentage reason ");
        }

    }
}
