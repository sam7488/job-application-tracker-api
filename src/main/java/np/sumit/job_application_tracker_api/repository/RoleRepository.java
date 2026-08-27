package np.sumit.job_application_tracker_api.repository;

import np.sumit.job_application_tracker_api.entity.ERole;
import np.sumit.job_application_tracker_api.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
    boolean existsByRole(ERole role);

    Optional<Role> findByRole(ERole eRole);
}
