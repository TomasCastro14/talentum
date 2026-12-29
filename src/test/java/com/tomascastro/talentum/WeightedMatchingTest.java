package com.tomascastro.talentum;

import com.tomascastro.talentum.matching.MatchingStrategy;
import com.tomascastro.talentum.matching.WeightedMatching;
import com.tomascastro.talentum.model.JobPosting;
import com.tomascastro.talentum.model.Resume;
import com.tomascastro.talentum.model.WorkMode;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Set;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class WeightedMatchingTest {

    private final MatchingStrategy matching = new WeightedMatching(60, 20, 10, 10);

    private Resume newPerfectResume() {
        return new Resume(
                Set.of("Java", "Spring", "React"),
                "Technology",
                "Buenos Aires",
                WorkMode.HYBRID
        );
    }

    private Resume newGoodResume() {
        return new Resume(
                Set.of("Java", "Spring", "React"),
                "Technology",
                "La Plata",
                WorkMode.REMOTE
        );
    }

    private Resume newBadResume() {
        return new Resume(
                Set.of("C++", "Rust", "Go"),
                "IA training",
                "Montevideo",
                WorkMode.ON_SITE
        );
    }

    private JobPosting newJobPosting() {
        return JobPosting.create(
                UUID.randomUUID(),            // recruiterId
                "Acme",                       // company
                "Java Developer",             // title
                "Backend role",               // description
                "Technology",                 // industry
                "Buenos Aires",               // location
                WorkMode.HYBRID,
                Set.of("Java", "Spring", "React"),     // skills
                LocalDate.of(2027, 1, 15)
        );
    }

    @Test
    void perfectScore() {
        Resume perfectResume = newPerfectResume();
        JobPosting jobPosting = newJobPosting();

        assertEquals(100, matching.calculate(perfectResume, jobPosting));
    }

    @Test
    void goodScore() {
        Resume goodResume = newGoodResume();
        JobPosting jobPosting = newJobPosting();

        assertEquals(80, matching.calculate(goodResume, jobPosting));
    }

    @Test
    void badScore() {
        Resume badResume = newBadResume();
        JobPosting jobPosting = newJobPosting();

        assertEquals(0, matching.calculate(badResume, jobPosting));
    }

    @Test
    void cantCreateMatchIfNegative() {
        assertThrows(IllegalArgumentException.class,
                () -> new WeightedMatching(-1, 20, 10, -1));
    }

    @Test
    void cantCreateMatchIfNotHundred(){
        assertThrows(IllegalArgumentException.class,
                () -> new WeightedMatching(10, 20, 10, 10));
    }
}
