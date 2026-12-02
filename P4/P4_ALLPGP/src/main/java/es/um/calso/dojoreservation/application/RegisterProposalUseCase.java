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

		if (durationMinutes > session.maximumDurationMinutes()) {
			return new RegistrationResult(false, Optional.of(RejectionReason.PROPOSAL_EXCEEDS_AVAILABLE_DURATION));
		} else if (durationMinutes == 0) {
			return new RegistrationResult(false, Optional.of(RejectionReason.INVALID_PROPOSAL_DURATION));
		}

		// Comprobar si falta algún arma requerida para algún ejercicio

		Set<Weapon> requiredWeapons = exercises.stream().filter(TechnicalExercise.class::isInstance)
				.map(TechnicalExercise.class::cast).flatMap(e -> e.weapons().stream()).collect(Collectors.toSet());

		if (!dojo.weapons().containsAll(requiredWeapons)) {
			return new RegistrationResult(false, Optional.of(RejectionReason.REQUIRED_WEAPON_UNAVAILABLE));
		}

		// Comprobar si la intensidad está permitida

		Intensity maxIntensity = exercises.stream().filter(PhysicalExercise.class::isInstance)
				.map(PhysicalExercise.class::cast).map(e -> e.intensity()).max(Comparator.naturalOrder()).orElseThrow();

		if (!session.level().allows(maxIntensity)) {
			return new RegistrationResult(false, Optional.of(RejectionReason.INTENSITY_NOT_ALLOWED));
		}

		// Registrar la propuesta y retornar resultado de la operación

		proposalRepository.save(new TrainingProposal(dojoId, sessionId, proposalId, durationMinutes, exercises));

		return new RegistrationResult(true, Optional.empty());
	}

}
