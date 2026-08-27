package np.sumit.job_application_tracker_api.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CreateJobRequest extends AddJobRequest {

    @NotNull(message = "Company is required")
    private Long companyId;
}

