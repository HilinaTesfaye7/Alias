Feature: FIN Address API

  Scenario: Get customer addresses
    When I request FI customer addresses for user-id "6784fe79f337b13f4dd36579"
    Then the response status should be 200

  Scenario: Get single customer FI address
    When I request FI address for customer with user-id "6784e5ccf337b13f4dd34f5d"
    Then the response status should be 200

  Scenario: Get all FI addresses
    When I request all FI addresses with user-id "67824e50f7cfc1c27321375f"
    Then the response status should be 200

  Scenario: Alias resolution
    When I resolve alias with user-id "68f2226fcf483d6034476d39"
    Then the response status should be 200

  Scenario: Create FI address
    When I create FI address for user-id "67825da8f7cfc1c27321445e" with type "IBAN" finAddress "string" servicerIdType "string" servicerId "string"
    Then the response status should be 200

  Scenario: Delete FI address
    When I delete FI address for user-id "67825da8f7cfc1c27321445e"
    Then the response status should be 200
