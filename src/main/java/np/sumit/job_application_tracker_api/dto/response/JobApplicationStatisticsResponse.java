package np.sumit.job_application_tracker_api.dto.response;

import java.util.List;

public record JobApplicationStatisticsResponse(
        long applicationsCount,
        List<CompanyCountResponse> companyCountResponse,
        List<StatusCountResponse> statusCountResponse,
        List<EmploymentTypeCountResponse> employmentTypeCountResponse,
        List<WorkModeCountResponse> workModeCountResponse
) {
}
