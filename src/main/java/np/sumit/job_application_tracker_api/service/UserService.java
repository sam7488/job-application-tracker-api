package np.sumit.job_application_tracker_api.service;

import np.sumit.job_application_tracker_api.dto.request.SignUpRequest;
import np.sumit.job_application_tracker_api.dto.request.UpdateUserRequest;
import np.sumit.job_application_tracker_api.dto.response.UserResponse;
import np.sumit.job_application_tracker_api.entity.ERole;
import np.sumit.job_application_tracker_api.entity.Role;
import np.sumit.job_application_tracker_api.entity.User;
import np.sumit.job_application_tracker_api.exception.*;
import np.sumit.job_application_tracker_api.mapper.UserMapper;
import np.sumit.job_application_tracker_api.repository.RoleRepository;
import np.sumit.job_application_tracker_api.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    public UserService(
            UserRepository userRepository,
            RoleRepository roleRepository,
            UserMapper userMapper,
            PasswordEncoder passwordEncoder
    ) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.userMapper = userMapper;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public UserResponse createUser(SignUpRequest signUpRequest) {
        if (signUpRequest.getUsername().matches(".*\\s+.*")) {
            throw new InvalidUsernameException(
                    "Username cannot contain spaces or special characters. " +
                            "Only letters, numbers, and underscores are allowed."
            );
        }

        if(userRepository.existsByUsername(signUpRequest.getUsername())) {
            throw new UsernameAlreadyExistsException(
                    "username " + signUpRequest.getUsername() + " is not available"
            );
        }
        if(userRepository.existsByEmail(signUpRequest.getEmail())) {
            throw new EmailAlreadyExistsException(
                    "email " + signUpRequest.getEmail() + " is already in use"
            );
        }

        User user = userMapper.toEntity(signUpRequest);
        user.setPassword(passwordEncoder.encode(signUpRequest.getPassword()));

        Role role = roleRepository.findByRole(ERole.ROLE_USER)
                .orElseThrow(
                        () -> new RoleNotFoundException(
                                "Role : " + ERole.ROLE_USER + " not found"
                        )
                );

        user.getRoles().add(role);

        userRepository.save(user);
        return userMapper.toResponse(user, "User Created Successfully");
    }

    public UserResponse getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(
                        () -> new UserNotFoundException("User with id: " + id + " not found")
                );
        return userMapper.toResponse(user,  "User Found Successfully");
    }

    public List<UserResponse> getAllUser() {
        List<User> users = userRepository.findAll();
        return users.stream().map(user -> userMapper.toResponse(user, "All users Fetched")).toList();
    }

    @Transactional
    public UserResponse updateUser(Long id, UpdateUserRequest userRequest) {
        User existingUser = userRepository.findById(id)
                .orElseThrow(
                        () -> new UserNotFoundException("User with id: " + id + " not found")
                );

        if(userRepository.existsByUsername(userRequest.getUsername())) {
            throw new UsernameAlreadyExistsException(
                    "username " + userRequest.getUsername() + " is not available"
            );
        }
        if(userRepository.existsByEmail(userRequest.getEmail())) {
            throw new EmailAlreadyExistsException(
                    "email " + userRequest.getEmail() + " is already in use"
            );
        }

        if(userRequest.getUsername() != null) {
            existingUser.setUsername(userRequest.getUsername());
        }
        if(userRequest.getEmail() != null) {
            existingUser.setEmail(userRequest.getEmail());
        }
        if(userRequest.getPassword() != null) {
            existingUser.setPassword(passwordEncoder.encode(userRequest.getPassword()));
        }

        return userMapper.toResponse(existingUser, "User Updated Successfully");
    }

    public void deleteById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(
                        () -> new UserNotFoundException("User with id: " + id + " not found")
                );
        userRepository.delete(user);
    }
}

