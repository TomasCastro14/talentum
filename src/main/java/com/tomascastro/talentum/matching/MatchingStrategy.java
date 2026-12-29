package com.tomascastro.talentum.matching;

import com.tomascastro.talentum.model.JobPosting;
import com.tomascastro.talentum.model.Resume;

public interface MatchingStrategy {
    public int calculate(Resume resume, JobPosting jobPosting);
}
