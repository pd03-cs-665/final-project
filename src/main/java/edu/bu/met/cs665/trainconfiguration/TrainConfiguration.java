/**
 * Name: Laya Dang
 * Course: CS-665 Software Designs & Patterns
 * Date: 12/08/2026
 * File Name: TrainConfiguration.java
 * Description: Flyweight interface for shared methods.
 */

package edu.bu.met.cs665.trainconfiguration;

public interface TrainConfiguration {

    // Parameters are extrinsic (unique) data
    void display(int trainId, String currentStation, String direction);
}
