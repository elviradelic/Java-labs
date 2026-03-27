package org.example;

import java.util.Scanner;

public class Task8 {
     public static void main(String []args){
         Scanner reader = new Scanner(System.in);

         System.out.println("Enter your age:" );
         int age = reader.nextInt();
         if(age>=18){
             System.out.println("You are eligible to vote.");
         }else{
             System.out.println("You are not eligible to vote.");
         }



     }
}
