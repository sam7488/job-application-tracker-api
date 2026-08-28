package np.sumit.job_application_tracker_api.dto.response;
import np.sumit.job_application_tracker_api.entity.WorkMode;

public record WorkModeCountResponse(
        WorkMode workMode,
        long count
) {}
