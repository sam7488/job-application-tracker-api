package np.sumit.job_application_tracker_api.controller;

import jakarta.validation.Valid;
import np.sumit.job_application_tracker_api.dto.request.LoginRequest;
import np.sumit.job_application_tracker_api.dto.response.LoginResponse;
import np.sumit.job_application_tracker_api.security.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest loginRequest) {
        LoginResponse respDto =
                authService.authenticate(loginRequest);
        return ResponseEntity.ok(respDto);
    }
}
