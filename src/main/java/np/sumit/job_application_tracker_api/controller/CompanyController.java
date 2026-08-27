package np.sumit.job_application_tracker_api.controller;

import jakarta.validation.Valid;
import np.sumit.job_application_tracker_api.dto.request.AddJobRequest;
import np.sumit.job_application_tracker_api.dto.request.CreateCompanyRequest;
import np.sumit.job_application_tracker_api.dto.request.UpdateCompanyRequest;
import np.sumit.job_application_tracker_api.dto.response.CompanyDetailsResponse;
import np.sumit.job_application_tracker_api.dto.response.CompanyResponse;
import np.sumit.job_application_tracker_api.dto.response.JobResponse;
import np.sumit.job_application_tracker_api.service.CompanyService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/companies")
public class CompanyController {

    private final CompanyService companyService;
    public CompanyController(CompanyService companyService) {
        this.companyService = companyService;
    }

    @PostMapping
    public ResponseEntity<CompanyResponse> createCompany(
            @Valid @RequestBody CreateCompanyRequest createCompanyRequest
            ) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(companyService.createCompany(createCompanyRequest));
    }

    @PostMapping("/{id}/jobs")
    public ResponseEntity<List<JobResponse>> addJobs(
            @PathVariable Long id,
            @Valid @RequestBody List<AddJobRequest> jobRequests
    ) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(companyService.addJobs(id, jobRequests));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CompanyDetailsResponse> getCompanyById(@PathVariable Long id) {
        return ResponseEntity.ok(companyService.getCompanyById(id));
    }

    @GetMapping
    public ResponseEntity<List<CompanyDetailsResponse>> getAllCompanies() {
        return ResponseEntity.ok(companyService.getAllCompanies());
    }

    @PutMapping
    public ResponseEntity<CompanyResponse> updateCompany(
            @RequestParam Long id,
            @Valid @RequestBody UpdateCompanyRequest updateCompanyRequest
    ) {
        return ResponseEntity.ok(companyService.updateCompany(id, updateCompanyRequest));
    }

    @DeleteMapping
    public ResponseEntity<HttpStatus> deleteCompany(
            @RequestParam Long id
    ) {
        companyService.deleteCompany(id);
        return ResponseEntity.noContent().build();
    }
}
