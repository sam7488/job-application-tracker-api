package np.sumit.job_application_tracker_api.repository;

import np.sumit.job_application_tracker_api.entity.Job;
import np.sumit.job_application_tracker_api.entity.JobApplication;
import np.sumit.job_application_tracker_api.entity.User;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JobRepository extends JpaRepository<Job,Long> {
}
