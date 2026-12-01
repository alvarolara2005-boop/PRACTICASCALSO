package es.um.calso.dojoreservation.domain.model;

public record PhysicalExercise(int durationMinutes, Intensity intensity) implements Exercise {
}
