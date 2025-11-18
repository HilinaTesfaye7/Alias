Feature: Transactions API

  Scenario: Fund transfer
    When I transfer with credit "5678901234" debit "1234567890" amount 150.75
    Then the response status should be 200

  Scenario: Account lookup
    When I lookup account with user-id "345" account-number "5678901234" bci-code "ETSETAA" transfer-type "ALIAS_TRANSFER" alias "@BELAYGM"
    Then the response status should be 200
