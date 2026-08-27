package np.sumit.job_application_tracker_api.service;

import jakarta.validation.Valid;
import np.sumit.job_application_tracker_api.dto.request.AddJobRequest;
import np.sumit.job_application_tracker_api.dto.request.CreateCompanyRequest;
import np.sumit.job_application_tracker_api.dto.request.CreateJobRequest;
import np.sumit.job_application_tracker_api.dto.request.UpdateCompanyRequest;
import np.sumit.job_application_tracker_api.dto.response.CompanyDetailsResponse;
import np.sumit.job_application_tracker_api.dto.response.CompanyResponse;
import np.sumit.job_application_tracker_api.dto.response.JobResponse;
import np.sumit.job_application_tracker_api.entity.Company;
import np.sumit.job_application_tracker_api.entity.Job;
import np.sumit.job_application_tracker_api.exception.CompanyNotFoundException;
import np.sumit.job_application_tracker_api.exception.CompanyNameAlreadyExistsException;
import np.sumit.job_application_tracker_api.mapper.CompanyMapper;
import np.sumit.job_application_tracker_api.mapper.JobMapper;
import np.sumit.job_application_tracker_api.repository.CompanyRepository;
import np.sumit.job_application_tracker_api.repository.JobRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CompanyService {

    private final CompanyRepository companyRepository;
    private final CompanyMapper companyMapper;
    private final JobMapper jobMapper;
    private final JobRepository jobRepository;

    public CompanyService(
            CompanyRepository companyRepository,
            CompanyMapper companyMapper,
            JobMapper jobMapper,
            JobRepository jobRepository) {
        this.companyRepository = companyRepository;
        this.companyMapper = companyMapper;
        this.jobMapper = jobMapper;
        this.jobRepository = jobRepository;
    }

    @Transactional
    public CompanyResponse createCompany(CreateCompanyRequest req) {
        if(companyRepository.existsByName(req.getName())){
            throw new CompanyNameAlreadyExistsException(
                    "Company with name " + req.getName() + " already exists"
            );
        }

        Company company = companyMapper.toEntity(req);

        companyRepository.save(company);

        return companyMapper.toResponse(company);
    }

    public CompanyDetailsResponse getCompanyById(Long id) {
        Company company = companyRepository.findById(id)
                .orElseThrow(
                        () -> new CompanyNotFoundException(
                                "Company with id " + id + " does not exist"
                        )
                );
        return companyMapper.toDetailsResponse(company);
    }

    public List<CompanyDetailsResponse> getAllCompanies() {
        List<Company> companies = companyRepository.findAll();
        return companies.stream().map(companyMapper::toDetailsResponse).toList();
    }

    @Transactional
    public CompanyResponse updateCompany(Long id, UpdateCompanyRequest req) {
        Company company = companyRepository.findById(id)
                .orElseThrow(
                        () -> new CompanyNotFoundException(
                                "Company with id " + id + " does not exist"
                        )
                );

        if(company.getName().equals(req.getName())) {
            throw new CompanyNameAlreadyExistsException(
                    "Company with name " + req.getName() + " already exists"
            );
        }

        company.setName(req.getName());
        return companyMapper.toResponse(company);
    }

    @Transactional
    public void deleteCompany(Long id) {
        Company company = companyRepository.findById(id)
                .orElseThrow(
                        () -> new CompanyNotFoundException(
                                "Company with id " + id + " does not exist"
                        )
                );

        companyRepository.delete(company);
    }

    public List<JobResponse> addJobs(Long id, List<AddJobRequest> jobRequest) {
        Company company = companyRepository.findById(id)
                .orElseThrow(
                        () -> new CompanyNotFoundException(
                                "Company with id " + id + " does not exist"
                        )
                );

        List<Job> jobs = jobRequest.stream().map(
                (request) -> jobMapper.toEntity(request, company)
        ).toList();

        jobRepository.saveAll(jobs);

        return jobs.stream().map(jobMapper::toResponse).toList();
    }
}
