package com.negotium.webmc.action.model;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

public enum ActionStatus {
    PENDING("pending"),
    IN_PROGRESS("in_progress"),
    COMPLETED("done"),
    FAILED("failed");

    private final String dbValue;

    ActionStatus(String dbValue) {
        this.dbValue = dbValue;
    }

    public String getDbValue() {
        return dbValue;
    }

    @Converter
    public static class ActionStatusConverter implements AttributeConverter<ActionStatus, String> {

        @Override
        public String convertToDatabaseColumn(ActionStatus attribute) {
            return attribute == null ? null : attribute.dbValue;
        }

        @Override
        public ActionStatus convertToEntityAttribute(String dbData) {
            if (dbData == null) {
                return null;
            }
            for (ActionStatus status : values()) {
                if (status.dbValue.equals(dbData)) {
                    return status;
                }
            }
            throw new IllegalArgumentException("Unknown action status: " + dbData);
        }
    }
}
