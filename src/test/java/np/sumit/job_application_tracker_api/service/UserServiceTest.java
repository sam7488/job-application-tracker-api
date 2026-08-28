package np.sumit.job_application_tracker_api.service;

import np.sumit.job_application_tracker_api.dto.request.SignUpRequest;
import np.sumit.job_application_tracker_api.dto.request.UpdateUserRequest;
import np.sumit.job_application_tracker_api.dto.response.UserResponse;
import np.sumit.job_application_tracker_api.entity.ERole;
import np.sumit.job_application_tracker_api.entity.Role;
import np.sumit.job_application_tracker_api.entity.User;
import np.sumit.job_application_tracker_api.exception.EmailAlreadyExistsException;
import np.sumit.job_application_tracker_api.exception.InvalidUsernameException;
import np.sumit.job_application_tracker_api.exception.UserNotFoundException;
import np.sumit.job_application_tracker_api.exception.UsernameAlreadyExistsException;
import np.sumit.job_application_tracker_api.mapper.UserMapper;
import np.sumit.job_application_tracker_api.repository.RoleRepository;
import np.sumit.job_application_tracker_api.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {
    @Mock
    private UserRepository userRepository;

    @Mock
    private RoleRepository roleRepository;

    @Mock
    private UserMapper userMapper;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserService userService;

    @Test
    void shouldThrowExceptionIfUsernameContainsSpecialCharactersOrWhitespace() {
        SignUpRequest signUpRequest = new SignUpRequest();
        signUpRequest.setUsername("john doe");

        InvalidUsernameException ex =
                assertThrows(
                        InvalidUsernameException.class,
                        () -> userService.createUser(signUpRequest)
                );

        assertEquals(
                "Username cannot contain spaces or special characters. " +
                        "Only letters, numbers, and underscores are allowed.",
                ex.getMessage()
        );
    }

    @Test
    void shouldThrowExceptionIfUsernameAlreadyExists() {
        SignUpRequest signUpRequest = new SignUpRequest();
        signUpRequest.setUsername("random");
        when(userRepository.existsByUsername(signUpRequest.getUsername()))
                .thenReturn(true);

        UsernameAlreadyExistsException ex =
                assertThrows(
                        UsernameAlreadyExistsException.class,
                        () -> userService.createUser(signUpRequest)
                );

        assertEquals(
                "username " + signUpRequest.getUsername() + " is not available",
                ex.getMessage()
        );

        verify(userRepository).existsByUsername(signUpRequest.getUsername());
    }

    @Test
    void shouldThrowExceptionIfEmailAlreadyExists() {
        SignUpRequest signUpRequest = new SignUpRequest();
        signUpRequest.setUsername("random");
        signUpRequest.setEmail("random@gmail.com");

        when(userRepository.existsByUsername(signUpRequest.getUsername()))
                .thenReturn(false);

        when(userRepository.existsByEmail(signUpRequest.getEmail()))
                .thenReturn(true);

        EmailAlreadyExistsException ex =
                assertThrows(
                        EmailAlreadyExistsException.class,
                        () -> userService.createUser(signUpRequest)
                );

        assertEquals(
                "email " + signUpRequest.getEmail() + " is already in use",
                ex.getMessage()
        );

        verify(userRepository).existsByUsername(signUpRequest.getUsername());
        verify(userRepository).existsByEmail(signUpRequest.getEmail());
    }

    @Test
    void shouldCreateUserIfUsernameAndEmailAreUniqueAndUsernameIsValid() {
        SignUpRequest signUpRequest = new SignUpRequest();
        signUpRequest.setUsername("username");
        signUpRequest.setPassword("password");

        User user = new User();
        user.setUsername("username");

        when(userMapper.toEntity(signUpRequest))
                .thenReturn(user);

        String encodedPassword = "encoded123password";

        when(passwordEncoder.encode(signUpRequest.getPassword()))
                .thenReturn(encodedPassword);

        Role role = new Role(ERole.ROLE_USER);
        user.getRoles().add(role);

        when(roleRepository.findByRole(ERole.ROLE_USER)).thenReturn(Optional.of(role));

        when(userRepository.save(user)).thenReturn(user);

        String message = "User Created Successfully";

        UserResponse expected = new UserResponse(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                message
        );

        when(userMapper.toResponse(user, message))
                .thenReturn(expected);

        UserResponse actual = userService.createUser(signUpRequest);

        assertEquals(expected, actual);

        verify(userRepository).existsByUsername(signUpRequest.getUsername());
        verify(userRepository).existsByEmail(signUpRequest.getEmail());
        verify(userMapper).toEntity(signUpRequest);
        verify(passwordEncoder).encode(signUpRequest.getPassword());
        verify(roleRepository).findByRole(ERole.ROLE_USER);
        verify(userRepository).save(user);
        verify(userMapper).toResponse(user, message);
    }

    @Test
    void shouldVerifyPasswordIfPasswordIsCorrect() {
        SignUpRequest signUpRequest = new SignUpRequest();
        signUpRequest.setUsername("username");
        signUpRequest.setPassword("password");

        User user = new User();
        user.setUsername(signUpRequest.getUsername());
        user.setPassword(signUpRequest.getPassword());

        when(userMapper.toEntity(signUpRequest))
                .thenReturn(user);

        String encodedPassword = "encoded123password";

        when(passwordEncoder.encode(signUpRequest.getPassword()))
                .thenReturn(encodedPassword);

        Role role = new Role(ERole.ROLE_USER);
        user.getRoles().add(role);

        when(roleRepository.findByRole(ERole.ROLE_USER))
                .thenReturn(Optional.of(role));

        when(userRepository.save(user)).thenReturn(user);

        String message = "User Created Successfully";

        UserResponse expected = new UserResponse(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                message
        );

        when(userMapper.toResponse(user, message))
                .thenReturn(expected);

        UserResponse actual = userService.createUser(signUpRequest);

        assertEquals(expected, actual);
        assertEquals(encodedPassword, user.getPassword());

        verify(userRepository).existsByUsername(signUpRequest.getUsername());
        verify(userRepository).existsByEmail(signUpRequest.getEmail());
        verify(userMapper).toEntity(signUpRequest);
        verify(passwordEncoder).encode(signUpRequest.getPassword());
        verify(roleRepository).findByRole(ERole.ROLE_USER);
        verify(userRepository).save(user);
        verify(userMapper).toResponse(user, message);
    }

    @Test
    void shouldUpdateUserById() {
        Long userId = 5L;
        UpdateUserRequest userRequest = new UpdateUserRequest();
        User user = new  User();

        when(userRepository.findById(userId))
                .thenReturn(Optional.of(user));

        String message = "User Updated Successfully";

        UserResponse expectedResponse = new UserResponse();

        when(userMapper.toResponse(user, message))
                .thenReturn(expectedResponse);

        UserResponse actual =
                userService.updateUser(userId, userRequest);

        assertEquals(expectedResponse, actual);
        verify(userRepository).findById(userId);
        verify(userRepository).existsByUsername(user.getUsername());
        verify(userRepository).existsByEmail(user.getEmail());
        verify(userMapper).toResponse(user, message);
    }

    @Test
    void shouldThrowExceptionIfUserIdDoesNotExistWhenUpdatingUser() {
        Long userId = 5L;
        UpdateUserRequest userRequest = new UpdateUserRequest();

        when(userRepository.findById(userId))
                .thenReturn(Optional.empty());

        UserNotFoundException ex =
                assertThrows(
                        UserNotFoundException.class,
                        () -> userService.updateUser(userId, userRequest)
                );

        assertEquals("User with id: 5 not found", ex.getMessage());
        verify(userRepository).findById(userId);
    }

    @Test
    void shouldThrowExceptionIfUsernameAlreadyExistsWhenUpdating() {
        Long userId = 5L;
        UpdateUserRequest userRequest = new UpdateUserRequest();
        userRequest.setUsername("username");

        User user = new  User();

        when(userRepository.findById(userId))
                .thenReturn(Optional.of(user));

        when(userRepository.existsByUsername(userRequest.getUsername()))
                .thenReturn(true);

        UsernameAlreadyExistsException ex =
                assertThrows(
                        UsernameAlreadyExistsException.class,
                        () -> userService.updateUser(userId, userRequest)
                );
        assertEquals("username " + userRequest.getUsername() + " is not available", ex.getMessage());
        verify(userRepository).findById(userId);
        verify(userRepository).existsByUsername(userRequest.getUsername());
    }

    @Test
    void shouldThrowExceptionIfEmailAlreadyExistsWhenUpdating() {
        Long userId = 5L;
        UpdateUserRequest userRequest = new UpdateUserRequest();
        userRequest.setUsername("username");

        User user = new  User();

        when(userRepository.findById(userId))
                .thenReturn(Optional.of(user));

        when(userRepository.existsByUsername(userRequest.getUsername()))
                .thenReturn(false);

        when(userRepository.existsByEmail(userRequest.getEmail()))
                .thenReturn(true);

        EmailAlreadyExistsException ex =
                assertThrows(
                        EmailAlreadyExistsException.class,
                        () -> userService.updateUser(userId, userRequest)
                );
        assertEquals("email " + userRequest.getEmail() + " is already in use", ex.getMessage());
        verify(userRepository).findById(userId);
        verify(userRepository).existsByUsername(userRequest.getUsername());
        verify(userRepository).existsByEmail(userRequest.getEmail());
    }

    @Test
    void shouldDeleteUserIfExistsById() {
        Long userId = 1L;
        User user = new  User();
        user.setUsername("username");

        when(userRepository.findById(userId)).thenReturn(Optional.of(user));

        userService.deleteById(userId);

        verify(userRepository).findById(userId);
        verify(userRepository).delete(user);
    }

    @Test
    void ShouldThrowExceptionIfUserDoesNotExistWhenDeleting() {
        Long userId = 5L;
        when(userRepository.findById(userId)).thenReturn(Optional.empty());

        UserNotFoundException ex =
                assertThrows(
                        UserNotFoundException.class,
                        () -> userService.deleteById(userId)
                );

        assertEquals("User with id: " + userId + " not found", ex.getMessage());
    }
}
