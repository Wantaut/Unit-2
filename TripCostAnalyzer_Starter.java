/*
Exercise 1 — Trip Cost & Fuel Analyzer (Student Starter with TODOs)
Focus: variables, primitive types, operators, input, if/else, formatted output

Compile/Run:
  javac TripCostAnalyzer_Starter.java
  java TripCostAnalyzer_Starter
*/

import java.util.Scanner;

public class TripCostAnalyzer_Starter {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        final double MIN_POSITIVE = 0.0001;

        System.out.println("=== Trip Cost & Fuel Analyzer ===");


        System.out.print("Distance (miles): ");
        double distance = input.nextDouble();

        System.out.print("Fuel efficiency (mpg): ");
        double mpg = input.nextDouble();

        System.out.print("Gas price per gallon ($): ");
        double pricePerGallon = input.nextDouble();

        System.out.print("Passengers (whole number): ");
        int passengers = input.nextInt();


        if (distance <= 0) {
            System.out.println("Error: Distance must be greater than 0.");
            return;
        } else if (mpg <= 0) {
            System.out.println("Error: Fuel efficiency must be greater than 0.");
            return;
        } else if (pricePerGallon < 0) {
            System.out.println("Error: Gas price cannot be negative.");
            return;
        } else if (passengers < 0) {
            System.out.println("Error: Passengers cannot be negative.");
            return;
        }


        double gallonsNeeded = distance / mpg;
        double totalCost = gallonsNeeded * pricePerGallon;
        double costPerMile = totalCost / distance;


        double costPerPassenger = 0.0;
        if (passengers > 0) {
            costPerPassenger = totalCost / passengers;
        }


        System.out.println("\n--- Results ---");
        System.out.printf("Gallons needed: %.2f%n", gallonsNeeded);
        System.out.printf("Total cost: $%.2f%n", totalCost);
        System.out.printf("Cost per mile: $%.2f%n", costPerMile);

        if (passengers > 0) {
            System.out.printf("Cost per passenger: $%.2f%n", costPerPassenger);
        } else {
            System.out.println("Cost per passenger: N/A (no passengers)");
        }

        input.close();
    }
}

