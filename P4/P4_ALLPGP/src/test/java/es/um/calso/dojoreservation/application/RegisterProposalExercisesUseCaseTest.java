package es.um.calso.dojoreservation.application;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import es.um.calso.dojoreservation.domain.model.Exercise;
import es.um.calso.dojoreservation.domain.model.Intensity;
import es.um.calso.dojoreservation.domain.model.PhysicalExercise;
import es.um.calso.dojoreservation.domain.model.TechnicalExercise;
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
	void testGivenScheduledSessionWhenRegisterProposalWithTechnicalAndPhysicalExercisesThenAccepted() {
		// BDD-05a
		List<Exercise> exercises = List.of(new TechnicalExercise(25, Set.of(new Weapon("BO"))),
				new PhysicalExercise(20, Intensity.LOW));

		RegistrationResult result = useCase.register("DOJO-01", "SES-001", "PROP-MIX-005A", 45, exercises);

		assertTrue(result.accepted());
	}

}
