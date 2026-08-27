package np.sumit.job_application_tracker_api.exception;

public class CompanyNameAlreadyExistsException extends RuntimeException{
    public CompanyNameAlreadyExistsException(String message) {
        super(message);
    }
}
