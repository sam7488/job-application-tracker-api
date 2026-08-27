package np.sumit.job_application_tracker_api.dto.request;

import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import np.sumit.job_application_tracker_api.entity.EmploymentType;
import np.sumit.job_application_tracker_api.entity.WorkMode;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UpdateJobRequest {
    @Size(max = 150, message = "Job title must not exceed 150 characters")
    private String title;

    @Size(max = 150, message = "Location must not exceed 150 characters")
    private String location;

    @PositiveOrZero(message = "Salary cannot be negative")
    private BigDecimal salary;

    private EmploymentType employmentType;

    private WorkMode workMode;

    private Long companyId;
}
