package model;

public enum SleepQuality {
    GOOD,
    NORMAL,
    BAD;

    public static SleepQuality fromString(String value) {
        return valueOf(value.toUpperCase());
    }
}
