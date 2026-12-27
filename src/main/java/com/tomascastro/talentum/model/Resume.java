package com.tomascastro.talentum.model;

import java.util.Set;

public class Resume {
    private Set<String> skills;
    private String industry;
    private String location;
    private WorkMode preferedWorkMode;

    public Resume(Set<String> skills, String industry, String location, WorkMode preferedWorkMode) {
        this.skills = skills;
        this.industry = industry;
        this.location = location;
        this.preferedWorkMode = preferedWorkMode;
    }
}
