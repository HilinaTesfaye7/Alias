Feature: OTP API

  Scenario: Get OTP
    When I request OTP with user-id "6778da8edcebec00b92ff7b0" phone-number "+251910183609" account-number "5417116996011" alias-type "EMAIL_ADDRESS" alias "abegazmastewal@gmail.com"
    Then the response status should be 200

  Scenario: Verify OTP
    When I verify OTP with user-id "6778da8edcebec00b92ff7b0" otp "355877" alias-type "EMAIL_ADDRESS" alias "abegazmastewal@gmail.com" account-number "5417116996011"
    Then the response status should be 200
