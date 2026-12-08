package es.um.calso.dojoreservation.domain.port;

public class AiResponseInvalidError extends RuntimeException {

	public AiResponseInvalidError(String message) {
		super(message);
	}

	public AiResponseInvalidError(String message, Throwable cause) {
		super(message, cause);
	}
}