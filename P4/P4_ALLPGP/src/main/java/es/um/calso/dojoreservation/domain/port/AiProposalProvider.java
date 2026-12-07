package es.um.calso.dojoreservation.domain.port;

public interface AiProposalProvider {
	/**
	 * Devuelve el JSON crudo del proveedor para la sesión indicada. Puede lanzar
	 * {@link AiServiceUnavailableException} si el servicio no responde.
	 */
	String requestProposal(String dojoId, String sessionId);
}