public class Transaction {
    private  Integer amount;
    private String toAccount;
    private String fromAccount;

    public Transaction(Integer amount, String toAccount, String fromAccount) {
        this.amount = amount;
        this.toAccount = toAccount;
        this.fromAccount = fromAccount;
    }

    public Integer getAmount() {
        return amount;
    }

    public void setAmount(Integer amount) {
        this.amount = amount;
    }

    public String getToAccount() {
        return toAccount;
    }

    public void setToAccount(String toAccount) {
        this.toAccount = toAccount;
    }

    public String getFromAccount() {
        return fromAccount;
    }

    public void setFromAccount(String fromAccount) {

        this.fromAccount = fromAccount;
    }

    }

