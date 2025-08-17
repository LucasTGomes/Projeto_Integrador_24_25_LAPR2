package pt.ipp.isep.dei.Sprint3.MDISC.Enum;

/**
 * Represents the different types of stations in the system.
 * Each station type is identified by a unique single-character initial.
 */
public enum StationTypeEnum {
    /** Depot station type, represented by 'D' */
    DEPOT('D'),

    /** Regular station type, represented by 'S' */
    STATION('S'),

    /** Terminal station type, represented by 'T' */
    TERMINAL('T');

    private final char initial;

    /**
     * Constructs a StationTypeEnum with the specified initial character.
     *
     * @param initial the single-character identifier for this station type
     */
    StationTypeEnum(char initial) {
        this.initial = initial;
    }

    /**
     * Returns the station type corresponding to the given initial character.
     *
     * @param initial the character representing the station type ('D', 'S', or 'T')
     * @return the corresponding StationTypeEnum
     * @throws IllegalArgumentException if the initial does not match any station type
     */
    public static StationTypeEnum getStationType(char initial) {
        for (StationTypeEnum stationType : StationTypeEnum.values()) {
            if (stationType.initial == initial) {
                return stationType;
            }
        }
        throw new IllegalArgumentException("Invalid stationType: " + initial);
    }

    /**
     * Returns an array of all valid initial characters for station types.
     *
     * @return char array containing all valid station type initials
     */
    public static char[] getInitials() {
        char[] initials = new char[StationTypeEnum.values().length];
        for (int i = 0; i < StationTypeEnum.values().length; i++) {
            initials[i] = StationTypeEnum.values()[i].initial;
        }
        return initials;
    }

    /**
     * Returns the initial character that identifies this station type.
     *
     * @return the initial character of this station type
     */
    public char getInitial() {
        return this.initial;
    }
}
