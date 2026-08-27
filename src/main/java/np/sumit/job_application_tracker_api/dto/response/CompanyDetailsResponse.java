package np.sumit.job_application_tracker_api.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CompanyDetailsResponse {
    private Long id;
    private String name;
    private List<JobSummaryResponse> jobs;
}
