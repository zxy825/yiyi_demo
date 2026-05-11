package com.yiyi.ootd.domain.enums;

/**
 * Represents who can see a published OOTD post.
 */
public enum VisibilityType {
    PUBLIC("public"),
    FRIENDS("friends"),
    PRIVATE("private");

    private final String value;

    VisibilityType(String value) {
        this.value = value;
    }

    /**
     * Returns the frontend-facing enum value.
     *
     * @return stored string value
     */
    public String getValue() {
        return value;
    }

    /**
     * Parses a visibility string sent by the frontend.
     *
     * @param value raw visibility string
     * @return matched visibility enum
     */
    public static VisibilityType fromValue(String value) {
        for (VisibilityType type : values()) {
            if (type.value.equalsIgnoreCase(value)) {
                return type;
            }
        }
        throw new IllegalArgumentException("Unsupported visibility: " + value);
    }
}
