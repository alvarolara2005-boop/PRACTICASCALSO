package es.um.calso.dojoreservation.infrastructure.ai;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import es.um.calso.dojoreservation.domain.model.*;
import es.um.calso.dojoreservation.domain.port.AiResponseInvalidError;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public final class AiProposalJsonParser {

	private static final String DURATION_MINUTES = "durationMinutes";
	private static final String EXERCISES = "exercises";
	
	private final ObjectMapper mapper;

	public AiProposalJsonParser(ObjectMapper mapper) {
		this.mapper = mapper;
	}

	public ParsedProposal parse(String rawJson) {
		try {
			JsonNode root = mapper.readTree(rawJson);
			if (root == null || !root.hasNonNull("proposalId") || !root.hasNonNull(DURATION_MINUTES)
					|| !root.has(EXERCISES) || !root.get(EXERCISES).isArray()) {
				throw new AiResponseInvalidError("Missing required fields");
			}
			String proposalId = root.get("proposalId").asText();
			int duration = root.get(DURATION_MINUTES).asInt();
			List<Exercise> exercises = new ArrayList<>();
			for (JsonNode ex : root.get(EXERCISES)) {
				exercises.add(parseExercise(ex));
			}
			return new ParsedProposal(proposalId, duration, exercises);
		} catch (AiResponseInvalidError e) {
			throw e;
		} catch (Exception e) {
			throw new AiResponseInvalidError("Malformed JSON", e);
		}
	}

	private Exercise parseExercise(JsonNode ex) {
		String type = ex.path("type").asText();
		int minutes = ex.path(DURATION_MINUTES).asInt();
		return switch (type) {
		case "TECHNICAL" -> new TechnicalExercise(minutes, weapons(ex.path("requiredWeapons")));
		case "PHYSICAL" -> new PhysicalExercise(minutes, Intensity.valueOf(ex.path("intensity").asText()));
		case "COMBINED" -> parseCombined(ex, minutes);
		default -> throw new AiResponseInvalidError("Unknown exercise type: " + type);
		};
	}

	private CombinedExercise parseCombined(JsonNode ex, int minutes) {
		JsonNode t = ex.path("technical");
		JsonNode p = ex.path("physical");
		TechnicalExercise tech = new TechnicalExercise(t.path(DURATION_MINUTES).asInt(),
				weapons(t.path("requiredWeapons")));
		PhysicalExercise phys = new PhysicalExercise(p.path(DURATION_MINUTES).asInt(),
				Intensity.valueOf(p.path("intensity").asText()));
		return new CombinedExercise(minutes, tech, phys);
	}

	private Set<Weapon> weapons(JsonNode node) {
		if (node == null || !node.isArray())
			return Set.of();
		List<Weapon> list = new ArrayList<>();
		node.forEach(w -> list.add(new Weapon(w.asText())));
		return list.stream().collect(Collectors.toUnmodifiableSet());
	}

	public record ParsedProposal(String proposalId, int durationMinutes, List<Exercise> exercises) {
	}
}