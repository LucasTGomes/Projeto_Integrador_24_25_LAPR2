package pt.ipp.isep.dei.Sprint3.controller;

import pt.ipp.isep.dei.Sprint3.domain.CargoList;
import pt.ipp.isep.dei.Sprint3.domain.Simulator;
import pt.ipp.isep.dei.Sprint3.ui.gui.controller.SimulatorController;
import pt.ipp.isep.dei.Sprint3.domain.Train;
import pt.ipp.isep.dei.Sprint3.domain.TrainList;
import pt.ipp.isep.dei.Sprint3.domain.constants.LocomotiveEnum;

import java.util.List;

public class ListTrainsController {
    SimulatorController simulatorController;

    public ListTrainsController(SimulatorController simulatorController) {
        this.simulatorController = simulatorController;
    }

    public List<TrainList> getSortedGroupedTrainLists() {
        Simulator simulator = this.simulatorController.getCurrentSimulator();
        TrainList trainList = simulator.getTrainList();
        return trainList.groupAndSortTrains();
    }

    public LocomotiveEnum getGroupedListLocomotive(TrainList trainList) {
        return trainList.getGroupedListLocomotive();
    }

    public String getTrainName(Train train) {
        return train.getName();
    }

    public CargoList getTrainCarriages(Train train) {
        return train.getCarriages();
    }

    public boolean keepSelectedTrain(Train selectedTrain) {
        return this.simulatorController.keepSelectedTrain(selectedTrain);
    }
}
