package com.tomascastro.talentum.model;

public enum ApplicationStatus {
    SUBMITTED,
    IN_REVIEW,
    ACCEPTED,
    REJECTED;

    public boolean canChangeStatus(ApplicationStatus status) {
        return switch (this) {
            case SUBMITTED -> status == IN_REVIEW || status == REJECTED;
            case IN_REVIEW -> status == ACCEPTED || status == REJECTED;
            case ACCEPTED, REJECTED -> false;
        };
    }
}
