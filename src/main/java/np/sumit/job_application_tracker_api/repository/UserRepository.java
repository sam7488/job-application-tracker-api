package np.sumit.job_application_tracker_api.repository;

import np.sumit.job_application_tracker_api.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {
    boolean existsByUsername(String admin);

    boolean existsByEmail(String email);

    Optional<User> findByUsername(String username);
}
