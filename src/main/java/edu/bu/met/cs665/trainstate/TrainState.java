package edu.bu.met.cs665.trainstate;

import edu.bu.met.cs665.Train;

public interface TrainState {
    void board(Train train);

    void depart(Train train, String destination);

    void arrive(Train train, String station);

    void outOfService(Train train);

    void restoreService(Train train);
}
