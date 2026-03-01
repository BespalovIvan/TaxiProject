package com.bespalov.taxi.domain;

import java.util.Optional;

public enum FareType {
    ECONOMY("эконом"),
    COMFORT("комфорт");
    private final String displayName;

    FareType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    public static Optional<FareType> findByName(String name) {
        for (FareType fareType : values()) {
            if (fareType.getDisplayName().equalsIgnoreCase(name.trim())) {
                return Optional.of(fareType);
            }
        }
        return Optional.empty();
    }
}
