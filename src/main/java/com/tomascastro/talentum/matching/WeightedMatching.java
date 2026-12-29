package com.tomascastro.talentum.matching;

import com.tomascastro.talentum.matching.MatchingStrategy;
import com.tomascastro.talentum.model.JobPosting;
import com.tomascastro.talentum.model.Resume;

import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

public class WeightedMatching implements MatchingStrategy {
    private final int skillsWeight;
    private final int industryWeight;
    private final int workModeWeight;
    private final int locationWeight;

    public WeightedMatching(int skillsWeight, int industryWeight, int workModeWeight, int locationWeight) {
        if (skillsWeight < 0 || industryWeight < 0 || workModeWeight < 0 || locationWeight < 0) {
            throw new IllegalArgumentException("weights cannot be negative");
        }
        if (skillsWeight + industryWeight + workModeWeight + locationWeight != 100) {
            throw new IllegalArgumentException("weights must add up to 100");
        }
        this.skillsWeight = skillsWeight;
        this.industryWeight = industryWeight;
        this.workModeWeight = workModeWeight;
        this.locationWeight = locationWeight;
    }

    @Override
    public int calculate(Resume resume, JobPosting jobPosting) {
        return skillsScore(resume, jobPosting)
                + industryScore(resume, jobPosting)
                + workModeScore(resume, jobPosting)
                + locationScore(resume, jobPosting);
    }

    private int industryScore(Resume resume, JobPosting jobPosting) {
        boolean matches = normalize(resume.getIndustry()).equals(normalize(jobPosting.getIndustry()));
        return matches ? industryWeight : 0;
    }

    private int workModeScore(Resume resume, JobPosting jobPosting) {
        boolean matches = normalize(resume.getPreferedWorkMode().toString()).equals(normalize(jobPosting.getWorkMode().toString()));
        return matches ? workModeWeight : 0;
    }

    private int locationScore(Resume resume, JobPosting jobPosting) {
        boolean matches = normalize(resume.getLocation()).equals(normalize(jobPosting.getLocation()));
        return matches ? locationWeight : 0;
    }

    private int skillsScore(Resume resume, JobPosting jobPosting) {
        if(jobPosting.getSkills().isEmpty()) return 0;
        if(resume.getSkills().isEmpty()) return 0;

        // Step 1: Normalize both sets
        HashSet<String> resumeSkills = normalize(resume.getSkills());
        HashSet<String> jobSkills = normalize(jobPosting.getSkills());

        // Step 2: Search for coincidences
        int found = 0;
        for(String skill : jobSkills) {
            if(resumeSkills.contains(skill)) found++;
        }

        // Step 3: Translate into points
        return skillsWeight * found / jobSkills.size();
    }

    private String normalize(String text) {
        return text == null ? "" : text.trim().toLowerCase(Locale.ROOT);
    }

    private HashSet<String> normalize(Set<String> items) {
        HashSet<String> clean = new HashSet<>();
        for (String item : items) {
            clean.add(item.toLowerCase());
        }

        return clean;
    }
}