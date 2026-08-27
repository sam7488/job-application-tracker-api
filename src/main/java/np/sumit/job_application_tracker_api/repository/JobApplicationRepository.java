package np.sumit.job_application_tracker_api.repository;

import np.sumit.job_application_tracker_api.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;
import java.util.Optional;

public interface JobApplicationRepository extends
        JpaRepository<JobApplication,Long>,
        JpaSpecificationExecutor<JobApplication>
{
    List<JobApplication> user(User user);

    Optional<JobApplication> findByIdAndUser(Long id, User currentUser);
}
