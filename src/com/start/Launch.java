package com.start;

import java.util.Scanner;

public class Launch {
    //Create a menu
    /*
    1.Welcome to employee Management System
    2. Press-1:Add Employee
    3. Press-2:Read All Employee
    4. Press-3:Delete Single Employee
    5. Press-4:Update Single Employee
    6. Press-5:Exit
    7.Enter Choice:

     */

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("******** Welcome to employee Management System******** ");

            System.out.println("1. Add Employee ");
            System.out.println("2. Read All Employee ");
            System.out.println("3. Delete Single Employee ");
            System.out.println("4. Update Single Employee ");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();



                if (choice == 5) {
                    System.out.println("Thanks For Using  ");
                    break;
                }

                switch (choice) {
                    case 1:
                        System.out.println("Add Employee Selected");
                        break;
                    case 2:
                        System.out.println("Read All Employee Selected");
                        break;
                    case 3:
                        System.out.println("Delete Employee Selected");
                        break;
                    case 4:
                        System.out.println("Application Exit");
                        break;
                    default:
                        System.out.println("Invalid Choice");


                }
            }
        }
    }

