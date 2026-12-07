/**
 * Name: Laya Dang
 * Course: CS-665 Software Designs & Patterns
 * Date: 12/08/2026
 * File Name: TrainConfigurationFactory.java
 * Description: Flyweight factory for creating or re-using TrainConfiguration.
 */

package edu.bu.met.cs665.trainconfiguration;

import java.util.HashMap;
import java.util.Map;

public class TrainConfigurationFactory {
    private final Map<String, TrainConfiguration> trainConfigCache = new HashMap<>();

    /**
     * Creates or retrieve train configuration object by model key from cache.
     * @param modelKey Model key. Currently only supports GL_MODEL_7, GL_MODEL_8, and GL_MODEL_9.
     * @return TrainConfiguration object.
     */
    public TrainConfiguration getTrainConfiguration(String modelKey) {
        if (trainConfigCache.containsKey(modelKey)) {
            return trainConfigCache.get(modelKey);
        }

        TrainConfiguration trainConfig;
        if (modelKey.equals("GL_TYPE_7")) {
            System.out.println("Creating config for GL_TYPE_7");
            trainConfig = new GreenLineTrainConfiguration(
                modelKey,
                "GREEN",
                "Kinki-Sharyo",
                "3600-3719");
        } else if (modelKey.equals("GL_TYPE_8")) {
            System.out.println("Creating config for GL_TYPE_8");
            trainConfig = new GreenLineTrainConfiguration(
                modelKey,
                "GREEN",
                "AnsaldoBreda",
                "3800-3894");
        } else if (modelKey.equals("GL_TYPE_9")) {
            System.out.println("Creating config for GL_TYPE_9");
            trainConfig = new GreenLineTrainConfiguration(
                modelKey,
                "GREEN",
                "CAF USA",
                "3900-3923");
        } else {
            throw new IllegalArgumentException("Unsupported model: " + modelKey);
        }

        trainConfigCache.put(modelKey, trainConfig);
        return trainConfig;
    }
}
