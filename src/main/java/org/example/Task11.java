package org.example;

import java.util.Scanner;

public class Task11 {
    public static void main(String []args){
        Scanner reader = new Scanner(System.in);

        System.out.println("Enter your password: ");
        String password = reader.nextLine();
        if (password.equals("JavaRocks")){
            System.out.println("Access Granted!");
        }else{
            System.out.println("Access Denied!");
        }


    }


}
