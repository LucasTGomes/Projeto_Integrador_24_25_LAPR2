package pt.ipp.isep.dei.Sprint3.domain.constants;

import java.util.ArrayList;
import java.util.List;

/**
 * Enum representing different types of locomotives.
 * Each locomotive is associated with specific properties such as name, fuel type, price, and top speed.
 */
public enum LocomotiveEnum {
    STEPHENSON_ROCKET("Stephenson Rocket", FuelType.STEAM, 7992, 16000.0, 15, 1829, 9999, 6000.0),
    PRUSSIAN("4-2-0 Prussian", FuelType.STEAM, 10882, 35000.0, 30, 1837, 9999, 8000.0),
    AMERICAN_C("4-4-0 American-C", FuelType.STEAM, 12606, 46000.0, 42, 1848, 9999, 5000.0),
    IRON_DUKE("4-2-2 Iron Duke", FuelType.STEAM, 30736, 78000.0, 54, 1855, 9999, 9000.0),
    A3("0-4-0 A3", FuelType.STEAM, 6000, 67000.0, 30, 1865, 9999, 6000.0),
    EIGHT_WHEELER("4-4-0 Eight Wheeler", FuelType.STEAM, 17808, 59000.0, 48, 1868, 9999, 5000.0),
    VULCAN("2-4-0 Vulcan", FuelType.STEAM, 6393, 32000.0, 30, 1872, 9999, 4000.0),
    CONSOLIDATION("2-8-0 Consolidation", FuelType.STEAM, 19512, 51000.0, 40, 1877, 9999, 8000.0),
    MASTODON("4-8-0 Mastodon", FuelType.STEAM, 22395, 60000.0, 45, 1890, 9999, 13000.0),
    BOBO("1-3 Bobo", FuelType.ELECTRICITY, 33116, 85000.0, 55, 1895, 9999, 6000.0),
    CAMELBACK("2-6-0 Camelback", FuelType.STEAM, 15000, 75000.0, 30, 1905, 9999, 9000.0),
    CLASS_1045("Class 1045", FuelType.ELECTRICITY, 11636, 95000.0, 40, 1927, 9999, 6000.0),
    GG1("GG1", FuelType.ELECTRICITY, 42721, 285000.0, 100, 1935, 9999, 19000.0),
    CLASS_E18("Class E18", FuelType.ELECTRICITY, 27493, 97000.0, 93, 1936, 9999, 16000.0),
    CLASS_1020("Class 1020", FuelType.ELECTRICITY, 21545, 119000.0, 56, 1941, 9999, 18000.0),
    ALCO_PA_1("Alco PA-1", FuelType.DIESEL, 52800, 210000.0, 90, 1946, 9999, 16000.0),
    F9("F9", FuelType.DIESEL, 63000, 337000.0, 110, 1949, 9999, 18000.0),
    E69("E69", FuelType.ELECTRICITY, 12837, 86000.0, 31, 1955, 9999, 8000.0),
    GP18("GP18", FuelType.DIESEL, 55131, 245000.0, 83, 1958, 9999, 15000.0),
    V200("V200", FuelType.DIESEL, 53878, 160000.0, 87, 1959, 9999, 19000.0),
    SHINKANSEN_BULLET("Shinkansen Bullet", FuelType.ELECTRICITY, 66680, 650000.0, 130, 1966, 9999, 66000.0),
    FP45("FP45", FuelType.DIESEL, 65740, 366000.0, 106, 1968, 9999, 14000.0),
    SD45("SD45", FuelType.DIESEL, 36009, 280000.0, 65, 1972, 9999, 21000.0),
    SDP40("SDP40", FuelType.DIESEL, 61996, 292000.0, 103, 1973, 9999, 18000.0),
    CLASS_E111("Class E111", FuelType.ELECTRICITY, 38016, 390000.0, 85, 1974, 9999, 17000.0),
    DASH_9("Dash-9", FuelType.DIESEL, 68410, 478000.0, 70, 1993, 9999, 18000.0),
    AMD_103("AMD-103", FuelType.DIESEL, 88068, 425000.0, 105, 1993, 9999, 25000.0),
    THALYS_BULLET("Thalys Bullet", FuelType.ELECTRICITY, 111756, 1000000.0, 186, 1994, 9999, 78000.0),
    EUROSTAR_TSC("Eurostar (TSC)", FuelType.ELECTRICITY, 96135, 1600000.0, 175, 1994, 9999, 65000.0),
    CLASS_232("Class 232", FuelType.DIESEL, 72625, 492000.0, 75, 1997, 9999, 35000.0);

    private final String locomotiveType;
    private final FuelType fuelType;
    private final double fuelCost;
    private final double price;
    private final int topSpeed;
    private final int startYear;
    private final int endYear;
    private final double maintenanceCost;

