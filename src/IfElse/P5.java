package IfElse;


import java.util.Scanner;

public class P5 {
    static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the marks: ");
        double mark=sc.nextDouble();
        if(mark<0 || mark>100){
            System.out.println("Invalid mark");
        }
        else if(mark>=90){
            System.out.println(" Grade A");

        }
        else if(mark>=75){
            System.out.println(" Grade B");
        }
        else if(mark>=60){
            System.out.println(" Grade C");
        }
        else if(mark>=40){
            System.out.println(" Grade D");
        }

        else {
            System.out.println("Fail");
        }
    }
}
