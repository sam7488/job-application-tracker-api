package np.sumit.job_application_tracker_api.controller;

import np.sumit.job_application_tracker_api.dto.request.CreateJobRequest;
import np.sumit.job_application_tracker_api.dto.request.UpdateJobRequest;
import np.sumit.job_application_tracker_api.dto.response.JobResponse;
import np.sumit.job_application_tracker_api.entity.EmploymentType;
import np.sumit.job_application_tracker_api.entity.WorkMode;
import np.sumit.job_application_tracker_api.security.SecurityConfig;
import np.sumit.job_application_tracker_api.service.CustomUserDetailsService;
import np.sumit.job_application_tracker_api.service.JobService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import java.math.BigDecimal;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(JobController.class)
@Import(SecurityConfig.class)
public class JobControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    ObjectMapper objectMapper;

    @MockitoBean
    private JobService jobService;

    @MockitoBean
    private CustomUserDetailsService customUserDetailsService;

    @Test
    @WithMockUser(username = "user", roles = "USER")
    void shouldRejectInvalidCreateJobRequest() throws Exception {
        CreateJobRequest request = new CreateJobRequest(
                "",
                "",
                new BigDecimal("-100"),
                null,
                null,
                1L
        );

        mockMvc.perform(
                        post("/api/jobs")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(request))
                )
                .andExpect(status().isBadRequest());

        verifyNoInteractions(jobService);
    }


    @Test
    @WithMockUser(username = "user", roles = "USER")
    void shouldCreateJob() throws Exception {
        CreateJobRequest request = new CreateJobRequest(
                "Java Developer",
                "Kathmandu",
                new BigDecimal("80000"),
                EmploymentType.FULL_TIME,
                WorkMode.HYBRID,
                1L
        );

        JobResponse response = new JobResponse(
                1L,
                "Java Developer",
                "Kathmandu",
                new BigDecimal("80000"),
                EmploymentType.FULL_TIME,
                WorkMode.HYBRID,
                "Test Company"
        );

        when(jobService.createJob(any(CreateJobRequest.class)))
                .thenReturn(response);

        mockMvc.perform(
                        post("/api/jobs")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(request))
                )
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.title").value("Java Developer"))
                .andExpect(jsonPath("$.location").value("Kathmandu"))
                .andExpect(jsonPath("$.salary").value(80000))
                .andExpect(jsonPath("$.employmentType").value("FULL_TIME"))
                .andExpect(jsonPath("$.workMode").value("HYBRID"))
                .andExpect(jsonPath("$.companyName").value("Test Company"));

        verify(jobService).createJob(any(CreateJobRequest.class));
    }

    @Test
    @WithMockUser(username = "user", roles = "USER")
    void shouldGetJobById() throws Exception {
        JobResponse response = new JobResponse(
                1L,
                "Java Developer",
                "Kathmandu",
                new BigDecimal("80000"),
                EmploymentType.FULL_TIME,
                WorkMode.HYBRID,
                "Test Company"
        );

        when(jobService.getJobById(1L))
                .thenReturn(response);

        mockMvc.perform(
                        get("/api/jobs/1")
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.title").value("Java Developer"))
                .andExpect(jsonPath("$.companyName").value("Test Company"));

        verify(jobService).getJobById(1L);
    }

    @Test
    @WithMockUser(username = "user", roles = "USER")
    void shouldGetAllJobs() throws Exception {
        JobResponse response1 = new JobResponse(
                1L,
                "Java Developer",
                "Kathmandu",
                new BigDecimal("80000"),
                EmploymentType.FULL_TIME,
                WorkMode.HYBRID,
                "Company One"
        );

        JobResponse response2 = new JobResponse(
                2L,
                "Backend Developer",
                "Pokhara",
                new BigDecimal("70000"),
                EmploymentType.FULL_TIME,
                WorkMode.REMOTE,
                "Company Two"
        );

        when(jobService.getAllJobs())
                .thenReturn(List.of(response1, response2));

        mockMvc.perform(
                        get("/api/jobs")
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.size()").value(2))
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].title").value("Java Developer"))
                .andExpect(jsonPath("$[1].id").value(2))
                .andExpect(jsonPath("$[1].title").value("Backend Developer"));

        verify(jobService).getAllJobs();
    }

    @Test
    @WithMockUser(username = "user", roles = "USER")
    void shouldUpdateJob() throws Exception {
        UpdateJobRequest request = new UpdateJobRequest(
                "Senior Java Developer",
                "Kathmandu",
                new BigDecimal("100000"),
                EmploymentType.FULL_TIME,
                WorkMode.REMOTE,
                1L
        );

        JobResponse response = new JobResponse(
                1L,
                "Senior Java Developer",
                "Kathmandu",
                new BigDecimal("100000"),
                EmploymentType.FULL_TIME,
                WorkMode.REMOTE,
                "Test Company"
        );

        when(jobService.updateJob(eq(1L), any(UpdateJobRequest.class)))
                .thenReturn(response);

        mockMvc.perform(
                        put("/api/jobs")
                                .param("id", "1")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(request))
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.title").value("Senior Java Developer"))
                .andExpect(jsonPath("$.salary").value(100000))
                .andExpect(jsonPath("$.workMode").value("REMOTE"));
//                        .andExpect(jsonPath("$.comp").value("FULL_TIME"))

        verify(jobService).updateJob(eq(1L), any(UpdateJobRequest.class));
    }

    @Test
    @WithMockUser(username = "user", roles = "USER")
    void shouldDeleteJob() throws Exception {
        doNothing().when(jobService).deleteJob(1L);

        mockMvc.perform(
                        delete("/api/jobs")
                                .param("id", "1")
                )
                .andExpect(status().isNoContent());

        verify(jobService).deleteJob(1L);
    }
}
