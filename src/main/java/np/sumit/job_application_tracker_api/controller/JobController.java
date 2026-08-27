package np.sumit.job_application_tracker_api.controller;

import jakarta.validation.Valid;
import np.sumit.job_application_tracker_api.dto.request.CreateJobRequest;
import np.sumit.job_application_tracker_api.dto.request.UpdateJobRequest;
import np.sumit.job_application_tracker_api.dto.response.JobResponse;
import np.sumit.job_application_tracker_api.service.JobService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jobs")
public class JobController {

    private final JobService jobService;

    public JobController(JobService jobService) {
        this.jobService = jobService;
    }

    @PostMapping
    public ResponseEntity<JobResponse> createJob(
            @Valid @RequestBody CreateJobRequest createJobRequest
    ) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(jobService.createJob(createJobRequest));
    }

    @GetMapping("/{id}")
    public ResponseEntity<JobResponse> getJobById(@PathVariable Long id) {
        return ResponseEntity.ok(jobService.getJobById(id));
    }

    @GetMapping
    public ResponseEntity<List<JobResponse>> getAllCompanies() {
        return ResponseEntity.ok(jobService.getAllJobs());
    }

    @PutMapping
    public ResponseEntity<JobResponse> updateJob(
            @RequestParam Long id,
            @Valid @RequestBody UpdateJobRequest updateJobRequest
    ) {
        return ResponseEntity.ok(jobService.updateJob(id, updateJobRequest));
    }

    @DeleteMapping
    public ResponseEntity<HttpStatus> deleteJob(
            @RequestParam Long id
    ) {
        jobService.deleteJob(id);
        return ResponseEntity.noContent().build();
    }
}
