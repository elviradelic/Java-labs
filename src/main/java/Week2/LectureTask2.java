package Week2;

import java.util.Scanner;

public class LectureTask2 {
    public static void main(String[]args){
        Scanner reader = new Scanner(System.in);
        System.out.println("Enter first number1: ");
        int num1 = reader.nextInt();
        System.out.println("Enter second number2: ");
        int num2 = reader.nextInt();
        System.out.println("Sum of numbers is: " + sum(num1, num2));




    }
    public static int sum(int num1, int num2){
        return num1 + num2;

    }
}
