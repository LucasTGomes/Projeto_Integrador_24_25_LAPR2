package pt.ipp.isep.dei.Sprint3.domain.constants;

public enum LineTypeEnum {
    SINGLE("Single", 0.8), DOUBLE("Double", 1.0);

    private final String name;
    private final double speedEffect;

    LineTypeEnum(String name, double speedEffect) {
        this.name = name;
        this.speedEffect = speedEffect;
    }

    public String getName() {
        return this.name;
    }

    public double getSpeedEffect() {
        return this.speedEffect;
    }
}
