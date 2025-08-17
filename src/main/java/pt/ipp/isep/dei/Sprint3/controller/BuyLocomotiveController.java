package pt.ipp.isep.dei.Sprint3.controller;

import pt.ipp.isep.dei.Sprint3.ui.gui.controller.SimulatorController;
import pt.ipp.isep.dei.Sprint3.domain.*;
import pt.ipp.isep.dei.Sprint3.domain.constants.LocomotiveEnum;

import java.util.List;

public class BuyLocomotiveController {
    private final SimulatorController simulatorController;

    public BuyLocomotiveController(SimulatorController simulatorController) {
        if(simulatorController == null) {
            throw new NullPointerException();
        }
        this.simulatorController = simulatorController;
    }

    public Simulator getCurrentSimulator() {
        return this.simulatorController.getCurrentSimulator();
    }

    public List<LocomotiveEnum> getAvailableLocomotives() {
        Simulator simulator = this.simulatorController.getCurrentSimulator();
        return simulator.getAvailableLocomotives();
    }

    public boolean buyLocomotive(String locomotiveName, String trainName) {
        Scenario scenario = this.simulatorController.getScenario();
        if (getCurrentSimulator().deductBalance(scenario.getLocomotiveByName(locomotiveName).getPrice())){
            Simulator simulator = this.getCurrentSimulator();
            LocomotiveEnum locomotive = scenario.getLocomotiveByName(locomotiveName);
            return (simulator.buyLocomotive(locomotive, trainName));
        }
        return false;
    }
}