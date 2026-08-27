package np.sumit.job_application_tracker_api.dto.response;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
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
@JsonPropertyOrder({
        "id",
        "title",
        "location",
        "salary",
        "employmentType",
        "workMode",
        "companyName"
})
public class JobResponse {
    private Long id;
    private String title;
    private String location;
    private BigDecimal salary;
    private EmploymentType employmentType;
    private WorkMode workMode;
    private String companyName;
}
