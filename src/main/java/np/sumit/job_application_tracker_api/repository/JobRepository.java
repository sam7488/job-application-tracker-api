package np.sumit.job_application_tracker_api.repository;

import np.sumit.job_application_tracker_api.entity.Job;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobRepository extends JpaRepository<Job,Long> {
}
