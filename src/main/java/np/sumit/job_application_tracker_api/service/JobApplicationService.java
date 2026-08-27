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
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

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

    public List<JobApplicationResponse> getJobApplications(
            JobApplicationFilter filter,
            Pageable pageable
    ) {
        User currentUser = currentUserService.getCurrentUser();

        Page<JobApplication> jobApplications;

        if (filter.getCompanyName() != null &&
                !filter.getCompanyName().isBlank()
        ) {
            jobApplications =
                    jobApplicationRepository
                            .findByUserAndJobCompanyNameContainingIgnoreCase(
                                    currentUser,
                                    filter.getCompanyName(),
                                    pageable
                            );

        } else if (filter.getJobTitle() != null &&
                !filter.getJobTitle().isBlank()
        ) {
            jobApplications =
                    jobApplicationRepository
                            .findByUserAndJobTitleContainingIgnoreCase(
                                    currentUser,
                                    filter.getJobTitle(),
                                    pageable
                            );

        }
        else if (filter.getStatus() != null) {
            jobApplications =
                    jobApplicationRepository
                            .findByUserAndStatus(
                                    currentUser,
                                    filter.getStatus(),
                                    pageable
                            );

        }
        else if (filter.getApplicationDateFrom() != null &&
                filter.getApplicationDateTo() != null
        ) {
            jobApplications =
                    jobApplicationRepository
                            .findByUserAndApplicationDateGreaterThanEqualAndApplicationDateLessThanEqual(
                                    currentUser,
                                    filter.getApplicationDateFrom(),
                                    filter.getApplicationDateTo(),
                                    pageable
                            );

        }
        else if (filter.getApplicationDateFrom() != null) {
            jobApplications =
                    jobApplicationRepository
                            .findByUserAndApplicationDateGreaterThanEqual(
                                    currentUser,
                                    filter.getApplicationDateFrom(),
                                    pageable
                            );

        }
        else if (filter.getApplicationDateTo() != null) {
            jobApplications =
                    jobApplicationRepository
                            .findByUserAndApplicationDateLessThanEqual(
                                    currentUser,
                                    filter.getApplicationDateTo(),
                                    pageable
                            );

        }
        else if (filter.getEmploymentType() != null) {
            jobApplications =
                    jobApplicationRepository
                            .findByUserAndJobEmploymentType(
                                    currentUser,
                                    filter.getEmploymentType(),
                                    pageable
                            );

        }
        else if (filter.getWorkMode() != null) {
            jobApplications =
                    jobApplicationRepository
                            .findByUserAndJobWorkMode(
                                    currentUser,
                                    filter.getWorkMode(),
                                    pageable
                            );

        }
        else if (filter.getLocation() != null &&
                !filter.getLocation().isBlank()
        ) {

            jobApplications =
                    jobApplicationRepository
                            .findByUserAndJobLocationContainingIgnoreCase(
                                    currentUser,
                                    filter.getLocation(),
                                    pageable
                            );

        }
        else if (filter.getMinSalary() != null &&
                filter.getMaxSalary() != null) {

            jobApplications =
                    jobApplicationRepository
                            .findByUserAndJobSalaryBetween(
                                    currentUser,
                                    filter.getMinSalary(),
                                    filter.getMaxSalary(),
                                    pageable
                            );

        }
        else if (filter.getMinSalary() != null) {
            jobApplications =
                    jobApplicationRepository
                            .findByUserAndJobSalaryGreaterThanEqual(
                                    currentUser,
                                    filter.getMinSalary(),
                                    pageable
                            );
        }
        else if (filter.getMaxSalary() != null) {

            jobApplications =
                    jobApplicationRepository
                            .findByUserAndJobSalaryLessThanEqual(
                                    currentUser,
                                    filter.getMaxSalary(),
                                    pageable
                            );

        }
        else {
            jobApplications =
                    jobApplicationRepository
                            .findByUser(currentUser, pageable);
        }


        return jobApplications.stream().map(
                jobApplicationMapper::toResponse
        ).toList();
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
