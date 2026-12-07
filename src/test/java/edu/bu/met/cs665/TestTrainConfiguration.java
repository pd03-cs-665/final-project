package edu.bu.met.cs665;

import edu.bu.met.cs665.flyweight.GreenLineTrainConfiguration;
import edu.bu.met.cs665.flyweight.TrainConfiguration;
import edu.bu.met.cs665.flyweight.TrainConfigurationFactory;

import org.junit.Before;
import org.junit.After;
import org.junit.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.Assert.*;

public class TestTrainConfiguration {

    private TrainConfigurationFactory factory;
    private ByteArrayOutputStream outputStream;
    private PrintStream originalOut;

    @Before
    public void setUp() {
        factory = new TrainConfigurationFactory();

        originalOut = System.out;
        outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));
    }

    @After
    public void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    public void testGetGLType7Configuration() {
        TrainConfiguration config = factory.getTrainConfiguration("GL_TYPE_7");

        assertNotNull(config);
        assertTrue(config instanceof GreenLineTrainConfiguration);

        assertTrue(outputStream.toString().contains("Creating config for GL_TYPE_7"));
    }

    @Test
    public void testGetGLType8Configuration() {
        TrainConfiguration config = factory.getTrainConfiguration("GL_TYPE_8");

        assertNotNull(config);
        assertTrue(config instanceof GreenLineTrainConfiguration);

        assertTrue(outputStream.toString().contains("Creating config for GL_TYPE_8"));
    }

    @Test
    public void testGetGLType9Configuration() {
        TrainConfiguration config = factory.getTrainConfiguration("GL_TYPE_9");

        assertNotNull(config);
        assertTrue(config instanceof GreenLineTrainConfiguration);

        assertTrue(outputStream.toString().contains("Creating config for GL_TYPE_9"));
    }

    @Test
    public void testFlyweightObjectIsReused() {
        TrainConfiguration config1 = factory.getTrainConfiguration("GL_TYPE_7");
        TrainConfiguration config2 = factory.getTrainConfiguration("GL_TYPE_7");

        assertSame(config1, config2);
    }

    @Test
    public void testDifferentModelsHaveDifferentConfigurations() {
        TrainConfiguration config7 = factory.getTrainConfiguration("GL_TYPE_7");

        TrainConfiguration config8 = factory.getTrainConfiguration("GL_TYPE_8");

        TrainConfiguration config9 = factory.getTrainConfiguration("GL_TYPE_9");

        assertNotSame(config7, config8);
        assertNotSame(config8, config9);
        assertNotSame(config7, config9);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testUnsupportedModelThrowsException() {
        // Not in the system yet!!!
        factory.getTrainConfiguration("GL_TYPE_10");
    }

    @Test
    public void testGreenLineTrainConfigurationDisplay() {
        TrainConfiguration config = new GreenLineTrainConfiguration(
                "GL_TYPE_7",
                "GREEN",
                "Kinki-Sharyo",
                "3600-3719");

        config.display(1, "Boylston", "Union Square");

        String output = outputStream.toString();

        // unique data
        assertTrue(output.contains("Train ID: 1"));
        assertTrue(output.contains("Current Station: Boylston"));
        assertTrue(output.contains("Direction: Union Square"));

        // shared data
        assertTrue(output.contains("Model: GL_TYPE_7"));
        assertTrue(output.contains("Manufacturer: Kinki-Sharyo"));
        assertTrue(output.contains("Fleet Range: 3600-3719"));
        assertTrue(output.contains("Line: GREEN"));
    }

    @Test
    public void testDifferentTrainsShareSameConfiguration() {
        TrainConfiguration config = factory.getTrainConfiguration("GL_TYPE_7");

        GreenLineTrain train1 = new GreenLineTrain(
                config, 1, "BU East", "Government Center");

        GreenLineTrain train2 = new GreenLineTrain(
                config, 2, "Northeastern", "Medford/Tufts");

        train1.display();
        train2.display();

        String output = outputStream.toString();

        assertTrue(output.contains("Train ID: 1"));
        assertTrue(output.contains("Train ID: 2"));
        assertTrue(output.contains("Current Station: BU East"));
        assertTrue(output.contains("Current Station: Northeastern"));
        assertTrue(output.contains("Direction: Government Center"));
        assertTrue(output.contains("Direction: Medford/Tufts"));
    }

    @Test
    public void testConfigurationIsCreatedOnlyOnce() {
        factory.getTrainConfiguration("GL_TYPE_7");

        assertTrue(outputStream.toString().contains("Creating config for GL_TYPE_7"));

        outputStream.reset();

        factory.getTrainConfiguration("GL_TYPE_7");

        // String is not printed again, meaning cache is hit
        assertTrue(outputStream.toString().isEmpty());
    }

}
