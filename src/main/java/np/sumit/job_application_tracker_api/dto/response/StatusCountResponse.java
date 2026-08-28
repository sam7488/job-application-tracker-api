package np.sumit.job_application_tracker_api.dto.response;

import np.sumit.job_application_tracker_api.entity.ApplicationStatus;

public record StatusCountResponse (
    ApplicationStatus status,
    long count
){}
