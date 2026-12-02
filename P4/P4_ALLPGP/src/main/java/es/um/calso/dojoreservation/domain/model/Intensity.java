package es.um.calso.dojoreservation.domain.model;

public enum Intensity {
	LOW, MEDIUM, HIGH;

	public boolean isHigherThan(Intensity other) {
		return this.compareTo(other) > 0;
	}
}
