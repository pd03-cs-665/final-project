/**
 * Name: Laya Dang
 * Course: CS-665 Software Designs & Patterns
 * Date: 12/08/2026
 * File Name: Main.java
 * Description: Program entry point.
 */

package edu.bu.met.cs665;

import edu.bu.met.cs665.flyweight.TrainConfigurationFactory;

public class Main {

    /**
     * Main program entry point.
     */
    public static void main(String[] args) {

        TrainConfigurationFactory factory = new TrainConfigurationFactory();
        
        GreenLineTrain trainType7 = new GreenLineTrain(
            factory.getTrainConfiguration("GL_TYPE_7"),
            1,
            "Kenmore",
            "Boston College"
        );

        GreenLineTrain trainType7Another = new GreenLineTrain(
            factory.getTrainConfiguration("GL_TYPE_7"),
            2,
            "Kenmore",
            "Boston College"
        );

        trainType7.display();
        trainType7Another.display();
    }
}
