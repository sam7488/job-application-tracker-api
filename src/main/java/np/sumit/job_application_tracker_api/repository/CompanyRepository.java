package np.sumit.job_application_tracker_api.repository;

import np.sumit.job_application_tracker_api.entity.Company;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompanyRepository extends JpaRepository<Company, Long> {
    boolean existsByName(String name);
}
