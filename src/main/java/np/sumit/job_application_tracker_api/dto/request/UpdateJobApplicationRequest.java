package np.sumit.job_application_tracker_api.dto.request;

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
public class UpdateJobApplicationRequest {
    private LocalDate applicationDate;

    private ApplicationStatus status;

    private String notes;

    private Long jobId;
}
