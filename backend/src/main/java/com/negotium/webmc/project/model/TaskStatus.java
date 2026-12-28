package com.negotium.webmc.project.model;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

public enum TaskStatus {
    TODO("todo"),
    DONE("done");

    private final String dbValue;

    TaskStatus(String dbValue) {
        this.dbValue = dbValue;
    }

    public String getDbValue() {
        return dbValue;
    }

    @Converter
    public static class TaskStatusConverter implements AttributeConverter<TaskStatus, String> {

        @Override
        public String convertToDatabaseColumn(TaskStatus attribute) {
            return attribute == null ? null : attribute.dbValue;
        }

        @Override
        public TaskStatus convertToEntityAttribute(String dbData) {
            if (dbData == null) {
                return null;
            }
            for (TaskStatus status : values()) {
                if (status.dbValue.equals(dbData)) {
                    return status;
                }
            }
            throw new IllegalArgumentException("Unknown task status: " + dbData);
        }
    }
}
