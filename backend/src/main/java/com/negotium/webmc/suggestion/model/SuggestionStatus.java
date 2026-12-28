package com.negotium.webmc.suggestion.model;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

public enum SuggestionStatus {
    OPEN("open"),
    CLOSED("closed");

    private final String dbValue;

    SuggestionStatus(String dbValue) {
        this.dbValue = dbValue;
    }

    public String getDbValue() {
        return dbValue;
    }

    @Converter
    public static class SuggestionStatusConverter implements AttributeConverter<SuggestionStatus, String> {

        @Override
        public String convertToDatabaseColumn(SuggestionStatus attribute) {
            return attribute == null ? null : attribute.dbValue;
        }

        @Override
        public SuggestionStatus convertToEntityAttribute(String dbData) {
            if (dbData == null) {
                return null;
            }
            for (SuggestionStatus status : values()) {
                if (status.dbValue.equals(dbData)) {
                    return status;
                }
            }
            throw new IllegalArgumentException("Unknown suggestion status: " + dbData);
        }
    }
}
