package es.um.calso.dojoreservation.application;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import es.um.calso.dojoreservation.domain.model.Dojo;
import es.um.calso.dojoreservation.domain.model.Exercise;
import es.um.calso.dojoreservation.domain.model.Intensity;
import es.um.calso.dojoreservation.domain.model.PhysicalExercise;
import es.um.calso.dojoreservation.domain.model.RejectionReason;
import es.um.calso.dojoreservation.domain.model.TechnicalExercise;
import es.um.calso.dojoreservation.domain.model.TrainingProposal;
import es.um.calso.dojoreservation.domain.model.TrainingSession;
import es.um.calso.dojoreservation.domain.model.Weapon;
import es.um.calso.dojoreservation.domain.port.DojoRepository;
import es.um.calso.dojoreservation.domain.port.ProposalRepository;

public class RegisterProposalUseCase {

	private final DojoRepository dojoRepository;
	private final ProposalRepository proposalRepository;

	public RegisterProposalUseCase(DojoRepository dojoRepository, ProposalRepository proposalRepository) {
		this.dojoRepository = dojoRepository;
		this.proposalRepository = proposalRepository;
	}

	public RegistrationResult register(String dojoId, String sessionId, String proposalId, int durationMinutes) {
		Dojo dojo = dojoRepository.findById(dojoId).orElseThrow();
		TrainingSession session = dojo.findSessionById(sessionId).orElseThrow();

		if (durationMinutes > session.maximumDurationMinutes()) {
			return new RegistrationResult(false, Optional.of(RejectionReason.PROPOSAL_EXCEEDS_AVAILABLE_DURATION));
		} else if (durationMinutes == 0) {
			return new RegistrationResult(false, Optional.of(RejectionReason.INVALID_PROPOSAL_DURATION));
		}

		proposalRepository.save(new TrainingProposal(dojoId, sessionId, proposalId, durationMinutes, List.of()));

		return new RegistrationResult(true, Optional.empty());
	}

	public RegistrationResult register(String dojoId, String sessionId, String proposalId, int durationMinutes,
			List<Exercise> exercises) {
		Dojo dojo = dojoRepository.findById(dojoId).orElseThrow();
		TrainingSession session = dojo.findSessionById(sessionId).orElseThrow();

		// 1. Comprobar si la duración de la propuesta excede la duración disponible en
		// la sesión

		if (durationMinutes > session.maximumDurationMinutes()) {
			return new RegistrationResult(false, Optional.of(RejectionReason.PROPOSAL_EXCEEDS_AVAILABLE_DURATION));
		}

		// 1. Comprobar que la duración de la propuesta no es 0

		if (durationMinutes == 0) {
			return new RegistrationResult(false, Optional.of(RejectionReason.INVALID_PROPOSAL_DURATION));
		}

		// 2. Comprobar que la lista de ejercicios no está vacía

		if (exercises.isEmpty()) {
			return new RegistrationResult(false, Optional.of(RejectionReason.EXERCISES_REQUIRED));
		}

		// 3. Comprobar que las duraciones de todos los ejercicios son mayores que 0

		boolean containsInvalidDuration = containsInvalidDuration(exercises);

		if (containsInvalidDuration) {
			return new RegistrationResult(false, Optional.of(RejectionReason.INVALID_EXERCISE_DURATION));
		}

		// 4. Comrpobar si la suma de las duraciones de todos los ejercicios coinciden
		// con la duración total

		int totalDuration = getTotalDuration(exercises);

		if (durationMinutes != totalDuration) {
			return new RegistrationResult(false, Optional.of(RejectionReason.EXERCISE_DURATION_MISMATCH));
		}

		// 5. Comprobar si falta algún arma requerida para algún ejercicio de la sesión

		Set<Weapon> requiredWeapons = exercises.stream().filter(TechnicalExercise.class::isInstance)
				.map(TechnicalExercise.class::cast).flatMap(e -> e.weapons().stream()).collect(Collectors.toSet());

		if (!dojo.weapons().containsAll(requiredWeapons)) {
			return new RegistrationResult(false, Optional.of(RejectionReason.REQUIRED_WEAPON_UNAVAILABLE));
		}

		// 5. Comprobar si la intensidad está permitida en la sesión

		Intensity maxIntensity = exercises.stream().filter(PhysicalExercise.class::isInstance)
				.map(PhysicalExercise.class::cast).map(e -> e.intensity()).max(Comparator.naturalOrder()).orElseThrow();

		if (!session.level().allows(maxIntensity)) {
			return new RegistrationResult(false, Optional.of(RejectionReason.INTENSITY_NOT_ALLOWED));
		}

		// Registrar la propuesta y retornar resultado de la operación

		proposalRepository.save(new TrainingProposal(dojoId, sessionId, proposalId, durationMinutes, exercises));

		return new RegistrationResult(true, Optional.empty());
	}

	private static boolean containsInvalidDuration(List<Exercise> exercises) {
		boolean containsInvalidDuration = false;

		for (Exercise e : exercises) {
			if ((e instanceof PhysicalExercise pe && pe.durationMinutes() <= 0)
					|| (e instanceof TechnicalExercise te && te.durationMinutes() <= 0)) {
				containsInvalidDuration = true;
			}
		}

		return containsInvalidDuration;
	}

	private static int getTotalDuration(List<Exercise> exercises) {
		int totalDuration = 0;

		for (Exercise e : exercises) {
			if (e instanceof PhysicalExercise pe) {
				totalDuration += pe.durationMinutes();
			} else if (e instanceof TechnicalExercise te) {
				totalDuration += te.durationMinutes();
			}
		}

		return totalDuration;
	}

}
