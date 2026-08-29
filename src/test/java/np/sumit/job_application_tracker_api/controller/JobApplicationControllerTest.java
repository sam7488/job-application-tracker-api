package np.sumit.job_application_tracker_api.controller;

import np.sumit.job_application_tracker_api.dto.request.CreateJobApplicationRequest;
import np.sumit.job_application_tracker_api.dto.request.JobApplicationFilter;
import np.sumit.job_application_tracker_api.dto.request.UpdateJobApplicationRequest;
import np.sumit.job_application_tracker_api.dto.response.*;
import np.sumit.job_application_tracker_api.entity.ApplicationStatus;
import np.sumit.job_application_tracker_api.entity.EmploymentType;
import np.sumit.job_application_tracker_api.entity.WorkMode;
import np.sumit.job_application_tracker_api.security.SecurityConfig;
import np.sumit.job_application_tracker_api.service.CustomUserDetailsService;
import np.sumit.job_application_tracker_api.service.JobApplicationService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;

@WebMvcTest(JobApplicationController.class)
@Import(SecurityConfig.class)
public class JobApplicationControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private JobApplicationService jobApplicationService;

    @MockitoBean
    private CustomUserDetailsService customUserDetailsService;

    @Test
    @WithMockUser(username = "testuser", roles = "USER")
    void shouldRejectInvalidJobApplicationRequest() throws Exception {
        CreateJobApplicationRequest request = new CreateJobApplicationRequest();

        request.setApplicationDate(LocalDate.now().plusDays(1)); // future
        request.setApplicationStatus(null);                     // invalid
        request.setNotes("Some notes");
        request.setJobId(null);                                  // invalid

        mockMvc.perform(
                        post("/api/applications")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(request))
                )
                .andExpect(status().isBadRequest());

        verifyNoInteractions(jobApplicationService);
    }

    @Test
    @WithMockUser(username = "testuser", roles = "USER")
    void shouldCreateJobApplication() throws Exception {
        CreateJobApplicationRequest request = new CreateJobApplicationRequest();
        request.setApplicationDate(LocalDate.now());
        request.setApplicationStatus(ApplicationStatus.APPLIED);
        request.setNotes("Applied through company website");
        request.setJobId(1L);

        JobResponse jobResponse = new JobResponse(
                1L,
                "Java Developer",
                "Kathmandu",
                new BigDecimal("80000"),
                EmploymentType.FULL_TIME,
                WorkMode.REMOTE,
                "Test Company"
        );

        JobApplicationResponse response = new JobApplicationResponse();
        response.setId(1L);
        response.setApplicationDate(LocalDate.now());
        response.setStatus(ApplicationStatus.APPLIED);
        response.setNotes("Applied through company website");
        response.setJob(jobResponse);

        when(jobApplicationService.createJobApplication(
                any(CreateJobApplicationRequest.class)
        )).thenReturn(response);

        mockMvc.perform(
                        post("/api/applications")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(request))
                )
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.applicationDate").value(LocalDate.now().toString()))
                .andExpect(jsonPath("$.status").value("APPLIED"))
                .andExpect(jsonPath("$.notes").value("Applied through company website"))
                .andExpect(jsonPath("$.job.id").value(1))
                .andExpect(jsonPath("$.job.title").value("Java Developer"));

        verify(jobApplicationService)
                .createJobApplication(any(CreateJobApplicationRequest.class));
    }

    @Test
    @WithMockUser(username = "testuser", roles = "USER")
    void shouldGetJobApplicationById() throws Exception {
        JobResponse jobResponse = new JobResponse(
                1L,
                "Java Developer",
                "Kathmandu",
                new BigDecimal("80000"),
                EmploymentType.FULL_TIME,
                WorkMode.REMOTE,
                "Test Company"
        );

        JobApplicationResponse response = new JobApplicationResponse();
        response.setId(1L);
        response.setApplicationDate(LocalDate.now());
        response.setStatus(ApplicationStatus.APPLIED);
        response.setNotes("Applied through website");
        response.setJob(jobResponse);

        when(jobApplicationService.getJobApplicationById(1L))
                .thenReturn(response);

        mockMvc.perform(
                        get("/api/applications/1")
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.applicationDate")
                        .value(LocalDate.now().toString()))
                .andExpect(jsonPath("$.status").value("APPLIED"))
                .andExpect(jsonPath("$.notes").value("Applied through website"))
                .andExpect(jsonPath("$.job.id").value(1))
                .andExpect(jsonPath("$.job.title").value("Java Developer"));

        verify(jobApplicationService).getJobApplicationById(1L);
    }

    @Test
    @WithMockUser(username = "testuser", roles = "USER")
    void shouldGetJobApplications() throws Exception {
        JobApplicationResponse response1 = new JobApplicationResponse();
        response1.setId(1L);
        response1.setApplicationDate(LocalDate.now());
        response1.setStatus(ApplicationStatus.APPLIED);

        JobApplicationResponse response2 = new JobApplicationResponse();
        response2.setId(2L);
        response2.setApplicationDate(LocalDate.now());
        response2.setStatus(ApplicationStatus.INTERVIEW);

        Page<JobApplicationResponse> page =
                new PageImpl<>(List.of(response1, response2));

        when(jobApplicationService.getJobApplications(
                any(JobApplicationFilter.class),
                any(Pageable.class)
        )).thenReturn(page);

        mockMvc.perform(
                        get("/api/applications")
                                .param("page", "0")
                                .param("size", "10")
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isArray())
                .andExpect(jsonPath("$.content.length()").value(2))
                .andExpect(jsonPath("$.content[0].id").value(1))
                .andExpect(jsonPath("$.content[0].status").value("APPLIED"))
                .andExpect(jsonPath("$.content[1].id").value(2))
                .andExpect(jsonPath("$.content[1].status").value("INTERVIEW"));

        verify(jobApplicationService).getJobApplications(
                any(JobApplicationFilter.class),
                any(Pageable.class)
        );
    }

    @Test
    @WithMockUser(username = "testuser", roles = "USER")
    void shouldGetTotalApplications() throws Exception {
        when(jobApplicationService.getTotalApplication())
                .thenReturn(8L);

        mockMvc.perform(get("/api/applications/statistics/total"))
                .andExpect(status().isOk())
                .andExpect(content().string("8"));

        verify(jobApplicationService).getTotalApplication();
    }

    @Test
    @WithMockUser(username = "testuser", roles = "USER")
    void shouldGetTotalApplicationsByStatus() throws Exception {
        StatusCountResponse response1 = new StatusCountResponse(
                ApplicationStatus.ACCEPTED,
                1L
        );
        StatusCountResponse response2 = new StatusCountResponse(
                ApplicationStatus.APPLIED,
                4L
        );
        List<StatusCountResponse> statusCountResponseList =
                List.of(response1, response2);

        when(jobApplicationService.getApplicationCountsByStatus())
                .thenReturn(statusCountResponseList);

        mockMvc.perform(
                get("/api/applications/statistics/status")
        )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(statusCountResponseList.size()))
                .andExpect(jsonPath("$[0].status").value("ACCEPTED"))
                .andExpect(jsonPath("$[1].status").value("APPLIED"))
                .andExpect(jsonPath("$[1].count").value(4L));

        verify(jobApplicationService).getApplicationCountsByStatus();
    }

    @Test
    @WithMockUser(username = "testuser", roles = "USER")
    void shouldGetTotalApplicationsByCompany() throws Exception {
        CompanyCountResponse response1 = new CompanyCountResponse(
                "Company 1",
                1L
        );
        CompanyCountResponse response2 = new CompanyCountResponse(
                "Company 2",
                4L
        );
        List<CompanyCountResponse> companyCountResponseList =
                List.of(response1, response2);

        when(jobApplicationService.getApplicationCountsByCompany())
                .thenReturn(companyCountResponseList);

        mockMvc.perform(
                        get("/api/applications/statistics/company")
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(companyCountResponseList.size()))
                .andExpect(jsonPath("$[0].count").value(1))
                .andExpect(jsonPath("$[1].count").value(4))
                .andExpect(jsonPath("$[1].companyName").value("Company 2"));

        verify(jobApplicationService).getApplicationCountsByCompany();
    }

    @Test
    @WithMockUser(username = "testuser", roles = "USER")
    void shouldGetApplicationCountsByWorkMode() throws Exception {
        List<WorkModeCountResponse> response = List.of(
                new WorkModeCountResponse(WorkMode.REMOTE, 3L),
                new WorkModeCountResponse(WorkMode.HYBRID, 2L)
        );

        when(jobApplicationService.getApplicationCountsByWorkMode())
                .thenReturn(response);

        mockMvc.perform(
                        get("/api/applications/statistics/work-mode")
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(2))
                .andExpect(jsonPath("$[0].workMode").value("REMOTE"))
                .andExpect(jsonPath("$[0].count").value(3))
                .andExpect(jsonPath("$[1].workMode").value("HYBRID"))
                .andExpect(jsonPath("$[1].count").value(2));

        verify(jobApplicationService).getApplicationCountsByWorkMode();
    }

    @Test
    @WithMockUser(username = "testuser", roles = "USER")
    void shouldGetApplicationCountsByEmploymentType() throws Exception {
        List<EmploymentTypeCountResponse> response = List.of(
                new EmploymentTypeCountResponse(EmploymentType.FULL_TIME, 4L),
                new EmploymentTypeCountResponse(EmploymentType.CONTRACT, 2L)
        );

        when(jobApplicationService.getApplicationCountsByEmploymentType())
                .thenReturn(response);

        mockMvc.perform(
                        get("/api/applications/statistics/employment-type")
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(2))
                .andExpect(jsonPath("$[0].employmentType").value("FULL_TIME"))
                .andExpect(jsonPath("$[0].count").value(4))
                .andExpect(jsonPath("$[1].employmentType").value("CONTRACT"))
                .andExpect(jsonPath("$[1].count").value(2));

        verify(jobApplicationService).getApplicationCountsByEmploymentType();
    }



    @Test
    @WithMockUser(username = "testuser", roles = "USER")
    void shouldGetSuccessRateOfJobApplied() throws Exception {
        when(jobApplicationService.getSuccessRateApplications())
                .thenReturn("36.77 %");

        mockMvc.perform(
                get("/api/applications/statistics/success-rate")
        ).andExpect(status().isOk())
                .andExpect(content().string("36.77 %"));
    }

    @Test
    @WithMockUser(username = "testuser", roles = "USER")
    void shouldUpdateJobApplication() throws Exception {
        UpdateJobApplicationRequest request = new UpdateJobApplicationRequest(
                LocalDate.of(2026, 8, 27),
                ApplicationStatus.ACCEPTED,
                "notes",
                1L
        );

        JobApplicationResponse response = new JobApplicationResponse();
        response.setId(1L);
        response.setApplicationDate(LocalDate.now());
        response.setStatus(ApplicationStatus.INTERVIEW);
        response.setNotes("Updated notes");

        when(jobApplicationService.updateJobApplication(
                eq(1L),
                any(UpdateJobApplicationRequest.class)
        )).thenReturn(response);

        mockMvc.perform(
                        put("/api/applications")
                                .param("id", "1")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(request))
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.status").value("INTERVIEW"))
                .andExpect(jsonPath("$.notes").value("Updated notes"));

        verify(jobApplicationService).updateJobApplication(
                eq(1L),
                any(UpdateJobApplicationRequest.class)
        );
    }

    @Test
    @WithMockUser(username = "testuser", roles = "USER")
    void shouldDeleteJobApplicationById() throws Exception {
        doNothing().when(jobApplicationService).deleteById(1L);

        mockMvc.perform(
                        delete("/api/applications")
                                .param("id", "1")
                )
                .andExpect(status().isNoContent());

        verify(jobApplicationService).deleteById(1L);
    }


}
