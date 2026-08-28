package np.sumit.job_application_tracker_api.repository;

import np.sumit.job_application_tracker_api.dto.response.CompanyCountResponse;
import np.sumit.job_application_tracker_api.dto.response.EmploymentTypeCountResponse;
import np.sumit.job_application_tracker_api.dto.response.StatusCountResponse;
import np.sumit.job_application_tracker_api.dto.response.WorkModeCountResponse;
import np.sumit.job_application_tracker_api.entity.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DataJpaTest
public class JobApplicationRepositoryTest {
    @Autowired
    private JobApplicationRepository jobApplicationRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private CompanyRepository companyRepository;

    User user, otherUser;

    @BeforeEach
    void setUp() {
        // Users
        user = new User();
        user.setUsername("username");
        user.setEmail("username@gmail.com");
        user.setPassword("password");
        user = userRepository.save(user);

        otherUser = new User();
        otherUser.setUsername("other_user");
        otherUser.setEmail("otheruser@gmail.com");
        otherUser.setPassword("other_password");
        otherUser = userRepository.save(otherUser);

        // Companies
        Company google = new Company();
        google.setName("Google");

        Company microsoft = new Company();
        microsoft.setName("Microsoft");

        Company amazon = new Company();
        amazon.setName("Amazon");

        Company meta = new Company();
        meta.setName("Meta");

        Company apple = new Company();
        apple.setName("Apple");

        companyRepository.saveAll(
                List.of(google, microsoft, amazon, meta, apple)
        );

        //Jobs
        Job googleJob1 = new Job();
        googleJob1.setTitle("Software Engineer");
        googleJob1.setLocation("Kathmandu");
        googleJob1.setSalary(new BigDecimal("150000"));
        googleJob1.setEmploymentType(EmploymentType.FULL_TIME);
        googleJob1.setWorkMode(WorkMode.HYBRID);
        googleJob1.setCompany(google);

        Job googleJob2 = new Job();
        googleJob2.setTitle("Backend Engineer");
        googleJob2.setLocation("Remote");
        googleJob2.setSalary(new BigDecimal("160000"));
        googleJob2.setEmploymentType(EmploymentType.FULL_TIME);
        googleJob2.setWorkMode(WorkMode.REMOTE);
        googleJob2.setCompany(google);

        Job googleJob3 = new Job();
        googleJob3.setTitle("Cloud Engineer");
        googleJob3.setLocation("New York");
        googleJob3.setSalary(new BigDecimal("155000"));
        googleJob3.setEmploymentType(EmploymentType.CONTRACT);
        googleJob3.setWorkMode(WorkMode.ONSITE);
        googleJob3.setCompany(google);

        Job microsoftJob1 = new Job();
        microsoftJob1.setTitle("Backend Developer");
        microsoftJob1.setLocation("Remote");
        microsoftJob1.setSalary(new BigDecimal("140000"));
        microsoftJob1.setEmploymentType(EmploymentType.FULL_TIME);
        microsoftJob1.setWorkMode(WorkMode.REMOTE);
        microsoftJob1.setCompany(microsoft);

        Job microsoftJob2 = new Job();
        microsoftJob2.setTitle("Full Stack Developer");
        microsoftJob2.setLocation("Seattle");
        microsoftJob2.setSalary(new BigDecimal("145000"));
        microsoftJob2.setEmploymentType(EmploymentType.FULL_TIME);
        microsoftJob2.setWorkMode(WorkMode.HYBRID);
        microsoftJob2.setCompany(microsoft);

        Job microsoftJob3 = new Job();
        microsoftJob3.setTitle("DevOps Engineer");
        microsoftJob3.setLocation("Redmond");
        microsoftJob3.setSalary(new BigDecimal("150000"));
        microsoftJob3.setEmploymentType(EmploymentType.CONTRACT);
        microsoftJob3.setWorkMode(WorkMode.ONSITE);
        microsoftJob3.setCompany(microsoft);

        Job amazonJob1 = new Job();
        amazonJob1.setTitle("Cloud Engineer");
        amazonJob1.setLocation("Seattle");
        amazonJob1.setSalary(new BigDecimal("145000"));
        amazonJob1.setEmploymentType(EmploymentType.FULL_TIME);
        amazonJob1.setWorkMode(WorkMode.ONSITE);
        amazonJob1.setCompany(amazon);

        Job amazonJob2 = new Job();
        amazonJob2.setTitle("Software Development Engineer");
        amazonJob2.setLocation("New York");
        amazonJob2.setSalary(new BigDecimal("150000"));
        amazonJob2.setEmploymentType(EmploymentType.FULL_TIME);
        amazonJob2.setWorkMode(WorkMode.HYBRID);
        amazonJob2.setCompany(amazon);

        Job amazonJob3 = new Job();
        amazonJob3.setTitle("Data Engineer");
        amazonJob3.setLocation("Remote");
        amazonJob3.setSalary(new BigDecimal("135000"));
        amazonJob3.setEmploymentType(EmploymentType.CONTRACT);
        amazonJob3.setWorkMode(WorkMode.REMOTE);
        amazonJob3.setCompany(amazon);

        Job metaJob1 = new Job();
        metaJob1.setTitle("Frontend Developer");
        metaJob1.setLocation("San Francisco");
        metaJob1.setSalary(new BigDecimal("155000"));
        metaJob1.setEmploymentType(EmploymentType.FULL_TIME);
        metaJob1.setWorkMode(WorkMode.HYBRID);
        metaJob1.setCompany(meta);

        Job metaJob2 = new Job();
        metaJob2.setTitle("React Developer");
        metaJob2.setLocation("Remote");
        metaJob2.setSalary(new BigDecimal("145000"));
        metaJob2.setEmploymentType(EmploymentType.FULL_TIME);
        metaJob2.setWorkMode(WorkMode.REMOTE);
        metaJob2.setCompany(meta);

        Job appleJob1 = new Job();
        appleJob1.setTitle("iOS Developer");
        appleJob1.setLocation("Cupertino");
        appleJob1.setSalary(new BigDecimal("160000"));
        appleJob1.setEmploymentType(EmploymentType.FULL_TIME);
        appleJob1.setWorkMode(WorkMode.ONSITE);
        appleJob1.setCompany(apple);

        Job appleJob2 = new Job();
        appleJob2.setTitle("Software Engineer");
        appleJob2.setLocation("Austin");
        appleJob2.setSalary(new BigDecimal("150000"));
        appleJob2.setEmploymentType(EmploymentType.FULL_TIME);
        appleJob2.setWorkMode(WorkMode.HYBRID);
        appleJob2.setCompany(apple);

        jobRepository.saveAll(
                List.of(
                        googleJob1,
                        googleJob2,
                        googleJob3,

                        microsoftJob1,
                        microsoftJob2,
                        microsoftJob3,

                        amazonJob1,
                        amazonJob2,
                        amazonJob3,

                        metaJob1,
                        metaJob2,

                        appleJob1,
                        appleJob2
                )
        );

        //Job Applications
        JobApplication application1 = new JobApplication();
        application1.setApplicationDate(LocalDate.of(2026, 1, 5));
        application1.setStatus(ApplicationStatus.APPLIED);
        application1.setNotes("Applied through company website.");
        application1.setUser(user);
        application1.setJob(googleJob1);

        JobApplication application2 = new JobApplication();
        application2.setApplicationDate(LocalDate.of(2026, 1, 10));
        application2.setStatus(ApplicationStatus.INTERVIEW);
        application2.setNotes("Technical interview scheduled.");
        application2.setUser(user);
        application2.setJob(googleJob2);

        JobApplication application3 = new JobApplication();
        application3.setApplicationDate(LocalDate.of(2026, 1, 15));
        application3.setStatus(ApplicationStatus.OFFER);
        application3.setNotes("Received an offer.");
        application3.setUser(user);
        application3.setJob(googleJob3);

        JobApplication application4 = new JobApplication();
        application4.setApplicationDate(LocalDate.of(2026, 1, 20));
        application4.setStatus(ApplicationStatus.APPLIED);
        application4.setNotes("Waiting for response.");
        application4.setUser(user);
        application4.setJob(microsoftJob1);

        JobApplication application5 = new JobApplication();
        application5.setApplicationDate(LocalDate.of(2026, 1, 25));
        application5.setStatus(ApplicationStatus.REJECTED);
        application5.setNotes("Rejected after technical round.");
        application5.setUser(user);
        application5.setJob(microsoftJob2);

        JobApplication application6 = new JobApplication();
        application6.setApplicationDate(LocalDate.of(2026, 2, 1));
        application6.setStatus(ApplicationStatus.INTERVIEW);
        application6.setNotes("HR interview completed.");
        application6.setUser(user);
        application6.setJob(amazonJob1);

        JobApplication application7 = new JobApplication();
        application7.setApplicationDate(LocalDate.of(2026, 2, 5));
        application7.setStatus(ApplicationStatus.APPLIED);
        application7.setNotes("Application submitted.");
        application7.setUser(user);
        application7.setJob(metaJob1);

        JobApplication application8 = new JobApplication();
        application8.setApplicationDate(LocalDate.of(2026, 2, 10));
        application8.setStatus(ApplicationStatus.REJECTED);
        application8.setNotes("Position filled.");
        application8.setUser(user);
        application8.setJob(appleJob1);

        JobApplication application9 = new JobApplication();
        application9.setApplicationDate(LocalDate.of(2026, 2, 15));
        application9.setStatus(ApplicationStatus.APPLIED);
        application9.setNotes("Other user's application.");
        application9.setUser(otherUser);
        application9.setJob(googleJob1);

        JobApplication application10 = new JobApplication();
        application10.setApplicationDate(LocalDate.of(2026, 2, 20));
        application10.setStatus(ApplicationStatus.INTERVIEW);
        application10.setNotes("Other user's application.");
        application10.setUser(otherUser);
        application10.setJob(amazonJob2);

        jobApplicationRepository.saveAll(
                List.of(
                        application1,
                        application2,
                        application3,
                        application4,
                        application5,
                        application6,
                        application7,
                        application8,
                        application9,
                        application10
                )
        );



    }

