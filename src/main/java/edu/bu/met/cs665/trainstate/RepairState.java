package edu.bu.met.cs665.trainstate;

import edu.bu.met.cs665.Train;

public class RepairState implements TrainState {

    @Override
    public void board(Train train) {
        System.out.println("Train " + train.getTrainId() + " is out of service.");
    }

    @Override
    public void depart(Train train, String destination) {
        System.out.println("Train " + train.getTrainId() + " is out of service and cannot depart.");
    }

    @Override
    public void arrive(Train train, String station) {
        System.out.println("Train " + train.getTrainId() + " is out of service.");
    }

    @Override
    public void restoreService(Train train) {
        System.out.println("Train " + train.getTrainId() + " is back in service.");
        train.setState(new StoppedState());
    }

    @Override
    public void outOfService(Train train) {
        System.out.println("Train " + train.getTrainId() + " is already out of service.");
    }
}