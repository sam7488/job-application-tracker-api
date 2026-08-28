package np.sumit.job_application_tracker_api.service;

import np.sumit.job_application_tracker_api.entity.User;
import np.sumit.job_application_tracker_api.repository.UserRepository;
import np.sumit.job_application_tracker_api.security.CustomUserDetails;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class CustomUserDetailsServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private CustomUserDetailsService customUserDetailsService;

    @Test
    public void shouldThrowExceptionIfUserNameNotFound() {
        String username = "username";

        when(userRepository.findByUsername(username))
                .thenReturn(Optional.empty());

        BadCredentialsException ex = assertThrows(
                BadCredentialsException.class,
                () -> customUserDetailsService.loadUserByUsername(username)
        );

        assertEquals("Invalid username or password", ex.getMessage());
        verify(userRepository).findByUsername(username);
    }

    @Test
    public void shouldReturnUserDetails() {
        String username = "username";
        User user = new User();
        user.setUsername(username);

        when(userRepository.findByUsername(username))
                .thenReturn(Optional.of(user));

        CustomUserDetails result = (CustomUserDetails) customUserDetailsService.loadUserByUsername(username);

        assertInstanceOf(UserDetails.class, result);
        assertEquals(username, result.getUsername());
        verify(userRepository).findByUsername(username);
    }
}