    @Test
    void shouldCountTotalApplicationsForUser() {
        long count = jobApplicationRepository.countTotalApplicationsByUser(user);

        assertEquals(8L, count);
    }

    @Test
    void shouldCountApplicationByStatusForUser() {
        List<StatusCountResponse> result =
                jobApplicationRepository.countApplicationsByStatus(user);

        assertEquals(4L, result.size());
        result.forEach(application -> {
            if(application.status() == ApplicationStatus.APPLIED) {
                assertEquals(3L, application.count());
            }
            else if(application.status() == ApplicationStatus.REJECTED) {
                assertEquals(2L, application.count());
            }
            else if(application.status() == ApplicationStatus.INTERVIEW) {
                assertEquals(2L, application.count());
            }
            else if(application.status() == ApplicationStatus.OFFER) {
                assertEquals(1L, application.count());
            }
        });

        assertEquals(3L, result.getFirst().count());
        assertEquals(1L, result.getLast().count());
    }

    @Test
    void shouldCountApplicationsByCompanyForUser() {
        List<CompanyCountResponse> result =
                jobApplicationRepository.countApplicationsByCompany(otherUser);

        result.forEach(application -> {
            if (application.companyName().equalsIgnoreCase("Google")) {
                assertEquals(1L, application.count());
            } else if (application.companyName().equalsIgnoreCase("Microsoft")) {
                assertEquals(1L, application.count());
            }
        });
    }

