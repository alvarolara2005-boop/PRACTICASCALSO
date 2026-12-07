package es.um.calso.dojoreservation.domain.port;

public class AiResponseInvalidException extends RuntimeException {
	public AiResponseInvalidException(String message) {
		super(message);
	}

	public AiResponseInvalidException(String message, Throwable cause) {
		super(message, cause);
	}
}