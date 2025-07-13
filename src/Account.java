public class Account {
    public static String getAccountBalance;
    private String accountNo;
    private Integer accountBalance;
    private AccountStatus accountStatus;

    public Account(String accountNo, Integer accountBalance, AccountStatus accountStatus) {
        this.accountNo = accountNo;
        this.accountBalance = accountBalance;
        this.accountStatus = accountStatus;
    }


    public String getAccountNo() {

        return accountNo;
    }

    public void setAccountNo(String accountNo) {

        this.accountNo = accountNo;
    }

    public Integer getAccountBalance() {

        return accountBalance;
    }

    public void setAccountBalance(Integer accountBalance) {

        this.accountBalance = accountBalance;
    }

    public AccountStatus getAccountStatus() {
        return accountStatus;
    }

    public void setAccountStatus(AccountStatus accountStatus) {
        this.accountStatus = accountStatus;
    }
}
