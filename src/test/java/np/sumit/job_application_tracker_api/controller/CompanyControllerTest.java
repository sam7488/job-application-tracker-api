package np.sumit.job_application_tracker_api.controller;

import np.sumit.job_application_tracker_api.dto.request.AddJobRequest;
import np.sumit.job_application_tracker_api.dto.request.CreateCompanyRequest;
import np.sumit.job_application_tracker_api.dto.request.UpdateCompanyRequest;
import np.sumit.job_application_tracker_api.dto.response.CompanyDetailsResponse;
import np.sumit.job_application_tracker_api.dto.response.CompanyResponse;
import np.sumit.job_application_tracker_api.dto.response.JobResponse;
import np.sumit.job_application_tracker_api.entity.EmploymentType;
import np.sumit.job_application_tracker_api.entity.WorkMode;
import np.sumit.job_application_tracker_api.security.SecurityConfig;
import np.sumit.job_application_tracker_api.service.CompanyService;
import np.sumit.job_application_tracker_api.service.CustomUserDetailsService;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;


import javax.swing.*;
import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CompanyController.class)
@Import(SecurityConfig.class)
public class CompanyControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private CompanyService companyService;

    @MockitoBean
    private CustomUserDetailsService customUserDetailsService;

    @Test
    void shouldThrowUnauthorizedException() throws Exception {
        CreateCompanyRequest request = new CreateCompanyRequest();

        mockMvc.perform(
                post("/api/companies")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request))
        ).andExpect(status().isUnauthorized());
    }

    @Test
    @WithMockUser(roles = "USER")
    void shouldThrowForbiddenException() throws Exception {
        CreateCompanyRequest request = new CreateCompanyRequest();

        mockMvc.perform(
                post("/api/companies")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request))
        ).andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void shouldCreateCompany() throws Exception {
        CreateCompanyRequest request = new CreateCompanyRequest("testCompany");
        CompanyResponse companyResponse = new CompanyResponse(1L, "testCompany");

        when(companyService.createCompany(any(CreateCompanyRequest.class)))
                .thenReturn(companyResponse);

        mockMvc.perform(
                post("/api/companies")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request))
        )
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.name").value("testCompany"));

        verify(companyService).createCompany(any(CreateCompanyRequest.class));
    }

    @Test
    @WithMockUser(username = "admin", roles = "ADMIN")
    void shouldAddJobs() throws Exception {
        Long companyId = 1L;

        AddJobRequest request1 = new AddJobRequest(
                "Java Developer",
                "Kathmandu",
                new BigDecimal("80000"),
                EmploymentType.FULL_TIME,
                WorkMode.HYBRID
        );

        AddJobRequest request2 = new AddJobRequest(
                "Backend Developer",
                "Pokhara",
                new BigDecimal("70000"),
                EmploymentType.FULL_TIME,
                WorkMode.REMOTE
        );

        List<AddJobRequest> requests = List.of(request1, request2);

        JobResponse response1 = new JobResponse(
                1L,
                "Java Developer",
                "Kathmandu",
                new BigDecimal("80000"),
                EmploymentType.FULL_TIME,
                WorkMode.HYBRID,
                "Test Company"
        );

        JobResponse response2 = new JobResponse(
                2L,
                "Backend Developer",
                "Pokhara",
                new BigDecimal("70000"),
                EmploymentType.FULL_TIME,
                WorkMode.REMOTE,
                "Test Company"
        );

        List<JobResponse> responses = List.of(response1, response2);

        when(companyService.addJobs(eq(companyId), anyList()))
                .thenReturn(responses);

        mockMvc.perform(
                        post("/api/companies/1/jobs")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(requests))
                )
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.size()").value(2))
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].title").value("Java Developer"))
                .andExpect(jsonPath("$[0].location").value("Kathmandu"))
                .andExpect(jsonPath("$[0].salary").value(80000))
                .andExpect(jsonPath("$[0].employmentType").value("FULL_TIME"))
                .andExpect(jsonPath("$[0].workMode").value("HYBRID"))
                .andExpect(jsonPath("$[0].companyName").value("Test Company"));

        ArgumentCaptor<List<AddJobRequest>> captor = ArgumentCaptor.captor();

        verify(companyService).addJobs(eq(1L), captor.capture());

        List<AddJobRequest> captured = captor.getValue();
        assertEquals("Java Developer", captured.get(0).getTitle());
        assertEquals("Kathmandu", captured.get(0).getLocation());

        assertEquals("Backend Developer", captured.get(1).getTitle());
        assertEquals("Pokhara", captured.get(1).getLocation());
    }

    @Test
    @WithMockUser(username = "admin", roles = "ADMIN")
    void shouldGetCompanyById() throws Exception {
        Long companyId = 1L;
        CompanyDetailsResponse companyDetailsResponse = new CompanyDetailsResponse(1L, "test1", null);

        when(companyService.getCompanyById(companyId))
                .thenReturn(companyDetailsResponse);

        mockMvc.perform(
                        get("/api/companies/{id}", companyId)
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));

        verify(companyService).getCompanyById(companyId);
    }
    @Test
    @WithMockUser(username = "admin", roles = "ADMIN")
    void shouldGetCompany() throws Exception {
        CompanyDetailsResponse companyDetailsResponse1 = new CompanyDetailsResponse(1L, "test1", null);
        CompanyDetailsResponse companyDetailsResponse2 = new CompanyDetailsResponse(2L, "test2", null);
        List<CompanyDetailsResponse> companyDetailsResponses = List.of(
                companyDetailsResponse1,
                companyDetailsResponse2
        );

        when(companyService.getAllCompanies())
                .thenReturn(companyDetailsResponses);

        mockMvc.perform(
                        get("/api/companies")
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].name").value("test1"))
                .andExpect(jsonPath("$[1].id").value(2))
                .andExpect(jsonPath("$[1].name").value("test2"));

        verify(companyService).getAllCompanies();
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void shouldUpdateCompany() throws Exception {
        UpdateCompanyRequest request = new UpdateCompanyRequest("updateCompany");
        Long companyId = 1L;

        CompanyResponse companyResponse = new CompanyResponse(1L, "updateCompany");

        when(companyService.updateCompany(eq(companyId), any(UpdateCompanyRequest.class)))
                .thenReturn(companyResponse);

        mockMvc.perform(
                put("/api/companies")
                        .param("id", companyId.toString())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request))
        )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("updateCompany"));

        verify(companyService).updateCompany(eq(companyId), any(UpdateCompanyRequest.class));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void shouldDeleteCompany() throws Exception {
        Long companyId = 1L;
        doNothing().when(companyService).deleteCompany(companyId);

        mockMvc.perform(
                        delete("/api/companies")
                                .param("id", companyId.toString())
                )
                .andExpect(status().isNoContent());

        verify(companyService).deleteCompany(companyId);
    }
}
