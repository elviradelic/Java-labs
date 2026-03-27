package org.example;

import java.util.Scanner;

public class Task9 {
    public static void main(String []args){
        Scanner reader = new Scanner(System.in);

        System.out.println("Enter first number: ");
        int num1 = reader.nextInt();

        System.out.println("Enter second number: ");
        int num2 = reader.nextInt();

        if(num1>num2){
            System.out.println("First number is larger than second.");
        }else if (num2>num1){
            System.out.println("Second number is larger than first.");
        }else{
            System.out.println("Both number are same.");
        }





    }
}
