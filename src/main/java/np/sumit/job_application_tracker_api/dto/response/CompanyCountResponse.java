package np.sumit.job_application_tracker_api.dto.response;

public record CompanyCountResponse (
    String companyName,
    long count
) {}
