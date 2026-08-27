package np.sumit.job_application_tracker_api.mapper;

import np.sumit.job_application_tracker_api.dto.request.CreateCompanyRequest;
import np.sumit.job_application_tracker_api.dto.response.CompanyDetailsResponse;
import np.sumit.job_application_tracker_api.dto.response.CompanyResponse;
import np.sumit.job_application_tracker_api.entity.Company;
import org.springframework.stereotype.Component;


@Component
public class CompanyMapper {
    private final JobMapper jobMapper;

    public CompanyMapper(JobMapper jobMapper) {
        this.jobMapper = jobMapper;
    }

    public Company toEntity(CreateCompanyRequest createCompanyRequest) {
        Company company = new Company();
        company.setName(createCompanyRequest.getName());

        return company;
    }

    public CompanyResponse toResponse(Company company) {
        CompanyResponse companyResponse = new CompanyResponse();
        companyResponse.setId(company.getId());
        companyResponse.setName(company.getName());
        return companyResponse;
    }



    public CompanyDetailsResponse toDetailsResponse(Company company) {
        CompanyDetailsResponse companyDetailsResponse = new CompanyDetailsResponse();

        companyDetailsResponse.setId(company.getId());
        companyDetailsResponse.setName(company.getName());
        companyDetailsResponse.setJobs(
                company.getJobs().stream().map(
                        jobMapper::toSummaryResponse
                ).toList()
        );

        return companyDetailsResponse;
    }
}
