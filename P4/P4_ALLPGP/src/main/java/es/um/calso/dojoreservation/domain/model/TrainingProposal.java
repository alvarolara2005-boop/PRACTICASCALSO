package es.um.calso.dojoreservation.domain.model;

import java.util.List;

public record TrainingProposal(String dojoId, String sessionId, String proposalId, int durationMinutes, List<Exercise> exercises) {
}
