package np.sumit.job_application_tracker_api.service;

import np.sumit.job_application_tracker_api.dto.request.CreateJobApplicationRequest;
import np.sumit.job_application_tracker_api.dto.request.JobApplicationFilter;
import np.sumit.job_application_tracker_api.dto.request.UpdateJobApplicationRequest;
import np.sumit.job_application_tracker_api.dto.response.JobApplicationResponse;
import np.sumit.job_application_tracker_api.entity.Job;
import np.sumit.job_application_tracker_api.entity.JobApplication;
import np.sumit.job_application_tracker_api.entity.User;
import np.sumit.job_application_tracker_api.exception.JobApplicationNotFoundException;
import np.sumit.job_application_tracker_api.exception.JobNotFoundException;
import np.sumit.job_application_tracker_api.mapper.JobApplicationMapper;
import np.sumit.job_application_tracker_api.repository.JobApplicationRepository;
import np.sumit.job_application_tracker_api.repository.JobRepository;
import np.sumit.job_application_tracker_api.security.CurrentUserService;
import np.sumit.job_application_tracker_api.specification.JobApplicationSpecification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class JobApplicationService {
    private final JobApplicationRepository jobApplicationRepository;
    private final JobApplicationMapper jobApplicationMapper;
    private final JobRepository jobRepository;
    private final CurrentUserService currentUserService;

    public JobApplicationService(
            JobApplicationRepository jobApplicationRepository,
            JobApplicationMapper jobApplicationMapper,
            JobRepository jobRepository,
            CurrentUserService currentUserService
    ) {
        this.jobApplicationRepository = jobApplicationRepository;
        this.jobApplicationMapper = jobApplicationMapper;
        this.jobRepository = jobRepository;
        this.currentUserService = currentUserService;
    }

    @Transactional
    public JobApplicationResponse createJobApplication(CreateJobApplicationRequest request) {
        User currentUser = currentUserService.getCurrentUser();

        JobApplication jobApplication =jobApplicationMapper.toEntity(request);
        jobApplication.setUser(currentUser);

        Job job = jobRepository.findById(request.getJobId())
                        .orElseThrow(
                                () -> new JobNotFoundException(
                                        "Job with id " + request.getJobId() + " not found"
                                )
                        );

        jobApplication.setJob(job);

        jobApplicationRepository.save(jobApplication);

        return jobApplicationMapper.toResponse(jobApplication);

    }

    public JobApplicationResponse getJobApplicationById(Long id) {
        User currentUser = currentUserService.getCurrentUser();

        JobApplication jobApplication = jobApplicationRepository.findByIdAndUser(id, currentUser)
                .orElseThrow(
                        () -> new JobNotFoundException("Job with id " + id + " not found")
                );

        return jobApplicationMapper.toResponse(jobApplication);
    }

    public Page<JobApplicationResponse> getJobApplications(
            JobApplicationFilter filter,
            Pageable pageable
    ) {
        User currentUser = currentUserService.getCurrentUser();

        Specification<JobApplication> specs =
                JobApplicationSpecification.belongsToUser(currentUser)
                        .and(JobApplicationSpecification.addFilters(filter));

        Page<JobApplication> jobApplications = jobApplicationRepository
                .findAll(specs, pageable);

        return jobApplications.map(
                jobApplicationMapper::toResponse
        );
    }

    @Transactional
    public JobApplicationResponse updateJobApplication(Long id, UpdateJobApplicationRequest req) {
        User currentUser = currentUserService.getCurrentUser();

        JobApplication existingApplication = jobApplicationRepository
                .findByIdAndUser(id, currentUser)
                .orElseThrow(
                        () -> new JobApplicationNotFoundException(
                                "Job Application with id " + id + " not found"
                        )
                );

        if(req.getApplicationDate() != null) {
            existingApplication.setApplicationDate(req.getApplicationDate());
        }
        if(req.getStatus() != null) {
            existingApplication.setStatus(req.getStatus());
        }
        if(req.getNotes() != null) {
            existingApplication.setNotes(req.getNotes());
        }

        if(req.getJobId() != null) {
            Long jobId = req.getJobId();
            Job job = jobRepository.findById(jobId)
                    .orElseThrow(
                            () -> new JobNotFoundException("Job with id " + jobId + " not found")
                    );
            existingApplication.setJob(job);
        }

        return jobApplicationMapper.toResponse(existingApplication);
    }

    @Transactional
    public void deleteById(Long id) {
        User currentUser = currentUserService.getCurrentUser();

        JobApplication jobApplication = jobApplicationRepository.findByIdAndUser(id, currentUser)
                .orElseThrow(
                        () -> new JobApplicationNotFoundException(
                                "Job Application with id " + id + " not found"
                        )
                );

        jobApplicationRepository.delete(jobApplication);
    }
}
