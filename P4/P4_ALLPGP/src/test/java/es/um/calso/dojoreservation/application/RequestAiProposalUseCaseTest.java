package es.um.calso.dojoreservation.application;

import static org.junit.jupiter.api.Assertions.*;
import com.fasterxml.jackson.databind.ObjectMapper;
import es.um.calso.dojoreservation.domain.model.*;
import es.um.calso.dojoreservation.domain.port.*;
import es.um.calso.dojoreservation.infrastructure.ai.*;
import es.um.calso.dojoreservation.infrastructure.persistence.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class RequestAiProposalUseCaseTest {

	private DojoRepository dojoRepository;
	private ProposalRepository proposalRepository;
	private AiProposalJsonParser parser;
	private RequestAiProposalUseCase useCase;
	private AiProposalProvider provider;

	@BeforeEach
	void init() {
		dojoRepository = new InMemoryDojoRepository();
		proposalRepository = new InMemoryProposalRepository();
		parser = new AiProposalJsonParser(new ObjectMapper());
	}

	private void withProvider(String json) {
		provider = FixedResponseAiProposalProvider.returning(json);
		useCase = new RequestAiProposalUseCase(dojoRepository, proposalRepository, provider, parser);
	}

	@Test
	void testGivenValidJsonWhenRequestThenAcceptedAndRetrievable() {
		withProvider("""
				{"proposalId":"P1","durationMinutes":45,"exercises":[
				  {"type":"TECHNICAL","description":"x","durationMinutes":25,"requiredWeapons":["BO"]},
				  {"type":"PHYSICAL","description":"y","durationMinutes":20,"intensity":"LOW"}]}
				""");
		RegistrationResult r = useCase.request("DOJO-01", "SES-001");
		assertTrue(r.accepted());
		TrainingProposal p = proposalRepository.findById("P1").orElseThrow();
		assertEquals("DOJO-01", p.dojoId());
		assertEquals("SES-001", p.sessionId());
	}

	@Test
	void testGivenMalformedJsonWhenRequestThenExternalResponseInvalid() {
		withProvider("{\"proposalId\":\"P1\",\"durationMinutes\":30, {\"type\":\"COMBINED\"}}");
		RegistrationResult r = useCase.request("DOJO-01", "SES-001");
		assertEquals(RejectionReason.EXTERNAL_RESPONSE_INVALID, r.rejectionReason().orElseThrow());
	}

	@Test
	void testGivenProviderUnavailableWhenRequestThenAiServiceUnavailable() {
		provider = FixedResponseAiProposalProvider.unavailable();
		useCase = new RequestAiProposalUseCase(dojoRepository, proposalRepository, provider, parser);
		RegistrationResult r = useCase.request("DOJO-01", "SES-001");
		assertEquals(RejectionReason.AI_SERVICE_UNAVAILABLE, r.rejectionReason().orElseThrow());
	}

	@Test
	void testGivenUnbalancedCombinedWhenRequestThenCombinedUnbalanced() {
		withProvider("""
				{"proposalId":"P3","durationMinutes":30,"exercises":[{
				  "type":"COMBINED","description":"c","durationMinutes":30,
				  "technical":{"description":"t","durationMinutes":11,"requiredWeapons":["BO"]},
				  "physical":{"description":"p","durationMinutes":19,"intensity":"LOW"}}]}
				""");
		RegistrationResult r = useCase.request("DOJO-01", "SES-001");
		assertEquals(RejectionReason.COMBINED_EXERCISE_UNBALANCED, r.rejectionReason().orElseThrow());
		assertTrue(proposalRepository.findById("P3").isEmpty());
	}

	@Test
	void testGivenExceedingProposalWhenRequestThenExceedsDuration() {
		withProvider("""
				{"proposalId":"P4","durationMinutes":75,"exercises":[
				  {"type":"PHYSICAL","description":"x","durationMinutes":75,"intensity":"HIGH"}]}
				""");
		RegistrationResult r = useCase.request("DOJO-01", "SES-001");
		assertEquals(RejectionReason.PROPOSAL_EXCEEDS_AVAILABLE_DURATION, r.rejectionReason().orElseThrow());
	}
}