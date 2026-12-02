package es.um.calso.dojoreservation.domain.model;

/** Nivel previamente asignado al grupo de una sesión programada. */
public enum TrainingLevel {
	BEGINNER(Intensity.LOW), INTERMEDIATE(Intensity.MEDIUM), ADVANCED(Intensity.HIGH);

	private final Intensity maxAllowedIntensity;

	TrainingLevel(Intensity maxAllowedIntensity) {
		this.maxAllowedIntensity = maxAllowedIntensity;
	}

	public boolean allows(Intensity intensity) {
		return !intensity.isHigherThan(maxAllowedIntensity);
	}
}