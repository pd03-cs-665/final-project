/**
 * Name: Laya Dang
 * Course: CS-665 Software Designs & Patterns
 * Date: 12/08/2026
 * File Name: Train.java
 * Description: Representation of a GL train using flyweight configuration context.
 */


package edu.bu.met.cs665;

import edu.bu.met.cs665.flyweight.TrainConfiguration;

public class GreenLineTrain {
    private final TrainConfiguration config;
    private final int trainId;
    private String currentStation;
    private String direction;

    /**
     * Green line train car constructor.
     * @param config Flyweight configuration object.
     * @param trainId Unique train ID.
     * @param currentStation Current train station location.
     * @param direction Direction by terminus station.
     */
    public GreenLineTrain(
        TrainConfiguration config,
        int trainId,
        String currentStation,
        String direction) {
        // This contains extrinsic (shared) data
        this.config = config;
        // This is all intrinsic (unique) data
        this.trainId = trainId;
        this.currentStation = currentStation;
        this.direction = direction;
    }

    public void display() {
        config.display(trainId, currentStation, direction);
    }
}
