Feature: Customers API

  Scenario: Get all customers
    When I send a GET request to "/cas-customer/customers"
    Then the response status should be 200

  Scenario: Get CAS customer
    When I send a GET request to "/cas-customer/get" with header "user-id" value "67861efaf337b13f4dd41d83"
    Then the response status should be 200

  Scenario: Active accounts
    When I send a GET request to "/cas-customer/accounts" with header "user-id" value "6782ab71f7cfc1c27327ab49"
    Then the response status should be 200
