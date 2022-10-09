package co.egen.somch.registration.exception;

public class UnknownException extends RuntimeException {

  private static final long serialVersionUID = 1L;

  public UnknownException() {
    super();
  }

  public UnknownException(String message) {
    super(message);
  }

  public UnknownException(String message, Throwable cause) {
    super(message, cause);
  }
}
