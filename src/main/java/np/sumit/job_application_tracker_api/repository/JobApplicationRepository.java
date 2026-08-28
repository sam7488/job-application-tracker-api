package np.sumit.job_application_tracker_api.repository;

import np.sumit.job_application_tracker_api.dto.response.CompanyCountResponse;
import np.sumit.job_application_tracker_api.dto.response.EmploymentTypeCountResponse;
import np.sumit.job_application_tracker_api.dto.response.StatusCountResponse;
import np.sumit.job_application_tracker_api.dto.response.WorkModeCountResponse;
import np.sumit.job_application_tracker_api.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface JobApplicationRepository extends
        JpaRepository<JobApplication,Long>,
        JpaSpecificationExecutor<JobApplication>
{
    List<JobApplication> user(User user);

    Optional<JobApplication> findByIdAndUser(Long id, User user);

    @Query(
        """
        SELECT COUNT(ja)
        FROM JobApplication ja
        WHERE ja.user = :user
        """
    )
    long countTotalApplicationsByUser(@Param("user") User user);

    @Query(
        """
        SELECT new np.sumit.job_application_tracker_api.dto.response.StatusCountResponse(
            ja.status,
            COUNT(ja.status)
        )
        FROM JobApplication ja
        WHERE ja.user = :user
        GROUP BY ja.status
        ORDER BY COUNT(ja) DESC
        """
    )
    List<StatusCountResponse> countApplicationsByStatus(@Param("user") User user);

    @Query("""
        SELECT new np.sumit.job_application_tracker_api.dto.response.CompanyCountResponse(
            c.name,
            COUNT(ja)
        )
        FROM JobApplication ja
        JOIN ja.job j
        JOIN j.company c
        WHERE ja.user = :user
        GROUP BY c.name
        ORDER BY COUNT(ja) DESC
        """
    )
    List<CompanyCountResponse> countApplicationsByCompany(@Param("user") User user);

    @Query("""
        SELECT new np.sumit.job_application_tracker_api.dto.response.WorkModeCountResponse(
            j.workMode,
            COUNT(j)
        )
        FROM JobApplication ja
        JOIN ja.job j
        WHERE ja.user = :user
        GROUP BY j.workMode
        """
    )
    List<WorkModeCountResponse> countApplicationsByWorkMode(@Param("user") User user);

    @Query("""
        SELECT new np.sumit.job_application_tracker_api.dto.response.EmploymentTypeCountResponse(
            j.employmentType,
            COUNT(j)
        )
        FROM JobApplication ja
        JOIN ja.job j
        WHERE ja.user = :user
        GROUP BY j.employmentType
        """
    )
    List<EmploymentTypeCountResponse> countApplicationsByEmploymentType(@Param("user") User user);

    @Query("""
        SELECT
                CASE
                    WHEN COUNT(ja) = 0 THEN 0
                    ELSE
                         COUNT (
                                CASE
                                    WHEN ja.status = 'OFFER' OR ja.status = 'ACCEPTED'
                                    THEN 1
                                END
                         ) * 100.0 / COUNT(ja)
                END
        FROM JobApplication ja
        WHERE ja.user = :user
        """
    )
    double calculateSuccessRate(@Param("user") User currentUser);
}
