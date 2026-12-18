package es.um.calso.dojoreservation.domain.model;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Set;
import org.junit.jupiter.api.Test;

class CombinedExerciseTest {

	private CombinedExercise combined(int tech, int phys) {
		return new CombinedExercise(tech + phys, new TechnicalExercise(tech, Set.of(new Weapon("BO"))),
				new PhysicalExercise(phys, Intensity.LOW));
	}

	@Test
	void testGivenTechnicalAndPhysicalEqualWhenCheckBalanceThenBalanced() { // Antes 15/15
		assertTrue(combined(15, 15).isBalanced());
	}

	@Test
	void testGivenTechnicalBelowLimitWhenCheckBalanceThenBalanced() { // Antes 12/18
		assertTrue(combined(12, 18).isBalanced());
	}

	@Test
	void testGivenPhysicalBelowLimitWhenCheckBalanceThenBalanced() { // Antes 18/12
		assertTrue(combined(18, 12).isBalanced());
	}

	@Test
	void testGivenTechnicalUnbalancedWhenCheckBalanceThenUnbalanced() { // Antes 11/19
		assertFalse(combined(11, 19).isBalanced());
	}

	@Test
	void testGivenPhysicalUnbalancedWhenCheckBalanceThenUnbalanced() { // Antes 19/11
		assertFalse(combined(19, 11).isBalanced());
	}

	@Test
	void testGivenCombinedDurationNotEqualToSumWhenConstructThenRejected() {
		TechnicalExercise tExercise = new TechnicalExercise(10, Set.of(new Weapon("BO")));
		PhysicalExercise pExercise = new PhysicalExercise(15, Intensity.LOW);
		
		assertThrows(IllegalArgumentException.class, () -> new CombinedExercise(30, tExercise, pExercise));
	}

	@Test
	void testGivenZeroComponentWhenConstructThenRejected() {
		TechnicalExercise tExercise = new TechnicalExercise(0, Set.of(new Weapon("BO")));
		PhysicalExercise pExercise = new PhysicalExercise(15, Intensity.LOW);

		assertThrows(IllegalArgumentException.class, () -> new CombinedExercise(15, tExercise, pExercise));
	}
}