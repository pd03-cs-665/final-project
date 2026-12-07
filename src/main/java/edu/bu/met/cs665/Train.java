/**
 * Name: Laya Dang
 * Course: CS-665 Software Designs & Patterns
 * Date: 12/08/2026
 * File Name: Train.java
 * Description: Representation of a GL train using flyweight configuration context.
 */


package edu.bu.met.cs665;

import edu.bu.met.cs665.trainconfiguration.TrainConfiguration;
import edu.bu.met.cs665.trainstate.StoppedState;
import edu.bu.met.cs665.trainstate.TrainState;

public class Train {
    private final TrainConfiguration config;
    private final int trainId;
    private String currentStation;
    private String direction;

    private TrainState state;

    /**
     * Green line train car constructor.
     * @param config Flyweight configuration object.
     * @param trainId Unique train ID.
     * @param currentStation Current train station location.
     * @param direction Direction by terminus station.
     */
    public Train(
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
        // Initial state
        this.state = new StoppedState();
    }

    public void display() {
        config.display(trainId, currentStation, direction);
    }

    // Getters and setters
    public int getTrainId() {
        return this.trainId;
    }

    public void setCurrentStation(String station) {
        this.currentStation = station;
    }

    public String getCurrentStation() {
        return currentStation;
    }

    // State management
    public void setState(TrainState state) {
        this.state = state;
    }

    public TrainState getState() {
        return this.state;
    }

    public void board() {
        state.board(this);
    }

    public void depart(String destination) {
        state.depart(this, destination);
    }

    public void arrive(String station) {
        state.arrive(this, station);
    }

    public void outOfService() {
        state.outOfService(this);
    }

    public void restoreService() {
        state.restoreService(this);
    }
}
