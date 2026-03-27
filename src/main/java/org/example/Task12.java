package org.example;

import java.util.Scanner;

public class Task12 {
    public static void main(String []args){
        Scanner reader = new Scanner(System.in);
        System.out.println("Enter your username: ");
        String username = reader.nextLine();
        System.out.println("Enter your password: ");
        int password = reader.nextInt();
        if (username.equals("admin") && password == 1234){
            System.out.println("Welcome admin!");
        }else{
            System.out.println("Access denied!");
        }




    }
}
