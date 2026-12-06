// -------------------------------------------------------
// Assignment 1
// Written by: Your Name - Your Student ID
// For COMP 248 Section X – Fall 2025
// -------------------------------------------------------

/*
   This program has two parts:
   Question 1: Takes two times (hours, minutes) from the user,
   displays them in 24-hour format, and calculates the difference in minutes.

   Question 2: Asks for the user's favorite color, animal, and birth city,
   then generates a screen name and secret code based on the instructions.
*/

import java.util.Scanner;
import java.util.Random;

public class Assignment1 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Random rand = new Random();

        // --------------------------
        // Question 1 - Manipulating integer
        // --------------------------

        // Variables for hours and minutes of two times
        int hour1, min1, hour2, min2;

        System.out.println("=== Welcome to Assignment 1 ===");
        System.out.println("\n--- Question 1: Time Difference ---");

        // Prompt user for two times
        System.out.print("Enter first time - hour (0-23): ");
        hour1 = input.nextInt();
        System.out.print("Enter first time - minutes (0-59): ");
        min1 = input.nextInt();

        System.out.print("Enter second time - hour (0-23): ");
        hour2 = input.nextInt();
        System.out.print("Enter second time - minutes (0-59): ");
        min2 = input.nextInt();

        // Display times in 24-hour format
        System.out.printf("First time: %02d:%02d\n", hour1, min1);
        System.out.printf("Second time: %02d:%02d\n", hour2, min2);

        // Calculate difference in minutes
        int totalMinutes1 = hour1 * 60 + min1;
        int totalMinutes2 = hour2 * 60 + min2;
        int difference = Math.abs(totalMinutes2 - totalMinutes1);

        // Display difference
        System.out.println("Difference in minutes: " + difference);

        // --------------------------
        // Question 2 - User Registration
        // --------------------------

        // Clear buffer before reading strings
        input.nextLine();

        System.out.println("\n--- Question 2: User Registration ---");

        // Variables for user input
        String color, animal, city;

        // Prompt user for inputs
        System.out.print("Enter your favorite color: ");
        color = input.nextLine();
        System.out.print("Enter your favorite animal: ");
        animal = input.nextLine();
        System.out.print("Enter your birth city: ");
        city = input.nextLine();

        // Generate screen name
        String screenName = color.substring(color.length() - 3)
                + animal.substring(0, 3)
                + city.length();

        // Generate secret code
        // Step 1: Concatenate strings
        String combined = color + animal + city;

        // Step 2: Swap first and last letters
        String swapped = combined.charAt(combined.length() - 1)
                + combined.substring(1, combined.length() - 1)
                + combined.charAt(0);

        // Step 3: Capitalize first letter
        swapped = swapped.substring(0, 1).toUpperCase() + swapped.substring(1);

        // Step 4: Take first 5 chars, replace 3rd with '*'
        String firstFive = swapped.substring(0, 5);
        firstFive = firstFive.substring(0, 2) + '*' + firstFive.substring(3);

        // Step 5: Append random digit
        String secretCode = firstFive + rand.nextInt(10);

        // Display results
        System.out.println("Your screen name: " + screenName);
        System.out.println("Your secret code: " + secretCode);

        // Closing message
        System.out.println("\n=== Program Finished. Goodbye! ===");
    }
}
