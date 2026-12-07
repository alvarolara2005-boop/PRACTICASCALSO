package es.um.calso.dojoreservation.acceptance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import es.um.calso.dojoreservation.application.RegisterProposalUseCase;
import es.um.calso.dojoreservation.application.RegistrationResult;
import es.um.calso.dojoreservation.domain.model.Dojo;
import es.um.calso.dojoreservation.domain.model.Exercise;
import es.um.calso.dojoreservation.domain.model.Intensity;
import es.um.calso.dojoreservation.domain.model.PhysicalExercise;
import es.um.calso.dojoreservation.domain.model.TechnicalExercise;
import es.um.calso.dojoreservation.domain.model.TrainingProposal;
import es.um.calso.dojoreservation.domain.model.TrainingSession;
import es.um.calso.dojoreservation.domain.model.Weapon;
import es.um.calso.dojoreservation.domain.port.DojoRepository;
import es.um.calso.dojoreservation.domain.port.ProposalRepository;
import es.um.calso.dojoreservation.infrastructure.persistence.InMemoryDojoRepository;
import es.um.calso.dojoreservation.infrastructure.persistence.InMemoryProposalRepository;
import io.cucumber.java.DataTableType;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ProposalSteps {

	// Hacemos estas variables accesibles desde AiProposalSteps
	public static DojoRepository dojoRepository = new InMemoryDojoRepository();
	public static ProposalRepository proposalRepository = new InMemoryProposalRepository();
	public static RegisterProposalUseCase useCase = new RegisterProposalUseCase(dojoRepository, proposalRepository);

	public static String dojoId;
	public static RegistrationResult result;

	@Given("dojo {string} has the scheduled session {string}")
	public void dojo_has_the_scheduled_session(String dojoId, String sessionId) {
		Dojo dojo = dojoRepository.findById(dojoId).orElseThrow();
		dojo.findSessionById(sessionId).orElseThrow();
		ProposalSteps.dojoId = dojoId;
	}

	@Given("session {string} of dojo {string} has a maximum duration of {int} minutes")
	public void session_of_dojo_has_a_maximum_duration_of_minutes(String sessionId, String dojoId,
			Integer durationMinutes) {
		Dojo dojo = dojoRepository.findById(dojoId).orElseThrow();
		TrainingSession session = dojo.findSessionById(sessionId).orElseThrow();
		ProposalSteps.dojoId = dojoId;

		assertEquals(durationMinutes, session.maximumDurationMinutes());
	}

	@Given("session {string} of dojo {string} is of level {string}")
	public void session_of_dojo_is_of_level(String sessionId, String dojoId, String level) {
		Dojo dojo = dojoRepository.findById(dojoId).orElseThrow();
		TrainingSession session = dojo.findSessionById(sessionId).orElseThrow();
		ProposalSteps.dojoId = dojoId;

		assertEquals(level, session.level().toString());
	}

	@Given("dojo {string} has weapon {string}")
	public void dojo_has_weapon(String dojoId, String weapon) {
		Dojo dojo = dojoRepository.findById(dojoId).orElseThrow();
		ProposalSteps.dojoId = dojoId;

		assertTrue(dojo.weapons().stream().anyMatch(w -> w.name().equals(weapon)));
	}

	@When("the sensei registers proposal {string} of {int} minutes for session {string}")
	public void the_sensei_registers_proposal_of_minutes_for_session(String proposalId, int durationMinutes,
			String sessionId) {
		result = useCase.register(dojoId, sessionId, proposalId, durationMinutes);
	}

	@When("the sensei registers proposal {string} of {int} minutes for session {string} with exercises:")
	public void the_sensei_registers_proposal_of_minutes_for_session_with_exercises(String proposalId,
			Integer durationMinutes, String sessionId, List<Exercise> exercises) {
		result = useCase.register(dojoId, sessionId, proposalId, durationMinutes, exercises);
	}

	@Then("the proposal is accepted")
	public void the_proposal_is_accepted() {
		assertTrue(result.accepted());
	}

	@Then("proposal {string} can be retrieved with {int} minutes for dojo {string} and session {string}")
	public void proposal_can_be_retrieved_with_minutes_for_dojo_and_session(String proposalId, int durationMinutes,
			String dojoId, String sessionId) {
		TrainingProposal proposal = proposalRepository.findById(proposalId).orElseThrow();

		assertEquals(proposalId, proposal.proposalId());
		assertEquals(durationMinutes, proposal.durationMinutes());
		assertEquals(dojoId, proposal.dojoId());
		assertEquals(sessionId, proposal.sessionId());
	}

	@Then("the proposal is rejected with reason {string}")
	public void the_proposal_is_rejected_with_reason(String rejectionReason) {
		assertFalse(result.accepted());
		assertFalse(result.rejectionReason().isEmpty());
		assertEquals(rejectionReason, result.rejectionReason().orElseThrow().toString());
	}

	@Then("proposal {string} is not registered")
	public void proposal_is_not_registered(String proposalId) {
		assertTrue(proposalRepository.findById(proposalId).isEmpty());
	}

	@Then("proposal {string} has exercises:")
	public void proposal_has_exercises(String proposalId, List<Exercise> exercises) {
		assertEquals(exercises, proposalRepository.findById(proposalId).orElseThrow().exercises());
	}

	@DataTableType
	public Exercise exercise(Map<String, String> row) {
		int minutes = Integer.parseInt(row.get("minutes"));
		return switch (row.get("type")) {
		case "TECHNICAL" -> new TechnicalExercise(minutes, weaponsOf(row.get("weapons")));
		case "PHYSICAL" -> new PhysicalExercise(minutes, Intensity.valueOf(row.get("intensity")));
		default -> throw new IllegalArgumentException("Unknown exercise type: " + row.get("type"));
		};
	}

	private Set<Weapon> weaponsOf(String weapons) {
		if (weapons == null || weapons.isBlank()) {
			return Set.of();
		}

		return Arrays.stream(weapons.split(",")).map(String::trim).map(Weapon::new).collect(Collectors.toSet());
	}
}