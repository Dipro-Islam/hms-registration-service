package co.egen.somch.registration.exception;

public class AppointmentFoundException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public AppointmentFoundException(String message) {
        super(message);
    }

    public AppointmentFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}
