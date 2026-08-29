package np.sumit.job_application_tracker_api.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import np.sumit.job_application_tracker_api.entity.EmploymentType;
import np.sumit.job_application_tracker_api.entity.WorkMode;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CreateJobRequest extends AddJobRequest {

    @NotNull(message = "Company is required")
    private Long companyId;

    public CreateJobRequest(
            String title,
            String location,
            BigDecimal salary,
            EmploymentType employmentType,
            WorkMode workMode,
            Long companyId
    ) {
        super(title, location, salary, employmentType, workMode);
        this.companyId = companyId;
    }

}

