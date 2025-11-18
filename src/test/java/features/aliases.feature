Feature: Alias API

  Scenario: One step alias
    When I create one-step alias with user-id "67861c93f337b13f4dd4184d" account-number "5001002450005" alias "@ASEFA11" alias-type "FREE_FORMAT"
    Then the response status should be 200

  Scenario: One step alias
    When I create one-step alias with user-id "67861c93f337b13f4dd4184d" account-number "5001002450005" alias "@ASEFA11" alias-type "MSISDN"
    Then the response status should be 200


  Scenario: One step alias
    When I create one-step alias with user-id "67861c93f337b13f4dd4184d" account-number "5001002450005" alias "@ASEFA11" alias-type "EMAIL"
    Then the response status should be 200



  Scenario: Update alias
    When I update alias with user-id "67863dc7f337b13f4dd453c7" old-alias "@ASEFA" new-alias "asefa@gmail.com" alias-type "EMAIL"
    Then the response status should be 200

  Scenario: Delete alias
    When I delete alias with user-id "67863dc7f337b13f4dd453c7" alias "asefa@gmail.com"
    Then the response status should be 200

  Scenario: List all aliases
    When I list all aliases for user-id "67863dc7f337b13f4dd453c7"
    Then the response status should be 200

  Scenario: Get single alias
    When I get alias "asefa@gmail.com" for user-id "67863dc7f337b13f4dd453c7"
    Then the response status should be 200

  Scenario: Alias by account
    When I get alias by account "5447200240011"
    Then the response status should be 200
