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
	void testGiven15And15WhenCheckBalanceThenBalanced() {
		assertTrue(combined(15, 15).isBalanced());
	}

	@Test
	void testGiven12And18WhenCheckBalanceThenBalancedAt40Limit() {
		assertTrue(combined(12, 18).isBalanced());
	}

	@Test
	void testGiven18And12WhenCheckBalanceThenBalancedAt60Limit() {
		assertTrue(combined(18, 12).isBalanced());
	}

	@Test
	void testGiven11And19WhenCheckBalanceThenUnbalanced() {
		assertFalse(combined(11, 19).isBalanced());
	}

	@Test
	void testGiven19And11WhenCheckBalanceThenUnbalanced() {
		assertFalse(combined(19, 11).isBalanced());
	}

	@Test
	void testGivenCombinedDurationNotEqualToSumWhenConstructThenRejected() {
		assertThrows(IllegalArgumentException.class, () -> new CombinedExercise(30,
				new TechnicalExercise(10, Set.of(new Weapon("BO"))), new PhysicalExercise(15, Intensity.LOW)));
	}

	@Test
	void testGivenZeroComponentWhenConstructThenRejected() {
		assertThrows(IllegalArgumentException.class, () -> new CombinedExercise(15,
				new TechnicalExercise(0, Set.of(new Weapon("BO"))), new PhysicalExercise(15, Intensity.LOW)));
	}
}