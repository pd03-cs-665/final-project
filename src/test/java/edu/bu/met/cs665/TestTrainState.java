package edu.bu.met.cs665;

import edu.bu.met.cs665.flyweight.TrainConfiguration;
import edu.bu.met.cs665.flyweight.TrainConfigurationFactory;
import edu.bu.met.cs665.state.StoppedState;
import edu.bu.met.cs665.state.MovingState;
import edu.bu.met.cs665.state.RepairState;

import org.junit.Before;
import org.junit.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.Assert.*;

public class TestTrainState {

    private Train train;
    private TrainConfiguration config;

    private ByteArrayOutputStream outputStream;
    private PrintStream originalOut;

    @Before
    public void setUp() {
        TrainConfigurationFactory factory = new TrainConfigurationFactory();

        config = factory.getTrainConfiguration("GL_TYPE_7");

        train = new Train(
                config,
                1,
                "Boston College",
                "Government Center");

        // Initial state
        train.setState(new StoppedState());

        originalOut = System.out;
        outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));
    }

    @org.junit.After
    public void tearDown() {
        System.setOut(originalOut);
    }


    @Test
    public void testFullTrainStateLifecycle() {
        assertTrue(train.getState() instanceof StoppedState);
        train.board();
        assertTrue(outputStream.toString().contains("Train 1 has boarded."));

        assertTrue(train.getState() instanceof StoppedState);

        train.depart("Government Center");
        assertTrue(train.getState() instanceof MovingState);
        assertEquals("Government Center", train.getCurrentStation());

        train.arrive("Park Street");
        assertTrue(train.getState() instanceof StoppedState);
        assertEquals("Park Street", train.getCurrentStation());

        train.outOfService();
        assertTrue(train.getState() instanceof RepairState);

        train.restoreService();
        assertTrue(train.getState() instanceof StoppedState);
        assertTrue(outputStream.toString().contains("Train 1 is back in service."));
    }

    @Test
    public void testBoardWhileStopped() {
        train.board();
        assertTrue(train.getState() instanceof StoppedState);
        assertTrue(outputStream.toString().contains("Train 1 has boarded."));
    }

    @Test
    public void testDepartFromStation() {
        train.depart("Government Center");
        assertTrue(train.getState() instanceof MovingState);
        assertEquals("Government Center", train.getCurrentStation());
        assertTrue(outputStream.toString().contains("Train 1 departed for Government Center"));
    }

    @Test
    public void testArriveAtStation() {
        train.setState(new MovingState());
        train.arrive("Government Center");
        assertTrue(train.getState() instanceof StoppedState);
        assertEquals("Government Center",train.getCurrentStation());
        assertTrue(outputStream.toString().contains("Train 1 arrived at Government Center"));
    }

    @Test
    public void testBoardWhileMovingFail() {
        train.setState(new MovingState());
        train.board();
        assertTrue(train.getState() instanceof MovingState);
        assertEquals("Cannot board while moving.",outputStream.toString().trim());
    }

    @Test
    public void testDepartWhileMovingFail() {
        train.setState(new MovingState());
        train.depart("Government Center");
        assertTrue(train.getState() instanceof MovingState);
        assertTrue(outputStream.toString().contains("Train 1 is already moving."));
    }

    @Test
    public void testOutOfServiceWhileStopped() {
        train.outOfService();
        assertTrue(train.getState() instanceof RepairState);
        assertTrue(outputStream.toString().contains("Train 1 is being taken out of service."));
    }

    @Test
    public void testRestoreService() {
        train.setState(new RepairState());
        train.restoreService();
        assertTrue(train.getState() instanceof StoppedState);
        assertTrue(outputStream.toString().contains("Train 1 is back in service."));
    }

    @Test
    public void testBoardWhileInRepairFail() {
        train.setState(new RepairState());
        train.board();
        assertTrue(train.getState() instanceof RepairState);
        assertTrue(outputStream.toString().contains("Train 1 is out of service."));
    }

    @Test
    public void testDepartWhileInRepairFail() {
        train.setState(new RepairState());
        train.depart("Government Center");
        assertTrue(train.getState() instanceof RepairState);
        assertTrue(outputStream.toString().contains("Train 1 is out of service and cannot depart."));
    }

    @Test
    public void testArriveWhileInRepairFail() {
        train.setState(new RepairState());
        String originalStation = train.getCurrentStation();
        train.arrive("Government Center");
        assertTrue(train.getState() instanceof RepairState);
        assertEquals(originalStation, train.getCurrentStation());
    }

    @Test
    public void testMovingTrainOutOfServiceFail() {
        train.setState(new MovingState());
        train.outOfService();
        assertTrue(train.getState() instanceof MovingState);
        assertTrue(outputStream.toString().contains("Train 1 must be stopped first."));
    }
}
