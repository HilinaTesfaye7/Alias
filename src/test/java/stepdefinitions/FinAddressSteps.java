package stepdefinitions;

import io.cucumber.java.en.When;
import utils.APIClient;
import utils.ConfigReader;
import utils.TestContext;
import POJOs.CreateAddressRequest;

import java.util.HashMap;
import java.util.Map;

public class FinAddressSteps {

    TestContext context;

    public FinAddressSteps(TestContext context) {
        this.context = context;
    }

    @When("I request FI customer addresses for user-id {string}")
    public void requestCustomerAddresses(String userId) {
        context.response = APIClient.get(
                ConfigReader.getBaseUrl(),
                "/fin-address/customer-addresses?user-id=" + userId
        );
    }

    @When("I request FI address for customer with user-id {string}")
    public void customerSingleAddress(String userId) {
        Map<String, String> headers = new HashMap<>();
        headers.put("user-id", userId);

        context.response = APIClient.getWithHeaders(
                ConfigReader.getBaseUrl(), "/fin-address/customer", headers
        );
    }

    @When("I request all FI addresses with user-id {string}")
    public void allFiAddresses(String userId) {
        Map<String, String> headers = new HashMap<>();
        headers.put("user-id", userId);

        context.response = APIClient.getWithHeaders(
                ConfigReader.getBaseUrl(), "/fin-address/all-address", headers
        );
    }

    @When("I resolve alias with user-id {string}")
    public void resolveAlias(String userId) {
        Map<String, String> headers = new HashMap<>();
        headers.put("user-id", userId);

        context.response = APIClient.getWithHeaders(
                ConfigReader.getBaseUrl(), "/fin-address/alias-resolution", headers
        );
    }

    @When("I create FI address for user-id {string} with type {string} finAddress {string} servicerIdType {string} servicerId {string}")
    public void createAddress(String uid, String type, String fin, String sidType, String sid) {

        Map<String, String> headers = new HashMap<>();
        headers.put("user-id", uid);

        CreateAddressRequest request = new CreateAddressRequest();
        request.setType(type);
        request.setFinAddress(fin);
        request.setServicerIdType(sidType);
        request.setServicerId(sid);

        context.response = APIClient.postWithHeaders(
                ConfigReader.getBaseUrl(), "/fin-address/create-address", headers, request
        );
    }

    @When("I delete FI address for user-id {string}")
    public void deleteAddress(String uid) {
        Map<String, String> headers = new HashMap<>();
        headers.put("user-id", uid);

        context.response = APIClient.deleteWithHeaders(
                ConfigReader.getBaseUrl(), "/fin-address/delete-address", headers
        );
    }
}
