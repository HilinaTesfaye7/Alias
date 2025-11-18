package pojos;

import lombok.Data;

@Data
public class TransferRequest {
    private String bci_code;
    private double amount;
    private String merchant_category_code;
    private double tip;
    private String till;
    private String channel;
    private String qr_txn;
    private String txn_id;
    private String credit_acc;
    private String debit_acc;
    private String credit_name;
    private String debit_name;
    private String narrative;
}
