package np.sumit.job_application_tracker_api.repository;

import np.sumit.job_application_tracker_api.entity.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface JobApplicationRepository extends JpaRepository<JobApplication,Long> {
    List<JobApplication> user(User user);

    Optional<JobApplication> findByIdAndUser(Long id, User currentUser);

    Page<JobApplication> findByUser(
            User currentUser,
            Pageable pageable
    );

    Page<JobApplication> findByUserAndJobCompanyNameContainingIgnoreCase(
            User currentUser,
            String companyName,
            Pageable pageable);

    Page<JobApplication> findByUserAndJobTitleContainingIgnoreCase(
            User currentUser,
            String jobTitle,
            Pageable pageable);

    Page<JobApplication> findByUserAndStatus(
            User currentUser,
            ApplicationStatus status,
            Pageable pageable
    );

    Page<JobApplication> findByUserAndApplicationDateGreaterThanEqualAndApplicationDateLessThanEqual(
            User currentUser,
            LocalDate applicationDateFrom,
            LocalDate applicationDateTo,
            Pageable pageable);

    Page<JobApplication> findByUserAndApplicationDateLessThanEqual(
            User currentUser,
            LocalDate applicationDateTo,
            Pageable pageable
    );

    Page<JobApplication> findByUserAndApplicationDateGreaterThanEqual(
            User currentUser,

            LocalDate applicationDateTo,

            Pageable pageable
    );

    Page<JobApplication> findByUserAndJobEmploymentType(
            User currentUser,

            EmploymentType employmentType,

            Pageable pageable

    );

    Page<JobApplication> findByUserAndJobWorkMode(
            User currentUser,
            WorkMode workMode,
            Pageable pageable
    );

    Page<JobApplication> findByUserAndJobLocationContainingIgnoreCase(
            User currentUser,
            String location,
            Pageable pageable
    );

    Page<JobApplication> findByUserAndJobSalaryBetween(
            User currentUser,
            BigDecimal minSalary, BigDecimal maxSalary,
            Pageable pageable);

    Page<JobApplication> findByUserAndJobSalaryGreaterThanEqual(
            User currentUser,
            BigDecimal minSalary,
            Pageable pageable
    );

    Page<JobApplication> findByUserAndJobSalaryLessThanEqual(
            User currentUser,
            BigDecimal maxSalary,
            Pageable pageable
    );

}
