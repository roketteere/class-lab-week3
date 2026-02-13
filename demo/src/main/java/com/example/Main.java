package com.example;

import java.util.Scanner;

// Program that adds 10 to a number until the user quits the program

public class Main {
    public static void main(String[] args) {
        // open a scanner to read user input
        Scanner scanner = new Scanner(System.in);
        // Initialze the input variable using equals operator
       String input = "";
        // Loop until the user types "quit"
        while (!input.equals("quit")) {
            // Prompt the user for input
            System.out.print("Enter a number to add 10 to or type 'quit' to quit:");
            input = scanner.nextLine();

            // Validate and/or process the input
            if (input.equals("quit")) {
                System.out.println("Quitting program");
            }
            try {
                int number = Integer.parseInt(input);
                int result = number + 10;
                System.out.println("Result: " + result);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number or type 'quit' to quit.");
            }
        }
        scanner.close();
      
    }
}