    @Test
    void shouldCountApplicationsByWorkModeForUser() {
        List<WorkModeCountResponse> result =
                jobApplicationRepository.countApplicationsByWorkMode(user);

        result.forEach(application -> {
            if (application.workMode() == WorkMode.HYBRID) {
                assertEquals(3L, application.count());
            } else if (application.workMode() == WorkMode.ONSITE) {
                assertEquals(3L, application.count());
            } else if(application.workMode() == WorkMode.REMOTE) {
                assertEquals(2L, application.count());
            }
        });
    }

    @Test
    void shouldCountApplicationsByEmploymentTypeForUser() {
        List<EmploymentTypeCountResponse> result =
                jobApplicationRepository.countApplicationsByEmploymentType(user);

        result.forEach(application -> {
            if (application.employmentType() == EmploymentType.FULL_TIME) {
                assertEquals(7L, application.count());
            } else if (application.employmentType() == EmploymentType.CONTRACT) {
                assertEquals(1L, application.count());
            }
        });
    }

    @Test
    void shouldCountApplicationsByEmploymentTypeForOtherUser() {
        List<EmploymentTypeCountResponse> result =
                jobApplicationRepository.countApplicationsByEmploymentType(otherUser);

        result.forEach(application -> {
            if (application.employmentType() == EmploymentType.FULL_TIME) {
                assertEquals(2L, application.count());
            }
        });
    }

    @Test
    void shouldCalculateSuccessRateForUser() {
        assertEquals((double) 1 / 8 * 100 , jobApplicationRepository.calculateSuccessRate(user));
    }

    @Test
    void shouldCalculateSuccessRateForOtherUser() {
        assertEquals(0 , jobApplicationRepository.calculateSuccessRate(otherUser));
    }
}
