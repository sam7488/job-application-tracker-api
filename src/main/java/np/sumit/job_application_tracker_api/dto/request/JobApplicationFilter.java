package np.sumit.job_application_tracker_api.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import np.sumit.job_application_tracker_api.entity.ApplicationStatus;
import np.sumit.job_application_tracker_api.entity.EmploymentType;
import np.sumit.job_application_tracker_api.entity.WorkMode;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class JobApplicationFilter {

    private ApplicationStatus status;

    private LocalDate applicationDateFrom;

    private LocalDate applicationDateTo;

    private String jobTitle;

    private String location;

    private EmploymentType employmentType;

    private WorkMode workMode;

    private BigDecimal minSalary;

    private BigDecimal maxSalary;

    private String companyName;
}

