package pt.ipp.isep.dei.Sprint3.domain;

import pt.ipp.isep.dei.Sprint3.domain.constants.*;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Station extends Element implements Serializable {

    private class GradedDemandCargoTypeList implements Serializable {
        private final static long serialVersionUID = 1L;

        private class GradedDemandCargoType implements Serializable {
            private final static long serialVersionUID = 1L;
            private static final int LOWER_ARRIVALS_LIMIT = 10;
            private static final int UPPER_ARRIVALS_LIMIT = 30;
            private static final int DEFAULT_SCORE = 5;
            private static final int MAXIMUM_SCORE = 9;
            private static final int MINIMUM_SCORE = 1;

            private CargoType cargoType;
            private int score;
            private int yearlyArrivals;

            public GradedDemandCargoType(CargoType cargoType) {
                if(cargoType != null) {
                    this.cargoType = cargoType;
                    this.score = DEFAULT_SCORE;
                }
            }

            public CargoType getCargoType() {
                return this.cargoType;
            }

            public int getScore() {
                return this.score;
            }

            public void increaseYearlyArrivals(int amount) {
                if(amount > 0) {
                    this.yearlyArrivals += amount;
                }
            }

            public void updateDemand() {
                if(this.yearlyArrivals <= 10 && this.score > 1) {
                    this.score--;
                } else if(this.yearlyArrivals >= 30 && this.score < 9) {
                    this.score++;
                }
                this.yearlyArrivals = 0;
            }
        }

        public List<GradedDemandCargoType> list;

        public GradedDemandCargoTypeList() {
            this.list = new ArrayList<>();
        }

        public boolean add(CargoType cargoType) {
            if(!this.containsCargoType(cargoType)) {
                this.list.add(new GradedDemandCargoType(cargoType));
                return true;
            } else {
                return false;
            }
        }

        public boolean containsCargoType(CargoType cargoType) {
            for(GradedDemandCargoType gradedCargoType : this.list) {
                if(gradedCargoType.getCargoType().equals(cargoType)) {
                    return true;
                }
            }
            return false;
        }

        public List<CargoType> getCargoTypes() {
            List<CargoType> cargoTypes = new ArrayList<>();
            for(GradedDemandCargoType gradedCargoType : this.list) {
                cargoTypes.add(gradedCargoType.getCargoType());
            }
            return cargoTypes;
        }

        private GradedDemandCargoType get(CargoType cargoType) {
            for(GradedDemandCargoType gradedCargoType : this.list) {
                if(gradedCargoType.getCargoType().equals(cargoType)) {
                    return gradedCargoType;
                }
            }
            return null;
        }

        public double calculateBonus(CargoType cargoType) {
            if(this.containsCargoType(cargoType)) {
                return (0.20 * (this.get(cargoType).getScore() - 5));
            } else {
                return -1;
            }
        }

        public void increaseArrivals(Cargo trainCargo) {
            CargoType cargoType = trainCargo.getCargoType();
            GradedDemandCargoType gradedCargoType = this.get(cargoType);
            if(gradedCargoType != null) {
                gradedCargoType.increaseYearlyArrivals(trainCargo.getQuantity());
            }
        }

        public void updateDemand() {
            for(GradedDemandCargoType gradedCargoType : this.list) {
                gradedCargoType.updateDemand();
            }
        }
    }

    private final static long serialVersionUID = 1L;
    private final String name;
    private final StationTypeEnum type;
    private final StationCenterEnum center;
    private CargoList supply;
    private GradedDemandCargoTypeList demand;
    private CargoList supplyStorage;
    private final List<Building> buildings;

    public Station(String name, int x, int y, StationTypeEnum type, StationCenterEnum center, Simulator simulator) {
        super(x, y);
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Station name cannot be null or blank");
        }
        if (x < 0 || y < 0) {
            throw new IllegalArgumentException("Coordinates must be non-negative");
        }
        if (type == null) {
            throw new IllegalArgumentException("Station type cannot be null");
        }
        if (type == StationTypeEnum.STATION && center == null) {
            throw new IllegalArgumentException("Station type requires a center");
        }
        if (type != StationTypeEnum.STATION && center != null) {
            throw new IllegalArgumentException("Only Station type can have a center");
        }
        this.name = name;
        this.type = type;
        this.center = center;
        this.buildings = new ArrayList<>();
        this.buildings.add(new Building(BuildingTypeEnum.Building));
        this.supply = defineStationSupply(simulator);
        this.demand = defineStationDemand(simulator);
        this.supplyStorage = getCargoWithinRadius(simulator);
    }

    public Station(String name, int x, int y, StationTypeEnum type, StationCenterEnum center) {
        super(x, y);
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Station name cannot be null or blank");
        }
        if (x < 0 || y < 0) {
            throw new IllegalArgumentException("Coordinates must be non-negative");
        }
        if (type == null) {
            throw new IllegalArgumentException("Station type cannot be null");
        }
        if (type == StationTypeEnum.STATION && center == null) {
            throw new IllegalArgumentException("Station type requires a center");
        }
        if (type != StationTypeEnum.STATION && center != null) {
            throw new IllegalArgumentException("Only Station type can have a center");
        }
        this.name = name;
        this.type = type;
        this.center = center;
        this.buildings = new ArrayList<>();
        this.buildings.add(new Building(BuildingTypeEnum.Building));
    }

    public String getName() {
        return name;
    }

    public StationTypeEnum getType() {
        return type;
    }

    public StationCenterEnum getCenter() {
        return center;
    }

    public int getEconomicRadius() {
        return type.getRadius();
    }

    public int getBuildingCost() {
        return type.getCost();
    }

        /**
     * Gets the center of the station as a string.
     *
     * @return center string (e.g., "NE" or "(x,y)")
     */
    public String getCenterString() {
        if (type == StationTypeEnum.STATION) {
            if (center == null) {
                throw new IllegalStateException("Center is not set for STATION");
            }
            return center.name();
        }
        return "(" + this.getX() + "," + this.getY() + ")";
    }

    public List<Building> getExistingBuildings() {
        return buildings;
    }

    public boolean addBuilding(BuildingTypeEnum type) {
        if (type.getReplacesBuildings() != null && buildings != null) {
            buildings.removeIf(building -> building.getType() == type.getReplacesBuildings());
        }
        return buildings.add(new Building(type));
    }

    public List<CargoGenerator> findCargoGeneratorsWithinRadius(Simulator simulator) {
        List<CargoGenerator> cargoGenerators = new ArrayList<>();
        Grid grid = simulator.getGrid();
        int sizeX = grid.getSizeX();
        int sizeY = grid.getSizeY();
        int radius = getEconomicRadius();
        int leftBound, rightBound, upBound, downBound;
        int centerX;
        int centerY;
        if (radius == 4 && type == StationTypeEnum.STATION && center != null) {
            // Player-defined center for radius 4, then asymmetric grid: 1 left, 1 up, 2 down, 2 right
            switch (center) {
                case NE:
                    centerX = this.getX() + 1; // Shift 1 right for NE
                    centerY = this.getY() - 1; // Shift 1 up for NE
                    break;
                case SE:
                    centerX = this.getX() + 1; // Shift 1 right for SE
                    centerY = this.getY() + 1; // Shift 1 down for SE
                    break;
                case SW:
                    centerX = this.getX() - 1; // Shift 1 left for SW
                    centerY = this.getY() + 1; // Shift 1 down for SW
                    break;
                case NW:
                    centerX = this.getX() - 1; // Shift 1 left for NW
                    centerY = this.getY() - 1; // Shift 1 up for NW
                    break;
                default:
                    centerX = this.getX();
                    centerY = this.getY();
                    break;
            }
            // Define asymmetric grid boundaries from the center
            leftBound = centerX - 1;  // 1 cell left
            rightBound = centerX + 2; // 2 cells right
            upBound = centerY - 1;    // 1 cell up
            downBound = centerY + 2;  // 2 cells down
        } else {
            // Default to square grid based on radius, centered on station
            int halfRadius = radius / 2;
            leftBound = this.getX() - halfRadius;
            rightBound = this.getX() + halfRadius;
            upBound = this.getY() - halfRadius;
            downBound = this.getY() + halfRadius;
        }
        for(int i = Math.max(0, leftBound); i <= Math.min(sizeX - 1, rightBound); i++) {
            for(int j = Math.max(0, upBound); j <= Math.min(sizeY - 1, downBound); j++) {
                Element element = grid.get(i, j);
                if(element instanceof CargoGenerator) {
                    cargoGenerators.add((CargoGenerator) element);
                }
            }
        }
        return cargoGenerators;
    }

    private CargoList defineStationSupply(Simulator simulator) {
        CargoList result = new CargoList();
        List<CargoGenerator> cargoGenerators = this.findCargoGeneratorsWithinRadius(simulator);
        for(CargoGenerator cargoGenerator : cargoGenerators) {
            CargoList elementSupplyList;
            elementSupplyList = cargoGenerator.getSupply();
            if(cargoGenerator instanceof Port) {
                Port port = (Port) cargoGenerator;
                elementSupplyList.increase(port.getImports());
            }
            result.increase(elementSupplyList);
        }
        return result;
    }

    private GradedDemandCargoTypeList defineStationDemand(Simulator simulator) {
        GradedDemandCargoTypeList result = new GradedDemandCargoTypeList();
        List<CargoGenerator> cargoGenerators = this.findCargoGeneratorsWithinRadius(simulator);
        for(CargoGenerator cargoGenerator : cargoGenerators) {
            List<CargoType> elementDemand;
            elementDemand = cargoGenerator.getDemand();
            if(cargoGenerator instanceof Port) {
                Port port = (Port) cargoGenerator;
                List<CargoType> temp = port.getExports();
                for(CargoType tempCargoType : temp) {
                    if(!elementDemand.contains(tempCargoType)) {
                        elementDemand.add(tempCargoType);
                    }
                }
            }
            for(CargoType cargoType : elementDemand) {
                result.add(cargoType);
            }
        }
        return result;
    }

    public void updateDemand() {
        this.demand.updateDemand();
    }

    private CargoList getCargoWithinRadius(Simulator simulator) {
        CargoList result = new CargoList();
        List<CargoGenerator> cargoGenerators = this.findCargoGeneratorsWithinRadius(simulator);
        for(CargoGenerator cargoGenerator : cargoGenerators) {
            result.add(cargoGenerator.getCargo());
        }
        return result;
    }

    public CargoList getSupply() {
        return this.supply;
    }

    public CargoList getSupplyCargo() {
        return this.supplyStorage;
    }

    public List<CargoType> getDemand() {
        return this.demand.getCargoTypes();
    }

    private void sendCargoToElements(Cargo cargo, Simulator simulator) {
        if(cargo.getQuantity() > 0) {
            List<CargoGenerator> cargoGenerators = this.findCargoGeneratorsWithinRadius(simulator);
            for(CargoGenerator cargoGenerator : cargoGenerators) {
                if(cargoGenerator instanceof Industry && ((Industry) cargoGenerator).getIndustryType().equals(IndustryTypeEnum.TRANSFORMING)) {
                    Industry transformingIndustry = (Industry) cargoGenerator;
                    if(transformingIndustry.receiveDemand(cargo)) {
                        cargo.setQuantity(0);
                    }
                } else if(cargoGenerator instanceof Port) {
                    Port port = (Port) cargoGenerator;
                    if(port.receiveDemand(cargo)) {
                        cargo.setQuantity(0);
                    }
                }
            }
        }
    }

    public void buyCargo(Train train, Simulator simulator) {
        CargoList trainCargoList = train.getCarriages().cloneList();
        for(Cargo trainCargo : trainCargoList.toList()) {
            CargoType cargoType = trainCargo.getCargoType();
            double demandBonus = this.demand.calculateBonus(cargoType);
            if(demandBonus != -1) {
                double buildingsBonus = 0;
                for(Building building : this.buildings) {
                    buildingsBonus += building.getType().getBonus();
                }
                double distanceTravelledBonus = Math.min(train.getDistanceMovedToNextStation() * 0.0002, 0.5);
                double valueToPay = cargoType.getBaseCost() * (1 + demandBonus + buildingsBonus + distanceTravelledBonus) * trainCargo.getQuantity();
                simulator.increaseBalance(valueToPay);
                this.demand.increaseArrivals(trainCargo);
                this.sendCargoToElements(trainCargo, simulator);
            }
        }
    }

    public CargoList transferCargo() {
        CargoList result = this.supplyStorage.cloneList();
        this.supplyStorage.emptyCargo();
        return result;
    }

    @Override
    public String toString() {
        return String.format("Station: %s, Type: %s, Coordinates: (%d,%d), Center: %s, Radius: %d",
                name, type.getName(), this.getX() , this.getY(), getCenterString(), getEconomicRadius());
    }

    @Override
    public boolean equals(Object other) {
        if (other == null || this.getClass() != other.getClass()) return false;
        Station otherStation = (Station) other;
        return Objects.equals(this.name, otherStation.name);
    }
}

