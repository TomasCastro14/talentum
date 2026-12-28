package com.tomascastro.talentum;

import com.tomascastro.talentum.model.*;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.time.LocalDate;
import java.util.Set;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class JobApplicationTest {

    private JobApplication newJobApplication(){
        return JobApplication.create(
                UUID.randomUUID(),
                UUID.randomUUID(),
                10,
                ApplicationSource.AUTOMATIC,
                Instant.now()
        );
    }

    @Test
    public void InvalidApplicationStatusChange() {
        JobApplication jobApp = this.newJobApplication();
        assertEquals(ApplicationStatus.SUBMITTED, jobApp.getStatus());

        assertThrows(IllegalStateException.class,
                () -> jobApp.changeStatus(ApplicationStatus.ACCEPTED)
        );

        assertEquals(ApplicationStatus.SUBMITTED, jobApp.getStatus());
    }

    @Test
    public void ValidApplicationStatusChange(){
        JobApplication jobApp = this.newJobApplication();
        jobApp.changeStatus(ApplicationStatus.IN_REVIEW);

        assertEquals(ApplicationStatus.IN_REVIEW, jobApp.getStatus());

        jobApp.changeStatus(ApplicationStatus.ACCEPTED);

        assertEquals(ApplicationStatus.ACCEPTED, jobApp.getStatus());
    }

    @Test
    public void ClosedApplicationStatusChange(){
        JobApplication jobApp = this.newJobApplication();
        jobApp.changeStatus(ApplicationStatus.IN_REVIEW);
        jobApp.changeStatus(ApplicationStatus.ACCEPTED);

        assertEquals(ApplicationStatus.ACCEPTED, jobApp.getStatus());

        assertThrows(IllegalStateException.class,
                () -> jobApp.changeStatus(ApplicationStatus.REJECTED)
        );
    }

    @Test
    public void RejectedApplicationStatusChange(){
        JobApplication jobApp = this.newJobApplication();
        jobApp.changeStatus(ApplicationStatus.REJECTED);

        assertEquals(ApplicationStatus.REJECTED, jobApp.getStatus());
    }
}
