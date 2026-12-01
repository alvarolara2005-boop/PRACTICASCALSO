package es.um.calso.dojoreservation.domain.model;

import java.util.Set;

public record TechnicalExercise(int durationMinutes, Set<Weapon> weapons) implements Exercise {
}
