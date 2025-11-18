package stepdefinitions;

import io.cucumber.java.en.When;
import utils.APIClient;
import utils.ConfigReader;
import utils.TestContext;
import pojos.TransferRequest;

import java.util.HashMap;
import java.util.Map;

public class TransactionSteps {

    TestContext context;

    public TransactionSteps(TestContext context) {
        this.context = context;
    }

    @When("I transfer with credit {string} debit {string} amount {double}")
    public void transfer(String credit, String debit, Double amount) {

        TransferRequest request = new TransferRequest();
        request.setBci_code("ETSETAA");
        request.setAmount(amount);
        request.setMerchant_category_code("1234");
        request.setTip(5.00);
        request.setTill("TILL001");
        request.setChannel("mobile");
        request.setQr_txn("QR12345");
        request.setTxn_id("TXN678900");
        request.setCredit_acc(credit);
        request.setDebit_acc(debit);
        request.setCredit_name("John Doe");
        request.setDebit_name("Jane Smith");
        request.setNarrative("Payment for services");

        context.response = APIClient.post(
                ConfigReader.getBaseUrl(), "/transaction/transfer", request
        );
    }

    @When("I lookup account with user-id {string} account-number {string} bci-code {string} transfer-type {string} alias {string}")
    public void lookupAccount(String uid, String acc, String bci, String type, String alias) {

        Map<String, String> headers = new HashMap<>();
        headers.put("user-id", uid);
        headers.put("account-number", acc);
        headers.put("bci-code", bci);
        headers.put("transfer-type", type);
        headers.put("alias", alias);

        context.response = APIClient.postWithHeaders(
                ConfigReader.getBaseUrl(), "/transaction/account-lookup", headers, ""
        );
    }
}
