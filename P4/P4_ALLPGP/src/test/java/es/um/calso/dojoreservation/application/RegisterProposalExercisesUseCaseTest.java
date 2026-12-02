package es.um.calso.dojoreservation.application;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;

import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import es.um.calso.dojoreservation.domain.model.Exercise;
import es.um.calso.dojoreservation.domain.model.Intensity;
import es.um.calso.dojoreservation.domain.model.PhysicalExercise;
import es.um.calso.dojoreservation.domain.model.RejectionReason;
import es.um.calso.dojoreservation.domain.model.TechnicalExercise;
import es.um.calso.dojoreservation.domain.model.TrainingProposal;
import es.um.calso.dojoreservation.domain.model.Weapon;
import es.um.calso.dojoreservation.domain.port.DojoRepository;
import es.um.calso.dojoreservation.domain.port.ProposalRepository;
import es.um.calso.dojoreservation.infrastructure.persistence.InMemoryDojoRepository;
import es.um.calso.dojoreservation.infrastructure.persistence.InMemoryProposalRepository;

public class RegisterProposalExercisesUseCaseTest {

	DojoRepository dojoRepository;
	ProposalRepository proposalRepository;
	RegisterProposalUseCase useCase;

	@BeforeEach
	void initialise() {
		dojoRepository = new InMemoryDojoRepository();
		proposalRepository = new InMemoryProposalRepository();

		useCase = new RegisterProposalUseCase(dojoRepository, proposalRepository);
	}

	@Test
	void testGivenScheduledSessionOnDojoWithBoAndKatanaWhenRegisterProposalWithTechnicalExerciseRequiringNunchakuThenRejected() {
		// BDD-04
		List<Exercise> exercises = List.of(new TechnicalExercise(45, Set.of(new Weapon("NUNCHAKU"))));

		RegistrationResult result = useCase.register("DOJO-01", "SES-001", "PROP-TEC-004", 45, exercises);

		assertFalse(result.accepted());
	}

	@Test
	void testGivenScheduledSessionOnDojoWithBoAndKatanaWhenRegisterProposalWithTechnicalExerciseRequiringNunchakuThenReasonRequiredWeaponUnavailable() {
		// BDD-04
		List<Exercise> exercises = List.of(new TechnicalExercise(45, Set.of(new Weapon("NUNCHAKU"))));

		RegistrationResult result = useCase.register("DOJO-01", "SES-001", "PROP-TEC-004", 45, exercises);

		assertEquals(RejectionReason.REQUIRED_WEAPON_UNAVAILABLE, result.rejectionReason().orElseThrow());
	}

	@Test
	void testGivenScheduledSessionOnDojoWithBoAndKatanaWhenRegisterProposalWithTechnicalExerciseRequiringNunchakuThenNotStored() {
		// BDD-04
		List<Exercise> exercises = List.of(new TechnicalExercise(45, Set.of(new Weapon("NUNCHAKU"))));

		useCase.register("DOJO-01", "SES-001", "PROP-TEC-004", 45, exercises);

		assertTrue(proposalRepository.findById("PROP-TEC-004").isEmpty());
	}

	@Test
	void testGivenRequiredWeaponUnavailableWhenRegisterThenProposalRepositoryIsNeverCalledToSave() {
		// BDD-04
		List<Exercise> exercises = List.of(new TechnicalExercise(45, Set.of(new Weapon("NUNCHAKU"))));

		ProposalRepository mockRepository = mock(ProposalRepository.class);
		RegisterProposalUseCase isolatedUseCase = new RegisterProposalUseCase(dojoRepository, mockRepository);

		isolatedUseCase.register("DOJO-01", "SES-001", "PROP-TEC-004", 45, exercises);

		verify(mockRepository, never()).save(any());
	}

	@Test
	void testGivenScheduledSessionOnDojoWithLevelBegginerWhenRegisterProposalWithPhysicalExerciseLevelHighThenRejected() {
		// BDD-05
		List<Exercise> exercises = List.of(new PhysicalExercise(45, Intensity.HIGH));

		RegistrationResult result = useCase.register("DOJO-01", "SES-001", "PROP-FIS-005", 45, exercises);

		assertFalse(result.accepted());
	}

	@Test
	void testGivenScheduledSessionOnDojoWithLevelBegginerWhenRegisterProposalWithPhysicalExerciseLevelHighThenReasonIntensityNotAllowed() {
		// BDD-05
		List<Exercise> exercises = List.of(new PhysicalExercise(45, Intensity.HIGH));

		RegistrationResult result = useCase.register("DOJO-01", "SES-001", "PROP-FIS-005", 45, exercises);

		assertEquals(RejectionReason.INTENSITY_NOT_ALLOWED, result.rejectionReason().orElseThrow());
	}
	
	@Test
	void testGivenScheduledSessionOnDojoWithLevelBegginerWhenRegisterProposalWithPhysicalExerciseLevelHighThenNotStored() {
		// BDD-05
		List<Exercise> exercises = List.of(new PhysicalExercise(45, Intensity.HIGH));

		useCase.register("DOJO-01", "SES-001", "PROP-FIS-005", 45, exercises);

		assertTrue(proposalRepository.findById("PROP-FIS-005").isEmpty());
	}

	@Test
	void testGivenScheduledSessionWhenRegisterProposalWithTechnicalAndPhysicalExercisesThenAccepted() {
		// BDD-05a
		List<Exercise> exercises = List.of(new TechnicalExercise(25, Set.of(new Weapon("BO"))),
				new PhysicalExercise(20, Intensity.LOW));

		RegistrationResult result = useCase.register("DOJO-01", "SES-001", "PROP-MIX-005A", 45, exercises);

		assertTrue(result.accepted());
	}

	@Test
	void testGivenScheduledSessionWhenRegisterProposalWithTechnicalAndPhysicalExercisesThenStoredWithExercises() {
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
