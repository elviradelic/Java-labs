package org.example;

import java.util.Scanner;

public class Task13 {
    public static void main(String []args){
        Scanner reader = new Scanner(System.in);

        System.out.println("Enter number: ");
        int num = reader.nextInt();
        for(int i = num; i>=1; i--){
            System.out.println(i);
        }




    }
}
