package es.um.calso.dojoreservation.domain.model;

import java.util.Objects;

public record CombinedExercise(int durationMinutes, TechnicalExercise technical, PhysicalExercise physical)
		implements Exercise {

	public CombinedExercise {
		Objects.requireNonNull(technical, "Technical component is required");
		Objects.requireNonNull(physical, "Physical component is required");
		if (technical.durationMinutes() <= 0 || physical.durationMinutes() <= 0) {
			throw new IllegalArgumentException("Component durations must be positive");
		}
		if (technical.durationMinutes() + physical.durationMinutes() != durationMinutes) {
			throw new IllegalArgumentException("Combined duration must equal the sum of its components");
		}
	}

	/**
	 * Cada componente debe ocupar entre el 40 % y el 60 % del total (ambos
	 * incluidos).
	 */
	public boolean isBalanced() {
		int total = durationMinutes;
		return 5 * technical.durationMinutes() >= 2 * total && 5 * physical.durationMinutes() >= 2 * total;
	}
}