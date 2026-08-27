package np.sumit.job_application_tracker_api.security;

import np.sumit.job_application_tracker_api.entity.User;
import np.sumit.job_application_tracker_api.exception.UserNotFoundException;
import np.sumit.job_application_tracker_api.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
public class CurrentUserService {
    UserRepository userRepository;

    public CurrentUserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        return userRepository.findByUsername(authentication.getName())
                .orElseThrow(
                        () -> new UserNotFoundException("User not found")
                );
    }
}
