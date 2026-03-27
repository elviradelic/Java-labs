package org.example;

import java.util.Random;
import java.util.Scanner;

public class Task15 {
    public static void main(String[]args){
        Scanner reader = new Scanner(System.in);
        Random random = new Random();

        System.out.println("Try to guess number between 1 and 100!");

        int randomNum = random.nextInt(100) + 1;
        int guess = 0;

        while(guess != randomNum){
            System.out.println("Enter your number: ");
            guess = reader.nextInt();
            if(guess>randomNum){
                System.out.println("High!");
            }else if (guess<randomNum){
                System.out.println("Low!");
            }else{
                System.out.println("Correct!");
            }


        }



    }

}
