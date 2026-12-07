package edu.bu.met.cs665.trainstate;

import edu.bu.met.cs665.Train;

public class StoppedState implements TrainState {

    @Override
    public void board(Train train) {
        System.out.println("Train " + train.getTrainId() + " has boarded.");
    }

    @Override
    public void depart(Train train, String destination) {
        System.out.println("Train " + train.getTrainId() + " departed for " + destination);

        train.setCurrentStation(destination);
        train.setState(new MovingState());
    }

    @Override
    public void arrive(Train train, String station) {
        System.out.println("Train " + train.getTrainId() + " is already stopped.");
    }

    @Override
    public void restoreService(Train train) {
        System.out.println("Train " + train.getTrainId() + " is already in service.");
    }

    @Override
    public void outOfService(Train train) {
        System.out.println("Train " + train.getTrainId() + " is being taken out of service.");
        train.setState(new RepairState());
    }
}