package np.sumit.job_application_tracker_api.service;

import np.sumit.job_application_tracker_api.dto.request.AddJobRequest;
import np.sumit.job_application_tracker_api.dto.request.CreateCompanyRequest;
import np.sumit.job_application_tracker_api.dto.request.UpdateCompanyRequest;
import np.sumit.job_application_tracker_api.dto.response.CompanyDetailsResponse;
import np.sumit.job_application_tracker_api.dto.response.CompanyResponse;
import np.sumit.job_application_tracker_api.dto.response.JobResponse;
import np.sumit.job_application_tracker_api.entity.Company;
import np.sumit.job_application_tracker_api.entity.Job;
import np.sumit.job_application_tracker_api.exception.CompanyNameAlreadyExistsException;
import np.sumit.job_application_tracker_api.exception.CompanyNotFoundException;
import np.sumit.job_application_tracker_api.mapper.CompanyMapper;
import np.sumit.job_application_tracker_api.mapper.JobMapper;
import np.sumit.job_application_tracker_api.repository.CompanyRepository;
import np.sumit.job_application_tracker_api.repository.JobRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CompanyServiceTest {
    @Mock
    private CompanyRepository companyRepository;

    @Mock
    private CompanyMapper companyMapper;

    @Mock
    private JobMapper jobMapper;

    @Mock
    private JobRepository jobRepository;

    @InjectMocks
    private CompanyService companyService;

    @Test
    void shouldThrowExceptionIfCompanyNameAlreadyExists() {
        CreateCompanyRequest companyRequest = new CreateCompanyRequest("oldCompanyName");
        when(companyRepository.existsByName(companyRequest.getName()))
                .thenReturn(true);
        CompanyNameAlreadyExistsException ex = assertThrows(
                CompanyNameAlreadyExistsException.class,
                () -> companyService.createCompany(companyRequest)
        );

        assertEquals("Company with name " + companyRequest.getName() + " already exists", ex.getMessage());

        verify(companyRepository).existsByName(companyRequest.getName());
    }

    @Test
    void shouldCreateCompanyWithUniqueName() {
        CreateCompanyRequest companyRequest = new CreateCompanyRequest();
        when(companyRepository.existsByName(companyRequest.getName()))
                .thenReturn(false);

        Company company = new Company();

        when(companyMapper.toEntity(companyRequest))
                .thenReturn(company);

        when(companyRepository.save(company))
                .thenReturn(company);

        CompanyResponse expectedResponse = new CompanyResponse();

        when(companyMapper.toResponse(company))
                .thenReturn(expectedResponse);

        CompanyResponse actual = companyService.createCompany(companyRequest);

        assertEquals(expectedResponse, actual);

        verify(companyRepository).existsByName(companyRequest.getName());
        verify(companyMapper).toEntity(companyRequest);
        verify(companyRepository).save(company);
        verify(companyMapper).toResponse(company);
    }

    @Test
    void shouldThrowExceptionIfCompanyNotFound() {
        Long companyId = 1L;

        when(companyRepository.findById(companyId))
                .thenReturn(Optional.empty());

        CompanyNotFoundException ex = assertThrows(
                CompanyNotFoundException.class,
                () -> companyService.getCompanyById(companyId)
        );

        assertEquals("Company with id " + companyId + " does not exist", ex.getMessage());

        verify(companyRepository).findById(companyId);
    }

    @Test
    void shouldGetCompanyById() {
        Long companyId = 1L;
        Company company = new Company();

        when(companyRepository.findById(companyId))
                .thenReturn(Optional.of(company));

        CompanyDetailsResponse expectedResponse = new CompanyDetailsResponse();

        when(companyMapper.toDetailsResponse(company))
                .thenReturn(expectedResponse);

        assertEquals(expectedResponse, companyService.getCompanyById(companyId));

        verify(companyRepository).findById(companyId);
        verify(companyMapper).toDetailsResponse(company);
    }

    @Test
    void shouldGetAllCompanies() {
        Company company1 = new Company();
        Company company2 = new Company();

        when(companyRepository.findAll())
                .thenReturn(List.of(company1, company2));

        CompanyDetailsResponse companyDetailsResponse1 = new CompanyDetailsResponse();
        CompanyDetailsResponse companyDetailsResponse2 = new CompanyDetailsResponse();

        when(companyMapper.toDetailsResponse(company1))
                .thenReturn(companyDetailsResponse1);

        when(companyMapper.toDetailsResponse(company2))
                .thenReturn(companyDetailsResponse2);

        List<CompanyDetailsResponse> companyDetailsResponseList = List.of(companyDetailsResponse1, companyDetailsResponse2);

        assertEquals(
                companyDetailsResponseList,
                companyService.getAllCompanies()
        );

        verify(companyRepository).findAll();
        verify(companyMapper, times(2)).toDetailsResponse(any(Company.class));
    }

    @Test
    void shouldReturnEmptyListIfNoCompaniesFound() {
        when(companyRepository.findAll())
                .thenReturn(List.of());

        List<CompanyDetailsResponse> expected = new ArrayList<>();

        assertEquals(
                expected,
                companyService.getAllCompanies()
        );

        verify(companyRepository).findAll();
        verifyNoInteractions(companyMapper);
    }

    @Test
    void shouldThrowExceptionIfCompanyNameAlreadyExistsWhenUpdatingCompany() {
        String companyName = "Company Name";
        when(companyRepository.existsByName(companyName))
                .thenReturn(true);

        CompanyNameAlreadyExistsException ex = assertThrows(
                CompanyNameAlreadyExistsException.class,
                () -> companyService.updateCompany(1L, new UpdateCompanyRequest(companyName))
        );

        assertEquals("Company with name " + companyName + " already exists", ex.getMessage());

        verify(companyRepository).existsByName(companyName);
    }

    @Test
    void shouldThrowExceptionIfCompanyIdNotFoundWhenUpdatingCompany() {
        Long companyId = 19L;
        UpdateCompanyRequest updateCompanyRequest = new UpdateCompanyRequest("newCompanyName");

        when(companyRepository.existsByName(updateCompanyRequest.getName()))
                .thenReturn(false);

        when(companyRepository.findById(companyId))
                .thenReturn(Optional.empty());

        CompanyNotFoundException ex = assertThrows(
                CompanyNotFoundException.class,
                () -> companyService.updateCompany(companyId, updateCompanyRequest)
        );

        assertEquals("Company with id " + companyId + " does not exist", ex.getMessage());

        verify(companyRepository).existsByName(updateCompanyRequest.getName());
        verify(companyRepository).findById(companyId);
    }

    @Test
    void shouldUpdateCompanyIfNameIsUnique() {
        Long companyId = 1L;
        UpdateCompanyRequest updateCompanyRequest = new UpdateCompanyRequest("newCompanyName");

        when(companyRepository.existsByName(updateCompanyRequest.getName()))
                .thenReturn(false);

        Company company = new Company();

        when(companyRepository.findById(companyId))
                .thenReturn(Optional.of(company));

        CompanyResponse expectedResponse = new CompanyResponse();

        when(companyMapper.toResponse(company))
                .thenReturn(expectedResponse);

        assertEquals(expectedResponse, companyService.updateCompany(companyId, updateCompanyRequest));
        verify(companyRepository).existsByName(updateCompanyRequest.getName());
        verify(companyRepository).findById(companyId);
        verify(companyMapper).toResponse(company);
    }

    @Test
    void shouldThrowExceptionIfCompanyIdDoesNotExistWhenDeletingCompany() {
        Long companyId = 19L;
        when(companyRepository.findById(companyId))
                .thenReturn(Optional.empty());

        CompanyNotFoundException ex = assertThrows(
                CompanyNotFoundException.class,
                () -> companyService.deleteCompany(companyId)
        );

        assertEquals("Company with id " + companyId + " does not exist", ex.getMessage());
        verify(companyRepository).findById(companyId);
    }

    @Test
    void shouldDeleteCompanyIfExists() {
        Long companyId = 1L;
        Company company = new Company();

        when(companyRepository.findById(companyId))
                .thenReturn(Optional.of(company));

        companyService.deleteCompany(companyId);

        verify(companyRepository).delete(company);
    }

    @Test
    void shouldThrowExceptionIfCompanyIdNotFoundWhenAddingJobs() {
        Long companyId = 1L;
        when(companyRepository.findById(companyId))
                .thenReturn(Optional.empty());

        List<AddJobRequest> jobRequest = new ArrayList<>();

        CompanyNotFoundException ex = assertThrows(
                CompanyNotFoundException.class,
                () -> companyService.addJobs(companyId,  jobRequest)
        );

        assertEquals("Company with id " + companyId + " does not exist", ex.getMessage());
        verify(companyRepository).findById(companyId);
    }

    @Test
    void shouldAddJobsToCompany() {
        Long companyId = 1L;
        Company company = new Company();

        when(companyRepository.findById(companyId))
                .thenReturn(Optional.of(company));

        AddJobRequest addJobRequest1 = new AddJobRequest();
        AddJobRequest addJobRequest2 = new AddJobRequest();

        List<AddJobRequest> jobRequest = List.of(addJobRequest1, addJobRequest2);

        Job job1 = new Job();
        Job job2 = new Job();

        when(jobMapper.toEntity(addJobRequest1, company))
                .thenReturn(job1);

        when(jobMapper.toEntity(addJobRequest2, company))
                .thenReturn(job2);

        List<Job> jobs =  List.of(job1, job2);

        when(jobRepository.saveAll(jobs))
                .thenReturn(jobs);

        JobResponse jobResponse1 = new JobResponse();
        JobResponse jobResponse2 = new JobResponse();

        when(jobMapper.toResponse(job1))
                .thenReturn(jobResponse1);

        when(jobMapper.toResponse(job2))
                .thenReturn(jobResponse2);

        List<JobResponse> jobResponses = List.of(jobResponse1, jobResponse2);

        assertEquals(
                jobResponses,
                companyService.addJobs(companyId, jobRequest)
        );

        verify(companyRepository).findById(companyId);
        verify(jobMapper).toEntity(addJobRequest1, company);
        verify(jobMapper).toEntity(addJobRequest2, company);
        verify(jobRepository).saveAll(jobs);
        verify(jobMapper).toResponse(job1);
        verify(jobMapper).toResponse(job2);
    }
}

