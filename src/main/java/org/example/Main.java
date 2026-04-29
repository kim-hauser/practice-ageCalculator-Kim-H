package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Prompt the user to enter an age:
        System.out.print("Enter your age: ");
        int age = scanner.nextInt();

        // Subtract provided age from 100:
        int yearsLeft = 100 - age;

        // Provide newAge to user:
        System.out.print("You have " + yearsLeft + " years until you are 100.");
    }
}