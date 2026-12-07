/**
 * Name: Laya Dang
 * Course: CS-665 Software Designs & Patterns
 * Date: 12/08/2026
 * File Name: TrainConfiguration.java
 * Description: Concrete flyweight class defining extrinsic shared data for an MBTA train.
 */

package edu.bu.met.cs665.flyweight;


public class GreenLineTrainConfiguration implements TrainConfiguration{

    // // All possible vehicle models
    // enum VehicleModels {
    //     GREEN_TYPE_7,
    //     GREEN_TYPE_8,
    //     GREEN_TYPE_9,
    // }

    // Define extrinsic (shared) schema
    private final String model;
    private final String line;
    private final String manufacturer;
    private final String fleetRange;

    public GreenLineTrainConfiguration(String model, String line, String manufacturer, String fleetRange) {
        this.model = model;
        this.line = line;
        this.manufacturer = manufacturer;
        this.fleetRange = fleetRange;
    }

    @Override
    public void display(String trainId, String currentStation, String direction) {

        System.out.println("\nCar Number: " + trainId);
        System.out.println("Model: " + model);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Fleet Range: " + fleetRange);

        System.out.println("Line: " + line);
        System.out.println("Current Station: " + currentStation);
        System.out.println("Direction: " + direction);
    }
}
