package np.sumit.job_application_tracker_api.service;

import np.sumit.job_application_tracker_api.dto.request.CreateJobApplicationRequest;
import np.sumit.job_application_tracker_api.dto.request.JobApplicationFilter;
import np.sumit.job_application_tracker_api.dto.request.UpdateJobApplicationRequest;
import np.sumit.job_application_tracker_api.dto.response.*;
import np.sumit.job_application_tracker_api.entity.*;
import np.sumit.job_application_tracker_api.exception.JobApplicationNotFoundException;
import np.sumit.job_application_tracker_api.exception.JobNotFoundException;
import np.sumit.job_application_tracker_api.exception.UserNotFoundException;
import np.sumit.job_application_tracker_api.mapper.JobApplicationMapper;
import np.sumit.job_application_tracker_api.repository.JobApplicationRepository;
import np.sumit.job_application_tracker_api.repository.JobRepository;
import np.sumit.job_application_tracker_api.security.CurrentUserService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentMatchers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class JobApplicationServiceTest {
    @Mock
    private JobApplicationRepository jobApplicationRepository;

    @Mock
    private JobApplicationMapper jobApplicationMapper;

    @Mock
    private JobRepository jobRepository;

    @Mock
    private CurrentUserService currentUserService;

    @InjectMocks
    private JobApplicationService jobApplicationService;

    @Test
    void shouldThrowExceptionIfJobNotFoundWhenCreatingJobApplication() {
        CreateJobApplicationRequest request = new CreateJobApplicationRequest();
        request.setJobId(1L);

        when(jobRepository.findById(request.getJobId()))
                .thenReturn(Optional.empty());

        JobNotFoundException ex = assertThrows(
                JobNotFoundException.class,
                () -> jobApplicationService.createJobApplication(request)
        );

        assertEquals("Job with id " + request.getJobId() + " not found", ex.getMessage());
        verify(jobRepository).findById(request.getJobId());
    }

    @Test
    void shouldThrowExceptionIfCurrentUserNotFoundWhenCreatingJobApplication() {
        CreateJobApplicationRequest request = new CreateJobApplicationRequest();
        request.setJobId(1L);

        Job job = new Job();
        when(jobRepository.findById(request.getJobId()))
                .thenReturn(Optional.of(job));

        when(currentUserService.getCurrentUser())
                .thenThrow(new UserNotFoundException("User not found"));

        UserNotFoundException ex = assertThrows(
                UserNotFoundException.class,
                () -> jobApplicationService.createJobApplication(request)
        );

        assertEquals("User not found", ex.getMessage());

        verify(jobRepository).findById(request.getJobId());
        verify(currentUserService).getCurrentUser();
    }

    @Test
    void shouldCreateJobApplicationSuccessfully() {
        CreateJobApplicationRequest request = new CreateJobApplicationRequest();
        request.setJobId(1L);

        Job job = new Job();
        when(jobRepository.findById(request.getJobId()))
                .thenReturn(Optional.of(job));

        User user = new User();
        when(currentUserService.getCurrentUser())
                .thenReturn(user);

        JobApplication jobApplication = new JobApplication();
        when(jobApplicationMapper.toEntity(request))
                .thenReturn(jobApplication);

        when(jobApplicationRepository.save(jobApplication))
                .thenReturn(jobApplication);

        JobApplicationResponse jobApplicationResponse = new JobApplicationResponse();
        when(jobApplicationMapper.toResponse(jobApplication))
                .thenReturn(jobApplicationResponse);

        assertEquals(
                jobApplicationResponse,
                jobApplicationService.createJobApplication(request)
        );

        verify(jobRepository).findById(request.getJobId());
        verify(currentUserService).getCurrentUser();
        verify(jobApplicationMapper).toEntity(request);
        verify(jobApplicationRepository).save(jobApplication);
        verify(jobApplicationMapper).toResponse(jobApplication);
    }

    @Test
    void shouldThrowExceptionIfJobApplicationIdNotFoundWhenGettingJobApplicationById() {
        User user = new User();
        when(currentUserService.getCurrentUser())
                .thenReturn(user);

        Long jobApplicationId = 1L;
        when(jobApplicationRepository.findByIdAndUser(jobApplicationId, user))
                .thenReturn(Optional.empty());

        JobApplicationNotFoundException ex = assertThrows(
                JobApplicationNotFoundException.class,
                () -> jobApplicationService.getJobApplicationById(jobApplicationId)
        );

        assertEquals(
                "Job Application with id " + jobApplicationId + " not found",
                ex.getMessage()
        );

        verify(currentUserService).getCurrentUser();
        verify(jobApplicationRepository).findByIdAndUser(jobApplicationId, user);
    }

    @Test
    void shouldGetJobApplicationById() {
        User user = new User();
        when(currentUserService.getCurrentUser())
                .thenReturn(user);

        Long jobApplicationId = 1L;
        JobApplication jobApplication = new JobApplication();
        when(jobApplicationRepository.findByIdAndUser(jobApplicationId, user))
                .thenReturn(Optional.of(jobApplication));

        JobApplicationResponse expectedJobApplicationResponse = new JobApplicationResponse();
        when(jobApplicationMapper.toResponse(jobApplication))
                .thenReturn(expectedJobApplicationResponse);

        assertEquals(
                expectedJobApplicationResponse,
                jobApplicationService.getJobApplicationById(jobApplicationId)
        );

        verify(currentUserService).getCurrentUser();
        verify(jobApplicationRepository).findByIdAndUser(jobApplicationId, user);
        verify(jobApplicationMapper).toResponse(jobApplication);
    }

    @Test
    void shouldGetJobApplicationsWithFilterApplied() {
        User user = new User();

        JobApplicationFilter filter = new JobApplicationFilter();
        Pageable pageable = PageRequest.of(0, 5);

        JobApplication jobApplication = new JobApplication();

        Page<JobApplication> applicationPage =
                new PageImpl<>(List.of(jobApplication), pageable, 1);

        JobApplicationResponse expectedJobApplicationResponse = new JobApplicationResponse();

        when(currentUserService.getCurrentUser())
                .thenReturn(user);

        when(jobApplicationRepository.findAll(
                ArgumentMatchers.<Specification<JobApplication>>any(),
                    eq(pageable)
            )
        ).thenReturn(applicationPage);

        when(jobApplicationMapper.toResponse(jobApplication))
                .thenReturn(expectedJobApplicationResponse);

        Page<JobApplicationResponse> result =
                jobApplicationService.getJobApplications(filter, pageable);

        assertEquals(
                expectedJobApplicationResponse,
                result.getContent().getFirst()
        );
        assertEquals(1, result.getTotalElements());
        assertEquals(1, result.getTotalPages());

        verify(currentUserService).getCurrentUser();
        verify(jobApplicationRepository).findAll(
                ArgumentMatchers.<Specification<JobApplication>>any(),
                eq(pageable)
        );
        verify(jobApplicationMapper).toResponse(jobApplication);



    }

    @Test
    void shouldThrowExceptionIfJobApplicationNotFoundWhenUpdatingJobApplication() {
        User user = new User();
        Long applicationId = 1L;
        UpdateJobApplicationRequest req = new UpdateJobApplicationRequest();

        when(currentUserService.getCurrentUser())
                .thenReturn(user);

        when(jobApplicationRepository.findByIdAndUser(applicationId, user))
                .thenReturn(Optional.empty());


        JobApplicationNotFoundException ex = assertThrows(
                JobApplicationNotFoundException.class,
                () -> jobApplicationService.updateJobApplication(applicationId, req)
        );

        assertEquals("Job Application with id " + applicationId + " not found", ex.getMessage());

        verify(currentUserService).getCurrentUser();
        verify(jobApplicationRepository).findByIdAndUser(applicationId, user);
    }

    @Test
    void shouldUpdateJobApplicationSuccessfully() {
        User user = new User();
        Long applicationId = 1L;
        UpdateJobApplicationRequest req = new UpdateJobApplicationRequest();
        JobApplication jobApplication = new JobApplication();
        JobApplicationResponse expectedResponse = new JobApplicationResponse();

        when(currentUserService.getCurrentUser())
                .thenReturn(user);

        when(jobApplicationRepository.findByIdAndUser(applicationId, user))
                .thenReturn(Optional.of(jobApplication));

        when(jobApplicationMapper.toResponse(jobApplication))
                .thenReturn(expectedResponse);

        assertEquals(
                expectedResponse,
                jobApplicationService.updateJobApplication(applicationId, req)
        );

        verify(currentUserService).getCurrentUser();
        verify(jobApplicationRepository).findByIdAndUser(applicationId, user);
        verify(jobApplicationMapper).toResponse(jobApplication);
    }

    @Test
    void shouldDeleteJobApplicationSuccessfully() {
        User user = new User();
        Long applicationId = 1L;
        JobApplication jobApplication = new JobApplication();

        when(currentUserService.getCurrentUser())
                .thenReturn(user);
        when(jobApplicationRepository.findByIdAndUser(applicationId, user))
                .thenReturn(Optional.of(jobApplication));

        jobApplicationService.deleteById(applicationId);

        verify(currentUserService).getCurrentUser();
        verify(jobApplicationRepository).findByIdAndUser(applicationId, user);
        verify(jobApplicationRepository).delete(jobApplication);
    }

    @Test
    void shouldReturnTotalNumberOfJobApplications() {
        User user = new User();

        when(currentUserService.getCurrentUser())
                .thenReturn(user);

        when(jobApplicationRepository.countTotalApplicationsByUser(user))
                .thenReturn(5L);

        assertEquals(5L, jobApplicationService.getTotalApplication());
        verify(currentUserService).getCurrentUser();
        verify(jobApplicationRepository).countTotalApplicationsByUser(user);
    }

    @Test
    void shouldGetApplicationCountByApplicationStatus() {
        User user = new User();

        when(currentUserService.getCurrentUser())
                .thenReturn(user);
        StatusCountResponse statusCountResponse = new StatusCountResponse(
                ApplicationStatus.ACCEPTED,
                5L
        );

        List<StatusCountResponse> expectedResponse = List.of(statusCountResponse);

        when(jobApplicationRepository.countApplicationsByStatus(user))
                .thenReturn(expectedResponse);

        assertEquals(expectedResponse, jobApplicationService.getApplicationCountsByStatus());
        verify(currentUserService).getCurrentUser();
        verify(jobApplicationRepository).countApplicationsByStatus(user);
    }

    @Test
    void shouldGetApplicationCountByCompany() {
        User user = new User();

        when(currentUserService.getCurrentUser())
                .thenReturn(user);

        CompanyCountResponse companyCountResponse = new CompanyCountResponse(
                "companyName",
                5L
        );

        List<CompanyCountResponse> expectedResponse = List.of(companyCountResponse);

        when(jobApplicationRepository.countApplicationsByCompany(user))
                .thenReturn(expectedResponse);

        assertEquals(expectedResponse, jobApplicationService.getApplicationCountsByCompany());
        verify(currentUserService).getCurrentUser();
        verify(jobApplicationRepository).countApplicationsByCompany(user);
    }

    @Test
    void shouldGetApplicationCountByWorkMode() {
        User user = new User();

        WorkModeCountResponse workModeCountResponse = new WorkModeCountResponse(
                WorkMode.REMOTE,
                2L
        );

        List<WorkModeCountResponse> expectedResponse = List.of(workModeCountResponse);

        when(currentUserService.getCurrentUser())
                .thenReturn(user);

        when(jobApplicationRepository.countApplicationsByWorkMode(user))
                .thenReturn(expectedResponse);

        assertEquals(expectedResponse, jobApplicationService.getApplicationCountsByWorkMode());
        verify(currentUserService).getCurrentUser();
        verify(jobApplicationRepository).countApplicationsByWorkMode(user);
    }

    @Test
    void shouldGetApplicationCountByEmploymentType() {
        User user = new User();
        EmploymentTypeCountResponse employmentTypeCountResponse = new EmploymentTypeCountResponse(
                EmploymentType.PART_TIME,
                3L
        );
        List<EmploymentTypeCountResponse> expectedResponse = List.of(employmentTypeCountResponse);

        when(currentUserService.getCurrentUser())
                .thenReturn(user);

        when(jobApplicationRepository.countApplicationsByEmploymentType(user))
                .thenReturn(expectedResponse);

        assertEquals(expectedResponse, jobApplicationService.getApplicationCountsByEmploymentType());
        verify(currentUserService).getCurrentUser();
        verify(jobApplicationRepository).countApplicationsByEmploymentType(user);
    }

    @Test
    void shouldGetApplicationSuccessRate() {
        User user = new User();

        when(currentUserService.getCurrentUser())
                .thenReturn(user);

        when(jobApplicationRepository.calculateSuccessRate(user))
                .thenReturn(35.7);

        assertEquals("35.7 %", jobApplicationService.getSuccessRateApplications());
        verify(currentUserService).getCurrentUser();
        verify(jobApplicationRepository).calculateSuccessRate(user);
    }
}
