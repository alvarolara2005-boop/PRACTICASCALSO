package es.um.calso.dojoreservation.application;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import es.um.calso.dojoreservation.domain.model.Exercise;
import es.um.calso.dojoreservation.domain.model.Intensity;
import es.um.calso.dojoreservation.domain.model.PhysicalExercise;
import es.um.calso.dojoreservation.domain.model.TechnicalExercise;
import es.um.calso.dojoreservation.domain.model.TrainingProposal;
import es.um.calso.dojoreservation.domain.model.Weapon;
import es.um.calso.dojoreservation.domain.port.DojoRepository;
import es.um.calso.dojoreservation.domain.port.ProposalRepository;
import es.um.calso.dojoreservation.infrastructure.persistence.InMemoryDojoRepository;
import es.um.calso.dojoreservation.infrastructure.persistence.InMemoryProposalRepository;

public class RegisterProposalExercisesIntegrationTest {
	private DojoRepository dojoRepository;
	private ProposalRepository proposalRepository;
	private RegisterProposalUseCase useCase;

	@BeforeEach
	void initialise() {
		dojoRepository = new InMemoryDojoRepository();
		proposalRepository = new InMemoryProposalRepository();
		useCase = new RegisterProposalUseCase(dojoRepository, proposalRepository);
	}

	@Test
	void testGivenCatalogWhenRegisterExerciseRequiringNunchakuThenProposalIsNotRetrievable() {
		// BDD-04
		useCase.register("DOJO-01", "SES-001", "PROP-TEC-004", 45,
				List.of(new TechnicalExercise(45, Set.of(new Weapon("NUNCHAKU")))));

		assertTrue(proposalRepository.findById("PROP-TEC-004").isEmpty());
	}

	@Test
	void testGivenCatalogWhenRegisterHighIntensityForBeginnerThenProposalIsNotRetrievable() {
		// BDD-05
		useCase.register("DOJO-01", "SES-001", "PROP-FIS-005", 45, List.of(new PhysicalExercise(45, Intensity.HIGH)));

		assertTrue(proposalRepository.findById("PROP-FIS-005").isEmpty());
	}

	@Test
	void testGivenCatalogWhenRegisterMixedExercisesThenProposalIsRetrievableWithExercisesAndTarget() {
		// BDD-05a
		List<Exercise> exercises = List.of(new TechnicalExercise(25, Set.of(new Weapon("BO"))),
				new PhysicalExercise(20, Intensity.LOW));

		useCase.register("DOJO-01", "SES-001", "PROP-MIX-005A", 45, exercises);
		TrainingProposal proposal = proposalRepository.findById("PROP-MIX-005A").orElseThrow();

		assertEquals("DOJO-01", proposal.dojoId());
		assertEquals("SES-001", proposal.sessionId());
		assertEquals(45, proposal.durationMinutes());
		assertEquals(exercises, proposal.exercises());
	}

}
