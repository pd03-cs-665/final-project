package edu.bu.met.cs665.trainstate;

import edu.bu.met.cs665.Train;

public class MovingState implements TrainState {

    @Override
    public void board(Train train) {
        System.out.println("Cannot board while moving.");
    }

    @Override
    public void depart(Train train, String destination) {
        System.out.println("Train " + train.getTrainId() + " is already moving.");
    }

    @Override
    public void arrive(Train train, String station) {
        System.out.println("Train " + train.getTrainId() + " arrived at " + station);
        train.setCurrentStation(station);
        train.setState(new StoppedState());
    }

    @Override
    public void restoreService(Train train) {
        System.out.println("Train " + train.getTrainId() + " is already in service.");
    }

    @Override
    public void outOfService(Train train) {
        System.out.println("Train " + train.getTrainId() + " must be stopped first.");
    }
}
