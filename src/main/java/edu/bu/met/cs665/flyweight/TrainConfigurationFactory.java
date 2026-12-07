/**
 * Name: Laya Dang
 * Course: CS-665 Software Designs & Patterns
 * Date: 10/06/2026
 * File Name: TrainConfigurationFactory.java
 * Description: Flyweight factory for creating or re-using TrainConfiguration.
 */

package edu.bu.met.cs665.flyweight;

import java.util.HashMap;
import java.util.Map;

public class TrainConfigurationFactory {
    private final Map<String, TrainConfiguration> trainConfigCache = new HashMap<>();

    public TrainConfiguration getTrainConfiguration(String modelKey) {
        if (trainConfigCache.containsKey(modelKey)) {
            return trainConfigCache.get(modelKey);
        }

        TrainConfiguration trainConfig;
        if (modelKey.equals("GL_TYPE_7")) {
            trainConfig = new GreenLineTrainConfiguration(modelKey, "GREEN", "Kinki-Sharyo", "3600-3719");
        } else if (modelKey.equals("GL_TYPE_8")) {
            trainConfig = new GreenLineTrainConfiguration(modelKey, "GREEN", "AnsaldoBreda", "3800-3894");
        } else if (modelKey.equals("GL_TYPE_8")) {
            trainConfig = new GreenLineTrainConfiguration(modelKey, "GREEN", "CAF", "3900-3923");
        } else {
            throw new IllegalArgumentException("Unsupported model: " + modelKey);
        }
        return trainConfig;
    }
}
