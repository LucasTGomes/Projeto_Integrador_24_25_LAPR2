package pt.ipp.isep.dei.Sprint3.domain;

import pt.ipp.isep.dei.Sprint3.domain.constants.CargoType;

import java.io.Serializable;
import java.util.*;

public class City extends Element implements CargoGenerator, Serializable {
    private static final long serialVersionUID = 1L;
    private final String name;
    private final int numHouseBlock;
    private CargoList supplyStorage;
    private int passengersGenerationFactor;
    private int mailGenerationFactor;

    private final Set<Coord> houseBlockPositions = new HashSet<>();


    public City(String name, int x, int y) {
        super(x, y);
        if (name == null) {
            throw new NullPointerException("Name cannot be null");
        }
        this.name = name;
        this.numHouseBlock = createWithAutoBlocks();
    }

    public City(String name, int x, int y, int numHouseBlock) {
        super(x,y);
        if (name == null) {
            throw new NullPointerException("Name cannot be null");
        }
        this.name = name;
        this.numHouseBlock = createWithManualBlocks(numHouseBlock);
    }

    public City(City other) {
        super(other.getX(), other.getY());
        this.name = other.getName();
        this.numHouseBlock = other.getNumHouseBlock();
        this.supplyStorage = new CargoList();
        this.passengersGenerationFactor = 1;
        this.mailGenerationFactor = 1;
    }

    public static int createWithAutoBlocks() {
         return 5;
    }

    public static int createWithManualBlocks(int numHouseBlock) {
        return numHouseBlock;
    }

    public String getName() {
        return this.name;
    }

    public int getNumHouseBlock() {
        return this.numHouseBlock;
    }

    public CargoList getSupply() {
        CargoList supply = new CargoList();
        supply.add(new Cargo(CargoType.PASSENGERS, this.numHouseBlock * this.passengersGenerationFactor));
        supply.add(new Cargo(CargoType.MAIL, this.numHouseBlock * this.mailGenerationFactor));
        return supply;
    }

    public List<CargoType> getDemand() {
        List<CargoType> demand = new ArrayList<>();
        demand.add(CargoType.PASSENGERS);
        demand.add(CargoType.MAIL);
        return demand;
    }

    public CargoList getCargo() {
        return this.supplyStorage;
    }

    public void changeSupply(CargoList scenarioAffectedCargo) {
        for(Cargo affectedCargo : scenarioAffectedCargo.toList()) {
            if(affectedCargo.getCargoType() == CargoType.PASSENGERS) {
                this.passengersGenerationFactor = affectedCargo.getQuantity();
            } else if(affectedCargo.getCargoType() == CargoType.MAIL) {
                this.mailGenerationFactor = affectedCargo.getQuantity();
            }
        }
    }

    public void generateSupply() {
        this.supplyStorage.increase(this.getSupply());
    }

    public Set<Coord> getHouseBlockPositions() {
        return Set.copyOf(houseBlockPositions);
    }

    public int placeHouseBlocksAutomatically(Map map) {
        int cx = getX(), cy = getY();
        int radius = (numHouseBlock <= 15) ? 2 : 3;
        double sigma = radius / 3.0;
        Random rnd = new Random();

        houseBlockPositions.clear();
        int placed = 0;

        while (placed < numHouseBlock) {
            boolean done = false;
            int attempts = 0;
            while (!done && attempts < 100) {
                attempts++;
                int dx = (int)Math.round(rnd.nextGaussian() * sigma);
                int dy = (int)Math.round(rnd.nextGaussian() * sigma);
                if (Math.abs(dx) > radius || Math.abs(dy) > radius) {
                    continue;
                }
                int x = cx + dx, y = cy + dy;
                if (!map.isWithinBounds(x, y) || !map.isEmpty(x, y)) {
                    continue;
                }
                map.setAt(x, y, this);
                houseBlockPositions.add(new Coord(x, y));
                placed++;
                done = true;
            }
            if (!done) {
                break;
            }
        }
        return placed;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        City city = (City) o;

        return numHouseBlock == city.numHouseBlock && name.equals(city.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, numHouseBlock);
    }

    public static class Coord implements Serializable {
        public final int x, y;
        public Coord(int x, int y) {
            this.x = x;
            this.y = y;
        }
        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Coord)) return false;
            Coord c = (Coord) o;
            return x == c.x && y == c.y;
        }
        @Override
        public int hashCode() {
            return 31 * x + y;
        }
        @Override
        public String toString() {
            return "(" + x + "," + y + ")";
        }
    }
}



