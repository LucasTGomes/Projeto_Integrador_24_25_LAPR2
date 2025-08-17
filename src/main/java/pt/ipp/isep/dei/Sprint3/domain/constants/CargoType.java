package pt.ipp.isep.dei.Sprint3.domain.constants;

public enum CargoType {
    // Have around 10-15 CargoTypes, TBD
    COAL(28000),
    IRON(28000),
    BAUXITE(28000),
    CHEMICALS(37000),
    STEEL(35000),
    ALUMINUM(35000),
    FERTILIZER(35000),
    PASSENGERS(56000),
    MAIL(65000),
    RUBBER(28000),
    TIRES(35000),
    AUTOS(49000),
    GOODS(42000),
    MUNITIONS(38000),
    WEAPONS(38000);

    private final double baseCost;

    CargoType(double baseCost) {
        this.baseCost = baseCost;
    }

    public double getBaseCost() {
        return this.baseCost;
    }

    @Override
    public String toString() {
        StringBuilder name = new StringBuilder();
        name.append(this.name().charAt(0));
        name.append(this.name().substring(1).toLowerCase());
        return name.toString();
    }
}
