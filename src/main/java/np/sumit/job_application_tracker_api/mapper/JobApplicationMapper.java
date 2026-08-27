package np.sumit.job_application_tracker_api.mapper;

import np.sumit.job_application_tracker_api.dto.request.CreateJobApplicationRequest;
import np.sumit.job_application_tracker_api.dto.response.JobApplicationResponse;
import np.sumit.job_application_tracker_api.entity.JobApplication;
import org.springframework.stereotype.Component;


@Component
public class JobApplicationMapper {
    private final JobMapper jobMapper;

    public JobApplicationMapper(JobMapper jobMapper) {
        this.jobMapper = jobMapper;
    }

    public JobApplication toEntity(CreateJobApplicationRequest request) {
        JobApplication jobApplication = new JobApplication();
        jobApplication.setApplicationDate(request.getApplicationDate());
        jobApplication.setStatus(request.getApplicationStatus());
        jobApplication.setNotes(request.getNotes());

        return jobApplication;
    }

    public JobApplicationResponse toResponse(JobApplication jobApplication) {
        JobApplicationResponse jobApplicationResponse = new JobApplicationResponse();

        jobApplicationResponse.setId(jobApplication.getId());
        jobApplicationResponse.setApplicationDate(jobApplication.getApplicationDate());
        jobApplicationResponse.setStatus(jobApplication.getStatus());
        jobApplicationResponse.setNotes(jobApplication.getNotes());
        jobApplicationResponse.setJob(
                jobMapper.toResponse(jobApplication.getJob())
        );

        return jobApplicationResponse;
    }
}
