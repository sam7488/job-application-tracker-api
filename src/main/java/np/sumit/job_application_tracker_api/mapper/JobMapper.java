package np.sumit.job_application_tracker_api.mapper;

import np.sumit.job_application_tracker_api.dto.request.AddJobRequest;
import np.sumit.job_application_tracker_api.dto.request.CreateJobRequest;
import np.sumit.job_application_tracker_api.dto.response.JobResponse;
import np.sumit.job_application_tracker_api.dto.response.JobSummaryResponse;
import np.sumit.job_application_tracker_api.entity.Company;
import np.sumit.job_application_tracker_api.entity.Job;
import org.springframework.stereotype.Component;

@Component
public class JobMapper {
    public Job toEntity(AddJobRequest jobRequest, Company company) {
        Job job = new Job();

        job.setTitle(jobRequest.getTitle());
        job.setLocation(jobRequest.getLocation());
        job.setSalary(jobRequest.getSalary());
        job.setWorkMode(jobRequest.getWorkMode());
        job.setEmploymentType(jobRequest.getEmploymentType());
        job.setCompany(company);

        return job;
    }

    public JobResponse toResponse(Job job) {
        JobResponse jobResponse = new JobResponse();

        jobResponse.setId(job.getId());
        jobResponse.setTitle(job.getTitle());
        jobResponse.setLocation(job.getLocation());
        jobResponse.setSalary(job.getSalary());
        jobResponse.setWorkMode(job.getWorkMode());
        jobResponse.setEmploymentType(job.getEmploymentType());
        jobResponse.setCompanyName(job.getCompany().getName());

        return jobResponse;
    }

    public JobSummaryResponse toSummaryResponse(Job job) {
        JobSummaryResponse jobSummaryResponse = new JobSummaryResponse();

        jobSummaryResponse.setId(job.getId());
        jobSummaryResponse.setTitle(job.getTitle());
        jobSummaryResponse.setLocation(job.getLocation());
        jobSummaryResponse.setSalary(job.getSalary());
        jobSummaryResponse.setWorkMode(job.getWorkMode());
        jobSummaryResponse.setEmploymentType(job.getEmploymentType());

        return jobSummaryResponse;
    }

}
