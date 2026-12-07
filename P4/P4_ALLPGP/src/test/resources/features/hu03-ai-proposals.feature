Feature: Request and evaluate AI suggested proposals

  Scenario: BDD-06 - Accept a valid AI proposal for the selected session
    Given dojo "DOJO-01" has the scheduled session "SES-001"
    And the AI provider returns a valid proposal "PROP-IA-001"
    When the sensei requests an AI proposal for session "SES-001"
    Then the proposal is accepted
    And AI proposal "PROP-IA-001" can be retrieved for dojo "DOJO-01" and session "SES-001"

  Scenario: BDD-07 - Reject AI proposal exceeding available duration even if intensity invalid
    Given dojo "DOJO-01" has the scheduled session "SES-001"
    And the AI provider returns a proposal exceeding the session duration
    When the sensei requests an AI proposal for session "SES-001"
    Then the proposal is rejected with reason "PROPOSAL_EXCEEDS_AVAILABLE_DURATION"
    And no AI proposal is registered

  Scenario: BDD-08 - Reject malformed AI response
    Given dojo "DOJO-01" has the scheduled session "SES-001"
    And the AI provider returns a malformed JSON
    When the sensei requests an AI proposal for session "SES-001"
    Then the proposal is rejected with reason "EXTERNAL_RESPONSE_INVALID"
    And no AI proposal is registered

  Scenario: BDD-09 - Reject when AI provider unavailable
    Given dojo "DOJO-01" has the scheduled session "SES-001"
    And the AI provider is unavailable
    When the sensei requests an AI proposal for session "SES-001"
    Then the proposal is rejected with reason "AI_SERVICE_UNAVAILABLE"
    And no AI proposal is registered

  Scenario Outline: BDD-10/11/12 - Evaluate combined exercise
    Given dojo "DOJO-01" has the scheduled session "SES-001"
    And the AI provider returns a combined exercise requiring <weapons> with intensity <intensity>
    When the sensei requests an AI proposal for session "SES-001"
    Then the proposal is <outcome> with reason "<reason>"

    Examples:
      | weapons   | intensity | outcome  | reason                       |
      | BO        | LOW       | accepted |                              |
      | NUNCHAKU  | LOW       | rejected | REQUIRED_WEAPON_UNAVAILABLE  |
      | BO        | HIGH      | rejected | INTENSITY_NOT_ALLOWED        |

  Scenario: BDD-13d - Reject unbalanced combined exercise 11/19
    Given dojo "DOJO-01" has the scheduled session "SES-001"
    And the AI provider returns a combined exercise with technical 11 and physical 19 minutes
    When the sensei requests an AI proposal for session "SES-001"
    Then the proposal is rejected with reason "COMBINED_EXERCISE_UNBALANCED"
    And no AI proposal is registered