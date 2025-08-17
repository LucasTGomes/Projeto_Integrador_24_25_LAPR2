package pt.ipp.isep.dei.Sprint3.ui.gui.controller;

import pt.ipp.isep.dei.Sprint3.domain.Scenario;
import pt.ipp.isep.dei.Sprint3.domain.Simulator;
import pt.ipp.isep.dei.Sprint3.domain.Train;

import java.util.ArrayList;
import java.util.List;

public class SimulatorController {
    private Scenario scenario;
    private Simulator simulator;
    private Train selectedTrain;
    private int loopProgress;

    public SimulatorController() {
        this.loopProgress = 0;
    }

    public boolean startSimulator(Simulator currentSimulator) {
        if(currentSimulator != null) {
            this.simulator = currentSimulator;
            return true;
        } else {
            return false;
        }
    }

    public void TEMPORARIOsetCurrentSimulator(Simulator currentSimulator) {
        this.simulator = currentSimulator;
    }

    public Simulator getCurrentSimulator() {
        return simulator;
    }

    public Scenario getScenario() {
        return this.scenario;
    }

    public void keepSelectedScenario(Scenario scenario) {
        if(scenario != null) {
            this.scenario = scenario;
        }
    }

    public boolean keepSelectedTrain(Train train) {
        if(train != null) {
            this.selectedTrain = train;
            return true;
        } else {
            return false;
        }
    }

    public Train getSelectedTrain() {
        return this.selectedTrain;
    }

    public int getSimulatorSpeed() {
        Simulator simulator = this.getCurrentSimulator();
        return simulator.getSimulatorSpeed();
    }

    public int getCurrentYear() {
        Simulator simulator = this.getCurrentSimulator();
        return simulator.getCurrentYear();
    }

    public String getCurrentMonth() {
        Simulator simulator = this.getCurrentSimulator();
        return simulator.getCurrentMonth();
    }

    public void resetLoopProgress() {
        this.loopProgress = 0;
    }

    public List<Object> startSimulator() {
        List<Object> yearStatistics = null;
        Simulator simulator = this.getCurrentSimulator();
        int simulatorSpeed = this.getSimulatorSpeed();
        boolean pauseCondition = false;
        while(this.loopProgress < simulatorSpeed && !pauseCondition) {
            this.loopProgress++;
            yearStatistics = simulator.nextMonth();
            if(yearStatistics != null) {
                pauseCondition = true;
            }
        }
        if(this.loopProgress >= simulatorSpeed) {
            this.loopProgress = 0;
        }
        return yearStatistics;
    }
}
