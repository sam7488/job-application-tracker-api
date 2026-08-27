package np.sumit.job_application_tracker_api.service;

import np.sumit.job_application_tracker_api.dto.request.CreateJobRequest;
import np.sumit.job_application_tracker_api.dto.request.UpdateJobRequest;
import np.sumit.job_application_tracker_api.dto.response.JobResponse;
import np.sumit.job_application_tracker_api.entity.Company;
import np.sumit.job_application_tracker_api.entity.Job;
import np.sumit.job_application_tracker_api.exception.CompanyNotFoundException;
import np.sumit.job_application_tracker_api.exception.JobNotFoundException;
import np.sumit.job_application_tracker_api.mapper.JobMapper;
import np.sumit.job_application_tracker_api.repository.CompanyRepository;
import np.sumit.job_application_tracker_api.repository.JobRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class JobService {
    private final JobRepository jobRepository;
    private final CompanyRepository companyRepository;
    private final JobMapper jobMapper;

    public JobService(
            JobRepository jobRepository,
            CompanyRepository companyRepository,
            JobMapper jobMapper
    ) {
        this.jobRepository = jobRepository;
        this.companyRepository = companyRepository;
        this.jobMapper = jobMapper;
    }

    @Transactional
    public JobResponse createJob(CreateJobRequest req) {
        Long companyId = req.getCompanyId();

        Company company = companyRepository.findById(companyId)
                .orElseThrow(
                        () -> new CompanyNotFoundException(
                                "Company with id " + companyId + " not found"
                        )
                );

        Job job = jobMapper.toEntity(req, company);

        jobRepository.save(job);

        return jobMapper.toResponse(job);
    }

    public JobResponse getJobById(Long id) {
        Job job = jobRepository.findById(id)
                .orElseThrow(
                        () -> new JobNotFoundException(
                                "Job with id " + id + " does not exist"
                        )
                );

        return jobMapper.toResponse(job);
    }

    public List<JobResponse> getAllJobs() {
        List<Job> companies = jobRepository.findAll();
        return companies.stream().map(jobMapper::toResponse).toList();
    }

    @Transactional
    public JobResponse updateJob(Long id, UpdateJobRequest updateJobRequest) {
        Job job = jobRepository.findById(id)
                .orElseThrow(
                        () -> new JobNotFoundException(
                                "Job with id " + id + " does not exist"
                        )
                );
        System.out.println("Before: " + job.getTitle());

        if(updateJobRequest.getTitle() != null) {
            job.setTitle(updateJobRequest.getTitle());
        }
        System.out.println("Before: " + job.getTitle());

        if(updateJobRequest.getLocation() != null) {
            job.setLocation(updateJobRequest.getLocation());
        }
        if(updateJobRequest.getSalary() != null) {
            job.setSalary(updateJobRequest.getSalary());
        }
        if(updateJobRequest.getEmploymentType() != null) {
            job.setEmploymentType(updateJobRequest.getEmploymentType());
        }
        if(updateJobRequest.getWorkMode() != null) {
            job.setWorkMode(updateJobRequest.getWorkMode());
        }

        if(updateJobRequest.getCompanyId() != null) {
            Long companyId = updateJobRequest.getCompanyId();
            Company company = companyRepository.findById(
                    companyId
            ).orElseThrow(
                    () -> new CompanyNotFoundException(
                            "Company with id " + companyId + " does not exist"
                    )
            );
            job.setCompany(company);
        }

        return jobMapper.toResponse(job);
    }

    @Transactional
    public void deleteJob(Long id) {
        Job job = jobRepository.findById(id)
                .orElseThrow(
                        () -> new JobNotFoundException(
                                "Job with id " + id + " does not exist"
                        )
                );

        jobRepository.delete(job);
    }
}
