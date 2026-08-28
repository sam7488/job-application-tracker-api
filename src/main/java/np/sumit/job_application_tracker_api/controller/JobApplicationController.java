package np.sumit.job_application_tracker_api.controller;

import jakarta.validation.Valid;
import np.sumit.job_application_tracker_api.dto.request.CreateJobApplicationRequest;
import np.sumit.job_application_tracker_api.dto.request.JobApplicationFilter;
import np.sumit.job_application_tracker_api.dto.request.UpdateJobApplicationRequest;
import np.sumit.job_application_tracker_api.dto.response.*;
import np.sumit.job_application_tracker_api.service.JobApplicationService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/applications")
public class JobApplicationController {
    private final JobApplicationService jobApplicationService;

    public JobApplicationController(JobApplicationService jobApplicationService) {
        this.jobApplicationService = jobApplicationService;
    }

    @PostMapping
    public ResponseEntity<JobApplicationResponse> addJobApplication(
            @Valid @RequestBody CreateJobApplicationRequest request
    ) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(jobApplicationService.createJobApplication(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<JobApplicationResponse> getJobApplicationById(@PathVariable Long id){
        JobApplicationResponse response = jobApplicationService.getJobApplicationById(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<Page<JobApplicationResponse>> getJobApplications(
            JobApplicationFilter filter,
            Pageable pageable
            ) {
        Page<JobApplicationResponse> response =
                jobApplicationService.getJobApplications(filter, pageable);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/statistics")
    public ResponseEntity<JobApplicationStatisticsResponse> getStatistics() {

        return ResponseEntity
                .ok(jobApplicationService.getStatistics());
    }

    @GetMapping("/statistics/total")
    public ResponseEntity<Long> getTotalApplications() {

        return ResponseEntity
                .ok(jobApplicationService.getTotalApplication());
    }

    @GetMapping("/statistics/status")
    public ResponseEntity<List<StatusCountResponse>> getApplicationCountsByStatus() {

        return ResponseEntity
                .ok(jobApplicationService.getApplicationCountsByStatus());
    }

    @GetMapping("/statistics/company")
    public ResponseEntity<List<CompanyCountResponse>> getApplicationCountsByCompany() {

        return ResponseEntity
                .ok(jobApplicationService.getApplicationCountsByCompany());
    }

    @GetMapping("/statistics/work-mode")
    public ResponseEntity<List<WorkModeCountResponse>> getApplicationCountsByWorkMode() {

        return ResponseEntity
                .ok(jobApplicationService.getApplicationCountsByWorkMode());
    }

    @GetMapping("/statistics/employment-type")
    public ResponseEntity<List<EmploymentTypeCountResponse>> getApplicationCountsByEmploymentType() {

        return ResponseEntity
                .ok(jobApplicationService.getApplicationCountsByEmploymentType());
    }

    @GetMapping("/statistics/success-rate")
    public ResponseEntity<String> getSuccessRateApplications() {

        return ResponseEntity
                .ok(jobApplicationService.getSuccessRateApplications());
    }

    @PutMapping
    public ResponseEntity<JobApplicationResponse> updateJobApplication(
            @RequestParam Long id, @RequestBody UpdateJobApplicationRequest req) {
        JobApplicationResponse response = jobApplicationService.updateJobApplication(id, req);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping
    public ResponseEntity<Boolean> deleteJobApplicationById(@RequestParam Long id) {
        jobApplicationService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
