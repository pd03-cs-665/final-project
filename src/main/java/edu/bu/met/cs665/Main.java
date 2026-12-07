/**
 * Name: Laya Dang
 * Course: CS-665 Software Designs & Patterns
 * Date: 12/08/2026
 * File Name: Main.java
 * Description: Program entry point.
 */

package edu.bu.met.cs665;

import edu.bu.met.cs665.trainconfiguration.TrainConfigurationFactory;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final int NUMBER_OF_TRAINS = 10_000_000;

    private static final List<NaiveTrain> naiveTrains = new ArrayList<>();
    private static final List<Train> flyweightTrains = new ArrayList<>();

    /**
     * Run naive approach where train stores its own configuration data.
     */
    private static void runNaiveImplementation() {

        System.out.println("\nRunning Naive Implementation...");
        System.out.println("Creating " + NUMBER_OF_TRAINS + " trains.");

        for (int i = 1; i <= NUMBER_OF_TRAINS; i++) {
            naiveTrains.add(new NaiveTrain(
                    i,
                    new String("Kenmore"),
                    new String("Boston College"),
                    new String("Type 7"),
                    new String("Green Line"),
                    new String("Kinki Sharyo"),
                    new String("3600-3715")));
        }

        System.out.println("Naive implementation completed!");
        System.out.println("Last created train: ");
        naiveTrains.getLast().display();
        System.out.println("Train objects are retained in memory.");
    }

    /**
     * Creates many train objects sharing configuration data.
     * The factory reuses the same TrainConfiguration instance.
     */
    private static void runFlyweightImplementation() {

        System.out.println("\nRunning Flyweight Implementation...");
        System.out.println("Creating " + NUMBER_OF_TRAINS + " trains.");

        TrainConfigurationFactory factory = new TrainConfigurationFactory();

        for (int i = 1; i <= NUMBER_OF_TRAINS; i++) {
            flyweightTrains.add(new Train(
                    factory.getTrainConfiguration("GL_TYPE_7"),
                    i,
                    "Kenmore",
                    "Boston College"));
        }

        System.out.println("Flyweight implementation completed!");
        System.out.println("Last created train: ");
        flyweightTrains.getLast().display();

        System.out.println("Shared configurations: 1");
        System.out.println("Train objects are retained in memory.");
    }

    /**
     * Main program entry point.
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        while (running) {
            System.out.println("\n=================================");
            System.out.println("       TRAINS! TRAINS! TRAINS!");
            System.out.println("=================================");
            System.out.println("1. Run Naive Implementation");
            System.out.println("2. Run Flyweight Implementation");
            System.out.println("3. Exit");
            System.out.println("=================================");
            System.out.print("Select an option: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    runNaiveImplementation();
                    break;
                case "2":
                    runFlyweightImplementation();
                    break;
                case "3":
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }

        scanner.close();
    }
}
