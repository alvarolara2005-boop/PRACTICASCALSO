package es.um.calso.dojoreservation.application;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import es.um.calso.dojoreservation.domain.model.Dojo;
import es.um.calso.dojoreservation.domain.model.Exercise;
import es.um.calso.dojoreservation.domain.model.Intensity;
import es.um.calso.dojoreservation.domain.model.Money;
import es.um.calso.dojoreservation.domain.model.PhysicalExercise;
import es.um.calso.dojoreservation.domain.model.RejectionReason;
import es.um.calso.dojoreservation.domain.model.TechnicalExercise;
import es.um.calso.dojoreservation.domain.model.TrainingLevel;
import es.um.calso.dojoreservation.domain.model.TrainingProposal;
import es.um.calso.dojoreservation.domain.model.TrainingSession;
import es.um.calso.dojoreservation.domain.model.Weapon;
import es.um.calso.dojoreservation.domain.port.DojoRepository;
import es.um.calso.dojoreservation.domain.port.ProposalRepository;

class RegisterProposalExercisesUseCaseTest {

	private DojoRepository dojoRepository;
	private ProposalRepository proposalRepository;
	private RegisterProposalUseCase useCase;

	@BeforeEach
	void initialise() {
		dojoRepository = mock(DojoRepository.class);
		proposalRepository = mock(ProposalRepository.class);
		useCase = new RegisterProposalUseCase(dojoRepository, proposalRepository);

		Dojo dojo = new Dojo("DOJO-01", "Dojo Central", Money.euros("40"),
				Set.of(new Weapon("BO"), new Weapon("KATANA")),
				Set.of(new TrainingSession("SES-001", 60, TrainingLevel.BEGINNER)));

		when(dojoRepository.findById("DOJO-01")).thenReturn(Optional.of(dojo));
	}

	@Test
	void testGivenDojoWithoutNunchakuWhenRegisterTechnicalExerciseRequiringNunchakuThenRejected() {
		// BDD-04
		List<Exercise> exercises = List.of(new TechnicalExercise(45, Set.of(new Weapon("NUNCHAKU"))));

		RegistrationResult result = useCase.register("DOJO-01", "SES-001", "PROP-TEC-004", 45, exercises);

		assertFalse(result.accepted());
	}

	@Test
	void testGivenDojoWithoutNunchakuWhenRegisterTechnicalExerciseRequiringNunchakuThenReasonRequiredWeaponUnavailable() {
		// BDD-04
		List<Exercise> exercises = List.of(new TechnicalExercise(45, Set.of(new Weapon("NUNCHAKU"))));

		RegistrationResult result = useCase.register("DOJO-01", "SES-001", "PROP-TEC-004", 45, exercises);

		assertEquals(RejectionReason.REQUIRED_WEAPON_UNAVAILABLE, result.rejectionReason().orElseThrow());
	}

	@Test
	void testGivenDojoWithoutNunchakuWhenRegisterTechnicalExerciseRequiringNunchakuThenNothingIsSaved() {
		// BDD-04
		List<Exercise> exercises = List.of(new TechnicalExercise(45, Set.of(new Weapon("NUNCHAKU"))));

		useCase.register("DOJO-01", "SES-001", "PROP-TEC-004", 45, exercises);

		verify(proposalRepository, never()).save(any());
	}

	@Test
	void testGivenBeginnerSessionWhenRegisterHighIntensityPhysicalExerciseThenRejected() {
		// BDD-05
		List<Exercise> exercises = List.of(new PhysicalExercise(45, Intensity.HIGH));

		RegistrationResult result = useCase.register("DOJO-01", "SES-001", "PROP-FIS-005", 45, exercises);

		assertFalse(result.accepted());
	}

	@Test
	void testGivenBeginnerSessionWhenRegisterHighIntensityPhysicalExerciseThenReasonIntensityNotAllowed() {
		// BDD-05
		List<Exercise> exercises = List.of(new PhysicalExercise(45, Intensity.HIGH));

		RegistrationResult result = useCase.register("DOJO-01", "SES-001", "PROP-FIS-005", 45, exercises);

		assertEquals(RejectionReason.INTENSITY_NOT_ALLOWED, result.rejectionReason().orElseThrow());
	}

	@Test
	void testGivenBeginnerSessionWhenRegisterHighIntensityPhysicalExerciseThenNothingIsSaved() {
		// BDD-05
		List<Exercise> exercises = List.of(new PhysicalExercise(45, Intensity.HIGH));

		useCase.register("DOJO-01", "SES-001", "PROP-FIS-005", 45, exercises);

		verify(proposalRepository, never()).save(any());
	}

	@Test
	void testGivenScheduledSessionWhenRegisterTechnicalAndPhysicalExercisesThenAccepted() {
		// BDD-05a
		RegistrationResult result = useCase.register("DOJO-01", "SES-001", "PROP-MIX-005A", 45,
				List.of(new TechnicalExercise(25, Set.of(new Weapon("BO"))), new PhysicalExercise(20, Intensity.LOW)));

		assertTrue(result.accepted());
	}

