package np.sumit.job_application_tracker_api.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import np.sumit.job_application_tracker_api.entity.ApplicationStatus;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CreateJobApplicationRequest {

    @NotNull(message = "Application date is required")
    @PastOrPresent(message = "Application date can't be in future")
    private LocalDate applicationDate;

    @NotNull(message = "Status is required")
    private ApplicationStatus applicationStatus;

    @Size(max = 1000, message = "Notes must not exceed 1000 characters")
    private String notes;

    @NotNull(message = "Job Id is required")
    private Long jobId;
}
