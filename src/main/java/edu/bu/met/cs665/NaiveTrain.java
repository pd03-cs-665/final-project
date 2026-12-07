/**
 * Name: Laya Dang
 * Course: CS-665 Software Designs & Patterns
 * Date: 12/08/2026
 * File Name: NaiveTrain.java
 * Description: DEMO PURPOSES ONLY! Naive Train implementation without using
 * any Flyweight design pattern.
 */


package edu.bu.met.cs665;

public class NaiveTrain {
    private final int trainId;
    private String currentStation;
    private String direction;

    private String model;
    private String line;
    private String manufacturer;
    private String fleetRange;

    /**
     * Simple train object.
     * @param trainId Train ID.
     * @param currentStation Current station.
     * @param direction Train destination direction.
     * @param model Train model name.
     * @param line Line train serves.
     * @param manfacturer Train manufacturer.
     * @param fleetRange Fleet ranges.
     */
    public NaiveTrain(
        int trainId,
        String currentStation,
        String direction,
        String model,
        String line,
        String manfacturer,
        String fleetRange
    ) {
        this.trainId = trainId;
        this.currentStation = currentStation;
        this.direction = direction;
        this.model = model;
        this.line = line;
        this.manufacturer = manfacturer;
        this.fleetRange = fleetRange;
    }

    /**
     * Displays all train data.
     */
    public void display() {
        System.out.println("\nTrain ID: " + this.trainId);
        System.out.println("Line: " + this.line);
        System.out.println("Model: " + this.model);
        System.out.println("Manufacturer: " + this.manufacturer);
        System.out.println("Fleet Range: " + this.fleetRange);
        System.out.println("Current Station: " + this.currentStation);
        System.out.println("Direction: " + this.direction);
    }
}
