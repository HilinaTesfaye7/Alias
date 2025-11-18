package stepdefinitions;

import io.cucumber.java.en.When;
import utils.APIClient;
import utils.ConfigReader;
import utils.TestContext;

import java.util.HashMap;
import java.util.Map;

public class OTPSteps {

    TestContext context;

    public OTPSteps(TestContext context) {
        this.context = context;
    }

    @When("I request OTP with user-id {string}, phone-number {string}, account-number {string}, alias-type {string}, alias {string}")
    public void requestOtp(String uid, String phone, String acc, String aliasType, String alias) {
        Map<String, String> headers = new HashMap<>();
        headers.put("user-id", uid);
        headers.put("phone-number", phone);
        headers.put("account-number", acc);
        headers.put("alias-type", aliasType);
        headers.put("alias", alias);

        context.response = APIClient.getWithHeaders(
                ConfigReader.getBaseUrl(), "/otp/get-otp", headers
        );
    }

    @When("I verify OTP with user-id {string}, otp {string}, alias-type {string}, alias {string}, account-number {string}")
    public void verifyOtp(String uid, String otp, String aliasType, String alias, String acc) {

        Map<String, String> headers = new HashMap<>();
        headers.put("user-id", uid);
        headers.put("otp", otp);
        headers.put("alias-type", aliasType);
        headers.put("alias", alias);
        headers.put("account-number", acc);

        context.response = APIClient.postWithHeaders(
                ConfigReader.getBaseUrl(), "/otp/verify-otp", headers, ""
        );
    }
}
