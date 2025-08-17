package pt.ipp.isep.dei.Sprint3.controller;

import pt.ipp.isep.dei.Sprint3.ui.gui.controller.SimulatorController;
import pt.ipp.isep.dei.Sprint3.domain.Simulator;
import pt.ipp.isep.dei.Sprint3.domain.Station;
import pt.ipp.isep.dei.Sprint3.domain.constants.LineTypeEnum;

import java.util.List;

public class AddRailwayLineController {
    private SimulatorController simulatorController;

    public AddRailwayLineController(SimulatorController simulatorController) {
        this.simulatorController = simulatorController;
    }

    public LineTypeEnum[] getLineTypes() {
        return LineTypeEnum.values();
    }

    public String getLineTypeName(LineTypeEnum lineType) {
        return lineType.getName();
    }

    public List<Station> getStations() {
        Simulator simulator = this.simulatorController.getCurrentSimulator();
        return simulator.getStations();
    }

    public List<Station> getStationsExceptStation(Station excludedStation) {
        Simulator simulator = this.simulatorController.getCurrentSimulator();
        return simulator.getStationsExceptStation(excludedStation);
    }

    public boolean createRailwayLine(Station station1, Station station2, LineTypeEnum lineType, boolean isElectric) {
        Simulator simulator = this.simulatorController.getCurrentSimulator();
        return simulator.createRailwayLine(station1, station2, lineType, isElectric);
    }
}