	@Test
	void testGivenScheduledSessionWhenRegisterTechnicalAndPhysicalExercisesThenSavesProposalWithTargetAndExercises() {
		// BDD-05a
		useCase.register("DOJO-01", "SES-001", "PROP-MIX-005A", 45,
				List.of(new TechnicalExercise(25, Set.of(new Weapon("BO"))), new PhysicalExercise(20, Intensity.LOW)));

		verify(proposalRepository).save(new TrainingProposal("DOJO-01", "SES-001", "PROP-MIX-005A", 45,
				List.of(new TechnicalExercise(25, Set.of(new Weapon("BO"))), new PhysicalExercise(20, Intensity.LOW))));
	}

	@Test
	void testGivenSessionWhenRegisterProposalOf50MinutesExercisesWithDurationSumming45ThenRejected() {
		// BDD-05b
		List<Exercise> exercises = List.of(new TechnicalExercise(25, Set.of(new Weapon("BO"))),
				new PhysicalExercise(20, Intensity.LOW));

		RegistrationResult result = useCase.register("DOJO-01", "SES-001", "PROP-MIX-005B", 50, exercises);

		assertFalse(result.accepted());
	}

	@Test
	void testGivenSessionWhenRegisterProposalOf50MinutesExercisesWithDurationSumming45ThenReasonExerciseDurationMissmatch() {
		// BDD-05b
		List<Exercise> exercises = List.of(new TechnicalExercise(25, Set.of(new Weapon("BO"))),
				new PhysicalExercise(20, Intensity.LOW));

		RegistrationResult result = useCase.register("DOJO-01", "SES-001", "PROP-MIX-005B", 50, exercises);

		assertEquals(RejectionReason.EXERCISE_DURATION_MISMATCH, result.rejectionReason().orElseThrow());
	}

	@Test
	void testGivenSessionWhenRegisterProposalOf50MinutesExercisesWithDurationSumming45ThenNothingIsSaved() {
		// BDD-05b
		List<Exercise> exercises = List.of(new TechnicalExercise(25, Set.of(new Weapon("BO"))),
				new PhysicalExercise(20, Intensity.LOW));

		useCase.register("DOJO-01", "SES-001", "PROP-MIX-005B", 50, exercises);

		verify(proposalRepository, never()).save(any());
	}

	@Test
	void testGivenSessionWhenRegisterProposalWithEmptyExercisesListThenRejected() {
		// BDD-05c
		List<Exercise> exercises = List.of();

		RegistrationResult result = useCase.register("DOJO-01", "SES-001", "PROP-MIX-005C", 45, exercises);

		assertFalse(result.accepted());
	}

	@Test
	void testGivenSessionWhenRegisterProposalWithEmptyExercisesListThenReasonExercisesRequired() {
		// BDD-05c
		List<Exercise> exercises = List.of();

		RegistrationResult result = useCase.register("DOJO-01", "SES-001", "PROP-MIX-005C", 45, exercises);

		assertEquals(RejectionReason.EXERCISES_REQUIRED, result.rejectionReason().orElseThrow());
	}

	@Test
	void testGivenSessionWhenRegisterProposalWithEmptyExercisesListThenNothingIsSaved() {
		// BDD-05c
		List<Exercise> exercises = List.of();

		useCase.register("DOJO-01", "SES-001", "PROP-MIX-005C", 45, exercises);

		verify(proposalRepository, never()).save(any());
	}

	@Test
	void testGivenSessionWhenRegisterProposalContainingExerciseWithInvalidDurationThenRejected() {
		// BDD-05d
		List<Exercise> exercises = List.of(new TechnicalExercise(0, Set.of(new Weapon("BO"))),
				new PhysicalExercise(45, Intensity.LOW));

		RegistrationResult result = useCase.register("DOJO-01", "SES-001", "PROP-MIX-005D", 45, exercises);

		assertFalse(result.accepted());
	}

	@Test
	void testGivenSessionWhenRegisterProposalContainingExerciseWithInvalidDurationThenInvalidExerciseDuration() {
		// BDD-05d
		List<Exercise> exercises = List.of(new TechnicalExercise(0, Set.of(new Weapon("BO"))),
				new PhysicalExercise(45, Intensity.LOW));

		RegistrationResult result = useCase.register("DOJO-01", "SES-001", "PROP-MIX-005D", 45, exercises);

		assertEquals(RejectionReason.INVALID_EXERCISE_DURATION, result.rejectionReason().orElseThrow());
	}

	@Test
	void testGivenSessionWhenRegisterProposalContainingExerciseWithInvalidDurationThenNothingIsSaved() {
		// BDD-05d
		List<Exercise> exercises = List.of(new TechnicalExercise(0, Set.of(new Weapon("BO"))),
				new PhysicalExercise(45, Intensity.LOW));

		useCase.register("DOJO-01", "SES-001", "PROP-MIX-005D", 45, exercises);

		verify(proposalRepository, never()).save(any());
	}

}
