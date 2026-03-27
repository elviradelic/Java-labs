package org.example;

import java.util.Scanner;

public class Task6 {
    public static void main(String []args){
        Scanner reader = new Scanner(System.in);
        System.out.println("Please enter a number: ");
        int num = reader.nextInt();
        if (num % 2 == 0){
            System.out.println("Number is even.");
        }else {
            System.out.println("Number is odd.");
        }



    }

}

