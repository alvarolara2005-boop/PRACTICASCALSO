package es.um.calso.dojoreservation.infrastructure.ai;

import static org.junit.jupiter.api.Assertions.*;
import com.fasterxml.jackson.databind.ObjectMapper;
import es.um.calso.dojoreservation.domain.model.*;
import es.um.calso.dojoreservation.domain.port.AiResponseInvalidException;
import org.junit.jupiter.api.Test;

class AiProposalJsonParserTest {

	private final AiProposalJsonParser parser = new AiProposalJsonParser(new ObjectMapper());

	@Test
	void testGivenValidJsonWhenParseThenExercisesExtracted() {
		String json = """
				{"proposalId":"P1","durationMinutes":45,"exercises":[
				  {"type":"TECHNICAL","description":"x","durationMinutes":25,"requiredWeapons":["BO"]},
				  {"type":"PHYSICAL","description":"y","durationMinutes":20,"intensity":"LOW"}]}
				""";
		var parsed = parser.parse(json);
		assertEquals("P1", parsed.proposalId());
		assertEquals(45, parsed.durationMinutes());
		assertEquals(2, parsed.exercises().size());
	}

	@Test
	void testGivenMalformedJsonWhenParseThenInvalidResponse() {
		String json = "{\"proposalId\":\"P1\",\"durationMinutes\":30, {\"type\":\"COMBINED\"}}";
		assertThrows(AiResponseInvalidException.class, () -> parser.parse(json));
	}

	@Test
	void testGivenCombinedJsonWhenParseThenCombinedExerciseExtracted() {
		String json = """
				{"proposalId":"P2","durationMinutes":30,"exercises":[{
				  "type":"COMBINED","description":"c","durationMinutes":30,
				  "technical":{"description":"t","durationMinutes":15,"requiredWeapons":["BO"]},
				  "physical":{"description":"p","durationMinutes":15,"intensity":"LOW"}}]}
				""";
		var parsed = parser.parse(json);
		assertInstanceOf(CombinedExercise.class, parsed.exercises().get(0));
	}
}