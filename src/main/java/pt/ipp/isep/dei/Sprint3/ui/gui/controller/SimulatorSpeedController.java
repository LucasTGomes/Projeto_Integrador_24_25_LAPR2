package pt.ipp.isep.dei.Sprint3.ui.gui.controller;

import pt.ipp.isep.dei.Sprint3.domain.Simulator;

public class SimulatorSpeedController {
    private SimulatorController simulatorController;

    public SimulatorSpeedController(SimulatorController simulatorController) {
        this.simulatorController = simulatorController;
    }

    public int getSimulatorSpeed() {
        Simulator simulator = this.simulatorController.getCurrentSimulator();
        return simulator.getSimulatorSpeed();
    }

    public void setSimulatorSpeed(int simulatorSpeed) {
        Simulator simulator = this.simulatorController.getCurrentSimulator();
        simulator.setSimulatorSpeed(simulatorSpeed);
    }

    private int getSpeedValueIndex(int speed) {
        Simulator simulator = this.simulatorController.getCurrentSimulator();
        return simulator.getSpeedValueIndex(speed);
    }

    public int increaseSpeed(int speed) {
        int[] speedValues = Simulator.getSpeedValues();
        int speedIndex = this.getSpeedValueIndex(speed);
        return (speedIndex == speedValues.length - 1) ? speed : speedValues[speedIndex + 1];
    }

    public int decreaseSpeed(int speed) {
        int[] speedValues = Simulator.getSpeedValues();
        int speedIndex = this.getSpeedValueIndex(speed);
        return (speedIndex == 0) ? speed : speedValues[speedIndex - 1];
    }
}
