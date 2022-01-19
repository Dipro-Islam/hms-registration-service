package co.egen.somch.registration.exception;

public class RegistrationNotCompleteException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public RegistrationNotCompleteException(String message) {
        super(message);
    }

    public RegistrationNotCompleteException(String message, Throwable cause) {
        super(message, cause);
    }
}
