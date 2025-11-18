package stepdefinitions;

import io.cucumber.java.en.When;
import utils.APIClient;
import utils.ConfigReader;
import utils.TestContext;

import java.util.HashMap;
import java.util.Map;

public class AliasSteps {

    TestContext context;

    public AliasSteps(TestContext context) {
        this.context = context;
    }

    // MATCHES:
    // When I create one-step alias with user-id "..." account-number "..." alias "..." alias-type "..."
    @When("I create one-step alias with user-id {string} account-number {string} alias {string} alias-type {string}")
    public void createOneStepAlias(String uid, String acc, String alias, String aliasType) {

        Map<String, String> headers = new HashMap<>();
        headers.put("user-id", uid);
        headers.put("account-number", acc);
        headers.put("alias", alias);
        headers.put("alias-type", aliasType);

        context.response = APIClient.postWithHeaders(
                ConfigReader.getBaseUrl(),
                "/one-step",
                headers,
                "" // empty body
        );
    }

    // MATCHES:
    // When I update alias with user-id "..." old-alias "..." new-alias "..." alias-type "..."
    @When("I update alias with user-id {string} old-alias {string} new-alias {string} alias-type {string}")
    public void updateAlias(String uid, String oldAlias, String newAlias, String type) {

        Map<String, String> headers = new HashMap<>();
        headers.put("user-id", uid);
        headers.put("old-alias", oldAlias);
        headers.put("new-alias", newAlias);
        headers.put("alias-type", type);

        context.response = APIClient.postWithHeaders(
                ConfigReader.getBaseUrl(),
                "/update",
                headers,
                "" // no body needed
        );
    }

    // MATCHES:
    // When I delete alias with user-id "..." alias "..."
    @When("I delete alias with user-id {string} alias {string}")
    public void deleteAlias(String uid, String alias) {

        Map<String, String> headers = new HashMap<>();
        headers.put("user-id", uid);
        headers.put("alias", alias);

        context.response = APIClient.postWithHeaders(
                ConfigReader.getBaseUrl(),
                "/delete",
                headers,
                ""
        );
    }

    // MATCHES:
    // When I list all aliases for user-id "..."
    @When("I list all aliases for user-id {string}")
    public void listAllAliases(String uid) {
        context.response = APIClient.get(
                ConfigReader.getBaseUrl(),
                "/all?user-id=" + uid
        );
    }

    // MATCHES:
    // When I get alias "asefa@gmail.com" for user-id "..."
    @When("I get alias {string} for user-id {string}")
    public void getSingleAlias(String alias, String uid) {

        Map<String, String> headers = new HashMap<>();
        headers.put("user-id", uid);
        headers.put("alias", alias);

        context.response = APIClient.getWithHeaders(
                ConfigReader.getBaseUrl(),
                "/single",
                headers
        );
    }

    // MATCHES:
    // When I get alias by account "5447200240011"
    @When("I get alias by account {string}")
    public void getAliasByAccount(String acc) {

        Map<String, String> headers = new HashMap<>();
        headers.put("account-no", acc);

        context.response = APIClient.getWithHeaders(
                ConfigReader.getBaseUrl(),
                "/account",
                headers
        );
    }
}
