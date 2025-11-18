package stepdefinitions;

import io.cucumber.java.en.When;
import utils.APIClient;
import utils.ConfigReader;
import utils.TestContext;

import java.util.HashMap;
import java.util.Map;

public class CustomerSteps {

    TestContext context;

    public CustomerSteps(TestContext context) {
        this.context = context;
    }

    @When("I request all customers")
    public void requestAllCustomers() {
        context.response = APIClient.get(
                ConfigReader.getBaseUrl(),
                "/cas-customer/customers"
        );
    }

    @When("I request CAS customer with user-id {string}")
    public void requestCasCustomer(String uid) {
        Map<String, String> headers = new HashMap<>();
        headers.put("user-id", uid);

        context.response = APIClient.getWithHeaders(
                ConfigReader.getBaseUrl(),
                "/cas-customer/get",
                headers
        );
    }

    @When("I request active accounts for user-id {string}")
    public void activeAccounts(String uid) {
        Map<String, String> headers = new HashMap<>();
        headers.put("user-id", uid);

        context.response = APIClient.getWithHeaders(
                ConfigReader.getBaseUrl(),
                "/cas-customer/accounts",
                headers
        );
    }
}
