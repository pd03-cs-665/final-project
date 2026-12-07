/**
 * Name: Laya Dang
 * Course: CS-665 Software Designs & Patterns
 * Date: 12/08/2026
 * File Name: TrainConfiguration.java
 * Description: Concrete flyweight class defining extrinsic shared data for an MBTA train.
 */

package edu.bu.met.cs665.trainconfiguration;


public class GreenLineTrainConfiguration implements TrainConfiguration {

    // Define extrinsic (shared) schema
    private final String model;
    private final String line;
    private final String manufacturer;
    private final String fleetRange;

    /**
     * Constructor for Green Line train configuration, creating shared data.
     * @param model Model key. Currently only supports GL_MODEL_7, GL_MODEL_8, and GL_MODEL_9.
     * @param line Line the train is on (ex. GREEN)
     * @param manufacturer Train car manufacturer (ex. Kinki-Sharyo)
     * @param fleetRange Car number ranges in this model (ex. "3600-3719")
     */
    public GreenLineTrainConfiguration(
        String model,
        String line,
        String manufacturer,
        String fleetRange) {

        this.model = model;
        this.line = line;
        this.manufacturer = manufacturer;
        this.fleetRange = fleetRange;
    }

    /**
     * Print current train configurations.
     * @see edu.bu.met.cs665.trainconfiguration.TrainConfiguration#display
     */
    @Override
    public void display(int trainId, String currentStation, String direction) {
        System.out.println("\nTrain ID: " + trainId);
        System.out.println("Line: " + line);
        System.out.println("Model: " + model);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Fleet Range: " + fleetRange);
        System.out.println("Current Station: " + currentStation);
        System.out.println("Direction: " + direction);
    }
}
