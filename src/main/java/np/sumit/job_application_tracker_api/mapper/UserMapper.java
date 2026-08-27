package np.sumit.job_application_tracker_api.mapper;

import np.sumit.job_application_tracker_api.dto.request.SignUpRequest;
import np.sumit.job_application_tracker_api.dto.response.UserResponse;
import np.sumit.job_application_tracker_api.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public User toEntity(SignUpRequest signUpRequest) {
        User user = new User();
        user.setUsername(signUpRequest.getUsername());
        user.setEmail(signUpRequest.getEmail());
        return user;
    }

    public UserResponse toResponse(User user, String message) {
        return new UserResponse(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                message
        );
    }
}
