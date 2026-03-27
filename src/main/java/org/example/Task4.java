package org.example;

import java.util.Scanner;

public class Task4 {
    public static void main(String[]args){
        Scanner reader = new Scanner(System.in);
        System.out.println("Unesi temperaturu u celzijusima: ");
        double celz = reader.nextDouble();
        double fahr = celz * 9/5 + 32;
        System.out.println("Temperatura u fahrima je: " + fahr);



    }
}
