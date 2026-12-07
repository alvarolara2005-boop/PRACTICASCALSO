package es.um.calso.dojoreservation.domain.port;

public class AiServiceUnavailableException extends RuntimeException {
	public AiServiceUnavailableException(String message) {
		super(message);
	}
}