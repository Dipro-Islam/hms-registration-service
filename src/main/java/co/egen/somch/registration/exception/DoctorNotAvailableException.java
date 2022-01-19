package co.egen.somch.registration.exception;

public class DoctorNotAvailableException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public DoctorNotAvailableException(String message) {
        super(message);
    }

    public DoctorNotAvailableException(String message, Throwable cause) {
        super(message, cause);
    }
}
