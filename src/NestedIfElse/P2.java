package NestedIfElse;

import java.util.Scanner;

public class P2 {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Your age: ");
        int age=sc.nextInt();
        System.out.println("Do u have complete ug dgree: ");
        char ch=sc.next().charAt(0);

        System.out.println("Enter Your Technical Score: ");

        int score=sc.nextInt();

        if(age>=18){
            if(ch=='y'){
                if(score>=60){
                    System.out.println("u are selected");
                }
                else {
                    System.out.println("u are not selected due to low score");
                }

            }
            else {
                System.out.println("Ur ug are not completed ");
            }
        }
        else{
            System.out.println("Condidate  not Selected ");
        }

    }
}