    /**
     * Constructs an instance of the locomotive enum with the specified properties.
     *
     * @param locomotiveName The name of the locomotive. Must not be null or blank.
     * @param fuelType       The fuel type used by the locomotive. Must not be null.
     * @param price          The price of the locomotive in euros. Must be greater than 0.
     * @param topSpeed       The top speed of the locomotive, measured in kilometers per hour. Must be greater than 0.
     * @throws NullPointerException     If the {@code locomotiveType} or {@code fuelType} is null.
     * @throws IllegalArgumentException If the {@code locomotiveType} is blank, or if the {@code price} or {@code topSpeed} is less than or equal to 0.
     */
    LocomotiveEnum(String locomotiveName, FuelType fuelType, double fuelCost, double price, int topSpeed, int startYear, int endYear, double maintenanceCost) {
        if(locomotiveName == null) {
            throw new NullPointerException("Locomotive name cannot be null");
        } else if(locomotiveName.isBlank()) {
            throw new IllegalArgumentException("Locomotive name cannot be blank");
        }
        if(fuelType == null) {
            throw new NullPointerException("Fuel type cannot be null");
        }
        if(fuelCost <= 0) {
            throw new IllegalArgumentException("Fuel cost cannot be negative nor zero.");
        }
        if(price <= 0) {
            throw new IllegalArgumentException("Price cannot be negative nor zero.");
        }
        if(topSpeed <= 0) {
            throw new IllegalArgumentException("Top speed cannot be negative nor zero.");
        }
        if(startYear <= 0) {
            throw new IllegalArgumentException("Start year cannot be negative nor zero.");
        }
        if(endYear <= 0) {
            throw new IllegalArgumentException("End year cannot be negative nor zero.");
        }
        if(maintenanceCost <= 0) {
            throw new IllegalArgumentException("Maintenance cost cannot be negative nor zero.");
        }
        this.locomotiveType = locomotiveName;
        this.fuelType = fuelType;
        this.fuelCost = fuelCost;
        this.price = price;
        this.topSpeed = topSpeed;
        this.startYear = startYear;
        this.endYear = endYear;
        this.maintenanceCost = maintenanceCost;
    }

    /**
     * Retrieves the name of the locomotive.
     *
     * @return A {@link String} representing the locomotive name.
     */
    public String getType() {
        return this.locomotiveType;
    }

    /**
     * Retrieves the price of the locomotive.
     *
     * @return A {@code double} representing the locomotive's price.
     */
    public double getPrice() {
        return this.price;
    }

    /**
     * Retrieves the fuel type of the locomotive.
     *
     * @return A {@link FuelType} representing the type of fuel used by the locomotive.
     */
    public FuelType getFuelType() {
        return this.fuelType;
    }

    /**
     * Retrieves the fuel cost of the locomotive.
     *
     * @return A {@code double} representing the cost of the fuel used by the locomotive.
     */
    public double getFuelCost() {
        return this.fuelCost;
    }

    /**
     * Retrieves the maximum speed of the locomotive.
     *
     * @return An {@code int} representing the top speed of the locomotive in kilometers per unit of time.
     */
    public int getTopSpeed() {
        return this.topSpeed;
    }

    /**
     * Retrieves the start year of the locomotive.
     *
     * @return An {@code int} representing the year on which the locomotive was introduced.
     */
    public int getStartYear(){
        return this.startYear;
    }

    /**
     * Retrieves the end year of the locomotive.
     *
     * @return An {@code int} representing the year on which the locomotive was excluded.
     */
    public int getEndYear(){
        return this.endYear;
    }

    /**
     * Retrieves the price of the maintenance of the Locomotive.
     *
     * @return An {@code double} representing the price for locomotive maintenance.
     */
    public double getMaintenanceCost(){
        return this.maintenanceCost;
    }

    /**
     * Checks if the locomotive runs on electricity
     *
     * @return true if the locomotive is electric, false if otherwise
     */
    public boolean isElectric() {
        return (this.fuelType == FuelType.ELECTRICITY);
    }

    /**
     * Provides a formatted string representation of the locomotive, including its name, fuel type, price, and top speed.
     *
     * @return A {@link String} with the details of the locomotive.
     */
    @Override
    public String toString() {
        return String.format(
                "  - Model: %s\n" +
                "  - Fuel Type: %s\n" +
                "  - Price: %.2f$\n" +
                "  - Top Speed: %d mph\n" +
                        "  - Maintenance Cost: %.2f$\n"
        , this.locomotiveType, this.fuelType.getName(), this.price, this.topSpeed, this.maintenanceCost);
    }
}
