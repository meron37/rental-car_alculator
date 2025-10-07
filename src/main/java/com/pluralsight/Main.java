package com.pluralsight;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner myscanner = new Scanner(System.in);

        // Fixed (can't change) rates
        final double BaseCarRental = 29.99;
        final double TolTagRate = 3.95;
        final double GpsRate = 2.95;
        final double RoadSideRate = 3.95;

        System.out.println("Enter pickup date: ");
        String pickupDate = myscanner.nextLine();

        // using while loop to check the date to use MM/dd/yyyy or MM-dd-yyyy
        while (
                !(pickupDate.length() == 10 && pickupDate.charAt(2) == '/' && pickupDate.charAt(5) == '/') &&   // This checks if not matching if the length is not 10 characters and also if there isn't a backslash(/) in the index 4 and 7
                        !(pickupDate.length() == 10 && pickupDate.charAt(2) == '-' && pickupDate.charAt(5) == '-')     // // This checks if not matching if the length is not 10 characters and also if there isn't a dash(-_ in the index 4 and 7
        ) {
            System.out.print("Invalid format! Use MM/dd/yyyy (e.g., 09/05/2025) or MM-dd-yyyy (e.g., 09-05-2025): ");
            pickupDate = myscanner.nextLine();
        }
        System.out.println("Enter number of days");
        int days = myscanner.nextInt();
        myscanner.nextLine(); // leftover newline

        System.out.println("Do you want Toll tag ($3.95/day)? (yes/no)");
        String tollInput = myscanner.nextLine();
        boolean tollTag = tollInput.equalsIgnoreCase("yes"); // will print True if use input is YES/Yes/ yes otherwise will return false

        System.out.println("Do you want GPS ($2.95/day)? (yes/no)");
        String gpsInput = myscanner.nextLine();
        boolean gps = gpsInput.equalsIgnoreCase("yes");

        System.out.println("Do you want roadside assistance ($3.95/day)? (yes/no)");
        String roadInput = myscanner.nextLine();
        boolean roadSide = roadInput.equalsIgnoreCase("yes");// if use input yes/Yes/YES will return True otherwise will return false

        System.out.print("Enter your age: ");
        int age = myscanner.nextInt();
        myscanner.nextLine(); //  for safety

        double basicRental = BaseCarRental * days;
        double tollCost = tollTag ? TolTagRate * days : 0.0;
        double gpsCost = gps ? GpsRate * days : 0.0;
        double roadsideCost = roadSide ? RoadSideRate * days : 0.0;
        double optionsCost = tollCost + gpsCost + roadsideCost;
        double underageFee = (age < 25) ? basicRental * 0.30 : 0.0;
        double totalCost = basicRental + optionsCost + underageFee;

        System.out.println("\n--- Rental Summary ---");
        System.out.println("Pickup Date: " + pickupDate);
        System.out.printf("Basic Rental: $%.2f%n", basicRental);
        System.out.printf("Options Cost: $%.2f%n", optionsCost);
        System.out.printf("Underage Fee: $%.2f%n", underageFee);
        System.out.printf("Total Cost: $%.2f%n", totalCost);

        System.out.println("\nThank you for choosing Pluralsight Car Rentals!");
        myscanner.close();
    }
}
