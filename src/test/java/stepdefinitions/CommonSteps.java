package stepdefinitions;

import io.cucumber.java.en.*;
import io.restassured.response.Response;
import utils.APIClient;
import utils.ConfigReader;
import utils.TestContext;

import java.util.HashMap;
import java.util.Map;

public class CommonSteps {

    TestContext context;

    public CommonSteps(TestContext context) {
        this.context = context;
    }

    @When("I send a GET request to {string}")
    public void iSendAGETRequestTo(String endpoint) {
        context.response = APIClient.get(ConfigReader.getBaseUrl(), endpoint);
    }

    @When("I send a GET request to {string} with header {string} value {string}")
    public void sendGETWithHeader(String endpoint, String headerKey, String headerValue) {
        Map<String, String> headers = new HashMap<>();
        headers.put(headerKey, headerValue);

        context.response = APIClient.getWithHeaders(ConfigReader.getBaseUrl(), endpoint, headers);
    }

    @Then("the response status should be {int}")
    public void responseStatusShouldBe(int expected) {
        context.response.then().statusCode(expected);
    }
}
