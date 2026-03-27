package org.example;

import java.util.Scanner;

public class Task7 {
    public static void main(String []args){

        Scanner reader = new Scanner(System.in);
        System.out.println("Enter your score: ");
        int score = reader.nextInt();
        if(score>=90 && score<=100){
            System.out.println("Your grade is A");
        }else if(score>=80 && score<=89){
            System.out.println("Your grade is B");
        }else if(score>=70 && score<=79){
            System.out.println("Your grade is C");
        }else if(score>=60 && score<=69){
            System.out.println("Your grade is D");
        }else {
            System.out.println("Your grade is F.");
        }





    }
}
