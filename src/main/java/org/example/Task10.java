package org.example;

import java.util.Scanner;

public class Task10 {
    public static void main(String []args){

        Scanner reader = new Scanner(System.in);
        System.out.println("Enter a year: ");
        int year = reader.nextInt();
        if((year%4 == 0 && year%100 !=0) || (year % 400 == 0)){
            System.out.println("Year is leap.");
        }else{
            System.out.println("Year is not leap.");
        }



    }
}
