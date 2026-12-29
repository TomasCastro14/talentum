package com.tomascastro.talentum.matching;

import com.tomascastro.talentum.model.JobPosting;

public class Recommendation {
    private final JobPosting jobPosting;
    private int score;

    public Recommendation(JobPosting jobPosting) {
        this.jobPosting = jobPosting;
    }
}
