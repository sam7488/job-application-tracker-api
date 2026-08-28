package np.sumit.job_application_tracker_api.dto.response;

import np.sumit.job_application_tracker_api.entity.EmploymentType;

public record EmploymentTypeCountResponse(
        EmploymentType employmentType,
        long count
) {
}
