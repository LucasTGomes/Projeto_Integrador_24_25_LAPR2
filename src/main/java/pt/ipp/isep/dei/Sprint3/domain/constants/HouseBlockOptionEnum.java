package pt.ipp.isep.dei.Sprint3.domain.constants;

/**
 * Enum representing the available options for configuring house blocks.
 * The options can be one of the following:
 * <ul>
 *     <li>{@link #AUTOMATIC} - Indicates that house blocks are automatically configured.</li>
 *     <li>{@link #MANUAL} - Indicates that house blocks are manually configured.</li>
 * </ul>
 */
public enum HouseBlockOptionEnum {

    /**
     * Option for automatic configuration of house blocks.
     */
    AUTOMATIC("Automatic"),

    /**
     * Option for manual configuration of house blocks.
     */
    MANUAL("Manual");

    private final String displayOption;

    /**
     * Constructor for the {@link HouseBlockOptionEnum} enum.
     *
     * @param displayOption A human-readable description of the house block option.
     */
    HouseBlockOptionEnum(String displayOption) {
        this.displayOption = displayOption;
    }

    /**
     * Retrieves the human-readable description of the house block option.
     *
     * @return A {@link String} representing the description of the house block option.
     */
    public String getDisplayOption() {
        return this.displayOption;
    }
}
