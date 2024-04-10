package edu.ucalgary.oop.enums;

public enum dbBooleanValue {
    TRUE("Y"),
    FALSE("N");

    private final String value;

    dbBooleanValue(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public static dbBooleanValue fromValue(String value) {
        for (dbBooleanValue v : dbBooleanValue.values()) {
            if (v.value.equals(value)) {
                return v;
            }
        }
        return null;
    }

    public static dbBooleanValue fromBoolean(boolean value) {
        return value ? TRUE : FALSE;
    }

    public boolean toBoolean() {
        return this == TRUE;
    }
}
