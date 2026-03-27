package org.example;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String []args) {
        calculator();

    }

    public static void calculator(){
        Scanner reader = new Scanner(System.in);
        System.out.println("Welcome to simple calculator app");
        List<String> options = Arrays.asList("sum", "difference", "quit");

        while (true) {
            System.out.println("Enter your choiche:");
            String command = reader.nextLine();

            if(options.contains(command)){
                if(command.equals("quit")){
                    break;
                }

                System.out.println("Enter first num:");
                int firstNum = Integer.parseInt(reader.nextLine());

                System.out.println("Enter second num:");
                int secondNum = Integer.parseInt(reader.nextLine());

                if(command.equals("sum")){
                    System.out.println("The sum of your numbers is: " + (firstNum + secondNum));
                    continue;
                }
                System.out.println("the difference of your number is: " + (firstNum - secondNum));







            }



        }


    }
}
