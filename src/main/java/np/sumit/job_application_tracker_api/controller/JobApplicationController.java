package np.sumit.job_application_tracker_api.controller;

import jakarta.validation.Valid;
import np.sumit.job_application_tracker_api.dto.request.CreateJobApplicationRequest;
import np.sumit.job_application_tracker_api.dto.request.JobApplicationFilter;
import np.sumit.job_application_tracker_api.dto.request.UpdateJobApplicationRequest;
import np.sumit.job_application_tracker_api.dto.response.JobApplicationResponse;
import np.sumit.job_application_tracker_api.entity.ApplicationStatus;
import np.sumit.job_application_tracker_api.entity.EmploymentType;
import np.sumit.job_application_tracker_api.entity.WorkMode;
import np.sumit.job_application_tracker_api.service.JobApplicationService;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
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
    public ResponseEntity<List<JobApplicationResponse>> getJobApplications(
            JobApplicationFilter filter,
            Pageable pageable
            ) {
        List<JobApplicationResponse> response =
                jobApplicationService.getJobApplications(filter, pageable);
        return ResponseEntity.ok(response);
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
