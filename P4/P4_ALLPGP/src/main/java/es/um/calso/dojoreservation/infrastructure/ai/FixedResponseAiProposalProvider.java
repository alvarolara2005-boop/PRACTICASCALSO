package es.um.calso.dojoreservation.infrastructure.ai;

import es.um.calso.dojoreservation.domain.port.AiProposalProvider;
import es.um.calso.dojoreservation.domain.port.AiServiceUnavailableException;

public final class FixedResponseAiProposalProvider implements AiProposalProvider {

	private final String response;
	private final boolean unavailable;

	private FixedResponseAiProposalProvider(String response, boolean unavailable) {
		this.response = response;
		this.unavailable = unavailable;
	}

	public static FixedResponseAiProposalProvider returning(String json) {
		return new FixedResponseAiProposalProvider(json, false);
	}

	public static FixedResponseAiProposalProvider unavailable() {
		return new FixedResponseAiProposalProvider(null, true);
	}

	@Override
	public String requestProposal(String dojoId, String sessionId) {
		if (unavailable)
			throw new AiServiceUnavailableException("Provider unavailable");
		return response;
	}
}