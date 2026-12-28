package com.tomascastro.talentum.model;

import java.util.Set;

public class Resume {
    private Set<String> skills;
    private String industry;
    private String location;
    private WorkMode preferredWorkMode;

    public Resume(Set<String> skills, String industry, String location, WorkMode preferedWorkMode) {
        this.skills = Set.copyOf(skills);
        this.industry = industry;
        this.location = location;
        this.preferredWorkMode = preferedWorkMode;
    }

    public Set<String> getSkills() {
        return skills;
    }

    public String getIndustry() {
        return industry;
    }

    public String getLocation() {
        return location;
    }

    public WorkMode getPreferedWorkMode() {
        return preferredWorkMode;
    }
}
