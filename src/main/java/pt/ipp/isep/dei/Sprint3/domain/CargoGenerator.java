package pt.ipp.isep.dei.Sprint3.domain;

import pt.ipp.isep.dei.Sprint3.domain.constants.CargoType;

import java.util.List;

public interface CargoGenerator {
    public CargoList getSupply();

    public void changeSupply(CargoList scenarioAffectedCargo);

    public List<CargoType> getDemand();

    public CargoList getCargo();

    public void generateSupply();
}
