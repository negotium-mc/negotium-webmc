package com.negotium.webmc.ticket.model;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

public enum TicketStatus {
    OPEN("open"),
    IN_PROGRESS("in_progress"),
    RESOLVED("resolved"),
    CLOSED("closed");

    private final String dbValue;

    TicketStatus(String dbValue) {
        this.dbValue = dbValue;
    }

    public String getDbValue() {
        return dbValue;
    }

    @Converter
    public static class TicketStatusConverter implements AttributeConverter<TicketStatus, String> {

        @Override
        public String convertToDatabaseColumn(TicketStatus attribute) {
            return attribute == null ? null : attribute.dbValue;
        }

        @Override
        public TicketStatus convertToEntityAttribute(String dbData) {
            if (dbData == null) {
                return null;
            }
            for (TicketStatus status : values()) {
                if (status.dbValue.equals(dbData)) {
                    return status;
                }
            }
            throw new IllegalArgumentException("Unknown ticket status: " + dbData);
        }
    }
}
