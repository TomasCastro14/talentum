package com.tomascastro.talentum;

import com.tomascastro.talentum.model.JobPosting;
import com.tomascastro.talentum.model.WorkMode;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Set;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class JobPostingTest {

    private static final LocalDate CLOSING_DATE = LocalDate.of(2027, 1, 15);

    private JobPosting newJobPosting(){
        return JobPosting.create(
                UUID.randomUUID(),            // recruiterId
                "Acme",                       // company
                "Java Developer",             // title
                "Backend role",               // description
                "Technology",                 // industry
                "Buenos Aires",               // location
                WorkMode.REMOTE,
                Set.of("Java", "Spring"),     // skills
                CLOSING_DATE
        );
    }

    @Test
    void isOpenTheDayBeforeClosingDate() {
        JobPosting jobPosting = this.newJobPosting();
        LocalDate dayBefore = CLOSING_DATE.minusDays(1);

        boolean open = jobPosting.isOpen(dayBefore);

        assertTrue(open);
    }

    @Test
    void isOpenTheClosingDate(){
        JobPosting jobPosting = this.newJobPosting();
        LocalDate dayBefore = CLOSING_DATE;

        boolean open = jobPosting.isOpen(dayBefore);

        assertTrue(open);
    }

    @Test
    void isClosedTheNextDay() {
        JobPosting jobPosting = this.newJobPosting();
        LocalDate dayBefore = CLOSING_DATE.plusDays(1);

        boolean open = jobPosting.isOpen(dayBefore);

        assertFalse(open);
    }

    @Test
    void isClosedAfterSuspension() {
        JobPosting jobPosting = this.newJobPosting();
        LocalDate dayBefore = CLOSING_DATE.minusDays(1);

        jobPosting.close();
        boolean open = jobPosting.isOpen(dayBefore);

        assertFalse(open);
    }

    @Test
    void rejectsBlankJobPostingTitle(){
        assertThrows(IllegalArgumentException.class,
                () -> JobPosting.create(UUID.randomUUID(),
                        "Acme",
                        "",
                        "Java Developer",
                        "Software",
                        "Buenos Aires",
                        WorkMode.REMOTE,
                        Set.of("Java", "Python"),
                        CLOSING_DATE));
    }
}
