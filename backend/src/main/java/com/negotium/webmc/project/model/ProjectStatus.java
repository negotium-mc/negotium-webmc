package com.negotium.webmc.project.model;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

public enum ProjectStatus {
    NOT_COMPLETED("not_completed"),
    COMPLETED("completed");

    private final String dbValue;

    ProjectStatus(String dbValue) {
        this.dbValue = dbValue;
    }

    public String getDbValue() {
        return dbValue;
    }

    @Converter
    public static class ProjectStatusConverter implements AttributeConverter<ProjectStatus, String> {

        @Override
        public String convertToDatabaseColumn(ProjectStatus attribute) {
            return attribute == null ? null : attribute.dbValue;
        }

        @Override
        public ProjectStatus convertToEntityAttribute(String dbData) {
            if (dbData == null) {
                return null;
            }
            for (ProjectStatus status : values()) {
                if (status.dbValue.equals(dbData)) {
                    return status;
                }
            }
            throw new IllegalArgumentException("Unknown project status: " + dbData);
        }
    }
}
