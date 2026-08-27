package np.sumit.job_application_tracker_api.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@AllArgsConstructor
@Setter
@Getter
public class ErrorResponse {
    private String code;
    private String message;
    private int status;
    private Instant timestamp;
}
