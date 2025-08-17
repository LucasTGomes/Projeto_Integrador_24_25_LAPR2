package pt.ipp.isep.dei.Sprint3.domain.constants;

/**
 * Enum representing the types of industries.
 * The industry type can be categorized into one of the following:
 * <ul>
 *     <li>{@link #PRIMARY} - Represents primary sector industries, such as agriculture, fishing, or mining.</li>
 *     <li>{@link #TRANSFORMING} - Represents transforming industries that convert raw materials into finished products.</li>
 *     <li>{@link #MIXED} - Represents industries that engage in both primary and transforming activities.</li>
 * </ul>
 */
public enum IndustryTypeEnum {

    /**
     * Industry type for primary sector industries, such as agriculture, fishing, or mining.
     */
    PRIMARY("Primary sector industries"),

    /**
     * Industry type for transforming industries that process raw materials into finished products.
     */
    TRANSFORMING("Transforming industries"),

    /**
     * Industry type for mixed industries that combine both primary and transforming activities.
     */
    MIXED("Mixed industries");

    private final String displayIndustryType;

    /**
     * Constructor for the {@link IndustryTypeEnum} enum.
     *
     * @param displayIndustryType A human-readable description of the industry type.
     */
    IndustryTypeEnum(String displayIndustryType) {
        this.displayIndustryType = displayIndustryType;
    }

    /**
     * Retrieves the human-readable description of the industry type.
     *
     * @return A {@link String} representing the description of the industry type.
     */
    public String getDisplayIndustryType() {
        return this.displayIndustryType;
    }
}
