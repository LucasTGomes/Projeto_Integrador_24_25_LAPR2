package pt.ipp.isep.dei.Sprint3.controller;

import pt.ipp.isep.dei.Sprint3.ui.gui.controller.SimulatorController;
import pt.ipp.isep.dei.Sprint3.domain.Simulator;
import pt.ipp.isep.dei.Sprint3.domain.Station;

import java.util.List;

public class StationDetailsController {
    private SimulatorController simulatorController;

    public StationDetailsController(SimulatorController simulatorController) {
        this.simulatorController = simulatorController;
    }

    /**
     * Retrieves the current simulator from the scenario.
     *
     * @return the current simulator
     * @throws IllegalStateException if no simulator is available
     */
    public Simulator getCurrentSimulator() {
        return simulatorController.getCurrentSimulator();
    }

    public List<Station> getStationList() {
        return this.getCurrentSimulator().getStations();
    }

    public Station getStationByName(String name) {
        Simulator currentSimulator = this.getCurrentSimulator();
        for (Station station : currentSimulator.getStations()) {
            if (station.getName().equals(name)) {
                return station;
            }
        }
        return null;
    }
}
