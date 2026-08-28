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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.verifyNoInteractions;

@ExtendWith(MockitoExtension.class)
public class JobServiceTest {
    @Mock
    private JobRepository jobRepository;

    @Mock
    private CompanyRepository companyRepository;

    @Mock
    private JobMapper jobMapper;

    @InjectMocks
    private JobService jobService;

    @Test
    void shouldThrowExceptionIfCompanyNotFoundWhenCreatingJob() {
        CreateJobRequest createJobRequest = new CreateJobRequest();
        createJobRequest.setCompanyId(1L);

        when(companyRepository.findById(createJobRequest.getCompanyId()))
                .thenReturn(Optional.empty());

        CompanyNotFoundException ex = assertThrows(
                CompanyNotFoundException.class,
                () -> jobService.createJob(createJobRequest)
        );

        verify(companyRepository).findById(createJobRequest.getCompanyId());
    }

    @Test
    void shouldCreateJobIfCompanyExists() {
        CreateJobRequest createJobRequest = new CreateJobRequest();
        createJobRequest.setCompanyId(1L);

        Company company = new Company();
        when(companyRepository.findById(createJobRequest.getCompanyId()))
                .thenReturn(Optional.of(company));

        Job job = new Job();
        when(jobMapper.toEntity(createJobRequest, company))
                .thenReturn(job);

        when(jobRepository.save(job))
                .thenReturn(job);

        JobResponse jobResponseExpected = new JobResponse();
        when(jobMapper.toResponse(job))
                .thenReturn(jobResponseExpected);

        assertEquals(jobResponseExpected, jobService.createJob(createJobRequest));
        verify(companyRepository).findById(createJobRequest.getCompanyId());
        verify(jobMapper).toEntity(createJobRequest, company);
        verify(jobRepository).save(job);
        verify(jobMapper).toResponse(job);
    }

    @Test
    void shouldThrowExceptionIfJobByIdNotFound() {
        Long jobId = 1L;
        when(jobRepository.findById(jobId))
                .thenReturn(Optional.empty());

        JobNotFoundException ex = assertThrows(
                JobNotFoundException.class,
                () -> jobService.getJobById(jobId)
        );

        verify(jobRepository).findById(jobId);
    }

    @Test
    void shouldGetJobById() {
        Long jobId = 1L;
        Job job = new Job();
        when(jobRepository.findById(jobId))
                .thenReturn(Optional.of(job));

        JobResponse expectedJobResponse = new JobResponse();

        when(jobMapper.toResponse(job))
                .thenReturn(expectedJobResponse);

        assertEquals(expectedJobResponse, jobService.getJobById(jobId));
        verify(jobRepository).findById(jobId);
        verify(jobMapper).toResponse(job);
    }

    @Test
    void shouldGetAllJobs() {
        Job job1 = new Job();
        Job job2 = new Job();

        when(jobRepository.findAll())
                .thenReturn(List.of(job1, job2));

        JobResponse jobResponse1 = new JobResponse();
        JobResponse jobResponse2 = new JobResponse();

        when(jobMapper.toResponse(job1))
                .thenReturn(jobResponse1);

        when(jobMapper.toResponse(job2))
                .thenReturn(jobResponse2);

        List<JobResponse> jobResponseList = List.of(jobResponse1, jobResponse2);

        assertEquals(
                jobResponseList,
                jobService.getAllJobs()
        );

        verify(jobRepository).findAll();
        verify(jobMapper, times(2)).toResponse(any(Job.class));
    }

    @Test
    void shouldReturnEmptyListIfNoCompaniesFound() {
        when(jobRepository.findAll())
                .thenReturn(List.of());

        List<JobResponse> expected = new ArrayList<>();

        assertEquals(
                expected,
                jobService.getAllJobs()
        );

        verify(jobRepository).findAll();
    }

    @Test
    void shouldUpdateJob() {
        Long jobId = 1L;
        UpdateJobRequest updateJobRequest = new UpdateJobRequest();
        updateJobRequest.setCompanyId(1L);

        Job job = new Job();
        when(jobRepository.findById(jobId))
                .thenReturn(Optional.of(job));

        Company company = new Company();
        when(companyRepository.findById(updateJobRequest.getCompanyId()))
                .thenReturn(Optional.of(company));

        JobResponse expectedJobResponse = new JobResponse();

        when(jobMapper.toResponse(job))
                .thenReturn(expectedJobResponse);

        assertEquals(expectedJobResponse, jobService.updateJob(jobId, updateJobRequest));
        verify(jobRepository).findById(jobId);
        verify(companyRepository).findById(updateJobRequest.getCompanyId());
        verify(jobMapper).toResponse(job);

    }

    @Test
    void shouldThrowExceptionIfJobIdDoesNotExistWhenDeletingJob() {
        Long jobId = 19L;
        when(jobRepository.findById(jobId))
                .thenReturn(Optional.empty());

        JobNotFoundException ex = assertThrows(
                JobNotFoundException.class,
                () -> jobService.deleteJob(jobId)
        );

        assertEquals("Job with id " + jobId + " does not exist", ex.getMessage());
        verify(jobRepository).findById(jobId);
    }

    @Test
    void shouldDeleteCompanyIfExists() {
        Long jobId = 1L;
        Job job = new Job();

        when(jobRepository.findById(jobId))
                .thenReturn(Optional.of(job));

        jobService.deleteJob(jobId);

        verify(jobRepository).delete(job);
    }
}
