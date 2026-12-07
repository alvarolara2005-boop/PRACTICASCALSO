package es.um.calso.dojoreservation.application;

import es.um.calso.dojoreservation.domain.model.*;
import es.um.calso.dojoreservation.domain.port.*;
import es.um.calso.dojoreservation.infrastructure.ai.AiProposalJsonParser;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

public class RequestAiProposalUseCase {

	private final DojoRepository dojoRepository;
	private final ProposalRepository proposalRepository;
	private final AiProposalProvider provider;
	private final AiProposalJsonParser parser;

	public RequestAiProposalUseCase(DojoRepository dojoRepository, ProposalRepository proposalRepository,
			AiProposalProvider provider, AiProposalJsonParser parser) {
		this.dojoRepository = dojoRepository;
		this.proposalRepository = proposalRepository;
		this.provider = provider;
		this.parser = parser;
	}

	public RegistrationResult request(String dojoId, String sessionId) {
		Dojo dojo = dojoRepository.findById(dojoId).orElseThrow();
		TrainingSession session = dojo.findSessionById(sessionId).orElseThrow();

		// 1. Obtener respuesta externa; errores del servicio -> AI_SERVICE_UNAVAILABLE
		String raw;
		try {
			raw = provider.requestProposal(dojoId, sessionId);
		} catch (AiServiceUnavailableException e) {
			return new RegistrationResult(false, Optional.of(RejectionReason.AI_SERVICE_UNAVAILABLE));
		}

		// 2. Parsear; respuesta inválida -> EXTERNAL_RESPONSE_INVALID
		AiProposalJsonParser.ParsedProposal parsed;
		try {
			parsed = parser.parse(raw);
		} catch (AiResponseInvalidException e) {
			return new RegistrationResult(false, Optional.of(RejectionReason.EXTERNAL_RESPONSE_INVALID));
		}

		// 3. Validar con las mismas reglas que una propuesta manual (prioridad
		// acordada)
		Optional<RejectionReason> reason = validate(dojo, session, parsed);
		if (reason.isPresent()) {
			return new RegistrationResult(false, reason);
		}

		proposalRepository.save(new TrainingProposal(dojoId, sessionId, parsed.proposalId(), parsed.durationMinutes(),
				parsed.exercises()));
		return new RegistrationResult(true, Optional.empty());
	}

	private Optional<RejectionReason> validate(Dojo dojo, TrainingSession session,
			AiProposalJsonParser.ParsedProposal parsed) {
		List<Exercise> exercises = parsed.exercises();

		// (1) duración global
		if (parsed.durationMinutes() > session.maximumDurationMinutes()) {
			return Optional.of(RejectionReason.PROPOSAL_EXCEEDS_AVAILABLE_DURATION);
		}
		if (parsed.durationMinutes() <= 0) {
			return Optional.of(RejectionReason.INVALID_PROPOSAL_DURATION);
		}
		// (2) lista no vacía
		if (exercises.isEmpty()) {
			return Optional.of(RejectionReason.EXERCISES_REQUIRED);
		}
		// (3) duraciones individuales positivas
		for (Exercise e : exercises) {
			if (durationOf(e) <= 0) {
				return Optional.of(RejectionReason.INVALID_EXERCISE_DURATION);
			}
		}
		// (4) suma
		int total = exercises.stream().mapToInt(this::durationOf).sum();
		if (total != parsed.durationMinutes()) {
			return Optional.of(RejectionReason.EXERCISE_DURATION_MISMATCH);
		}
		// (5) equilibrio de combinados
		for (Exercise e : exercises) {
			if (e instanceof CombinedExercise ce && !ce.isBalanced()) {
				return Optional.of(RejectionReason.COMBINED_EXERCISE_UNBALANCED);
			}
		}
		// (6) intensidad
		Intensity maxIntensity = exercises.stream().filter(PhysicalExercise.class::isInstance)
				.map(PhysicalExercise.class::cast).map(PhysicalExercise::intensity).max(Intensity::compareTo)
				.orElse(Intensity.LOW);

		// también los componentes físicos de los combinados
		Intensity maxCombinedIntensity = exercises.stream().filter(CombinedExercise.class::isInstance)
				.map(CombinedExercise.class::cast).map(c -> c.physical().intensity()).max(Intensity::compareTo)
				.orElse(Intensity.LOW);

		Intensity overall = maxIntensity.compareTo(maxCombinedIntensity) >= 0 ? maxIntensity : maxCombinedIntensity;
		if (!session.level().allows(overall)) {
			return Optional.of(RejectionReason.INTENSITY_NOT_ALLOWED);
		}
		// (7) armas (técnicas y componentes técnicas de combinados)
		Set<Weapon> required = exercises.stream().flatMap(e -> requiredWeaponsOf(e).stream())
				.collect(Collectors.toSet());
		if (!dojo.weapons().containsAll(required)) {
			return Optional.of(RejectionReason.REQUIRED_WEAPON_UNAVAILABLE);
		}
		return Optional.empty();
	}

	private int durationOf(Exercise e) {
		if (e instanceof TechnicalExercise te)
			return te.durationMinutes();
		if (e instanceof PhysicalExercise pe)
			return pe.durationMinutes();
		if (e instanceof CombinedExercise ce)
			return ce.durationMinutes();
		throw new IllegalArgumentException("Unknown exercise type");
	}

	private Set<Weapon> requiredWeaponsOf(Exercise e) {
		if (e instanceof TechnicalExercise te)
			return te.weapons();
		if (e instanceof CombinedExercise ce)
			return ce.technical().weapons();
		return Set.of();
	}
}