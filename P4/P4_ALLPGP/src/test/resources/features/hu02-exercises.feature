Feature: Register a detailed training proposal with exercises

  Scenario: BDD-04 - Reject a proposal that requires an unavailable weapon
    Given dojo "DOJO-01" has the scheduled session "SES-001"
    And session "SES-001" of dojo "DOJO-01" has a maximum duration of 60 minutes
    And dojo "DOJO-01" has weapon "BO"
    And dojo "DOJO-01" has weapon "KATANA"
    When the sensei registers proposal "PROP-TEC-004" of 45 minutes for session "SES-001" with exercises:
      | type      | minutes | weapons  | intensity |
      | TECHNICAL | 45      | NUNCHAKU |           |
    Then the proposal is rejected with reason "REQUIRED_WEAPON_UNAVAILABLE"
    And proposal "PROP-TEC-004" is not registered

  Scenario: BDD-05 - Reject a proposal that has a non allowed intensity
    Given dojo "DOJO-01" has the scheduled session "SES-001"
    And session "SES-001" of dojo "DOJO-01" has a maximum duration of 60 minutes
    And session "SES-001" of dojo "DOJO-01" is of level "BEGINNER"
    When the sensei registers proposal "PROP-FIS-005" of 45 minutes for session "SES-001" with exercises:
      | type     | minutes | weapons | intensity |
      | PHYSICAL | 45      |         | HIGH      |
    Then the proposal is rejected with reason "INTENSITY_NOT_ALLOWED"
    And proposal "PROP-FIS-005" is not registered

  Scenario: BDD-05a - Register a proposal with exercises
    Given dojo "DOJO-01" has the scheduled session "SES-001"
    And session "SES-001" of dojo "DOJO-01" has a maximum duration of 60 minutes
    And session "SES-001" of dojo "DOJO-01" is of level "BEGINNER"
    And dojo "DOJO-01" has weapon "BO"
    When the sensei registers proposal "PROP-MIX-005A" of 45 minutes for session "SES-001" with exercises:
      | type      | minutes | weapons | intensity |
      | TECHNICAL | 25      | BO      |           |
      | PHYSICAL  | 20      |         | LOW       |
    Then the proposal is accepted
    And proposal "PROP-MIX-005A" can be retrieved with 45 minutes for dojo "DOJO-01" and session "SES-001"
    And proposal "PROP-MIX-005A" has exercises:
      | type      | minutes | weapons | intensity |
      | TECHNICAL | 25      | BO      |           |
      | PHYSICAL  | 20      |         | LOW       |

  Scenario: BDD-05b - Reject a proposal with exercise duration mismatch
    Given dojo "DOJO-01" has the scheduled session "SES-001"
    And session "SES-001" of dojo "DOJO-01" has a maximum duration of 60 minutes
    And session "SES-001" of dojo "DOJO-01" is of level "BEGINNER"
    And dojo "DOJO-01" has weapon "BO"
    When the sensei registers proposal "PROP-MIX-005B" of 50 minutes for session "SES-001" with exercises:
      | type      | minutes | weapons | intensity |
      | TECHNICAL | 25      | BO      |           |
      | PHYSICAL  | 20      |         | LOW       |
    Then the proposal is rejected with reason "EXERCISE_DURATION_MISMATCH"
    And proposal "PROP-MIX-005B" is not registered

  Scenario: BDD-05c - Reject a proposal with empty list of exercises
    Given dojo "DOJO-01" has the scheduled session "SES-001"
    And session "SES-001" of dojo "DOJO-01" has a maximum duration of 60 minutes
    And session "SES-001" of dojo "DOJO-01" is of level "BEGINNER"
    And dojo "DOJO-01" has weapon "BO"
    When the sensei registers proposal "PROP-MIX-005C" of 45 minutes for session "SES-001" with exercises:
      | type | minutes | weapons | intensity |
    Then the proposal is rejected with reason "EXERCISES_REQUIRED"
    And proposal "PROP-MIX-005C" is not registered

  Scenario: BDD-05d - Reject a proposal that has an invalid exercise duration
    Given dojo "DOJO-01" has the scheduled session "SES-001"
    And session "SES-001" of dojo "DOJO-01" has a maximum duration of 60 minutes
    And session "SES-001" of dojo "DOJO-01" is of level "BEGINNER"
    And dojo "DOJO-01" has weapon "BO"
    When the sensei registers proposal "PROP-MIX-005D" of 45 minutes for session "SES-001" with exercises:
      | type      | minutes | weapons | intensity |
      | TECHNICAL | 0       | BO      |           |
      | PHYSICAL  | 45      |         | LOW       |
    Then the proposal is rejected with reason "INVALID_EXERCISE_DURATION"
    And proposal "PROP-MIX-005D" is not registered
