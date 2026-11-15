public class Bank
{
    private String bankName;
    private int bankCode;
    private BankAccount account1;
    private BankAccount account2;

    public Bank(String bankName,int bankCode)
    {
        this.bankName = bankName;
        this.bankCode = bankCode;
    }
    public void setAccounts(BankAccount a, BankAccount b)
    {
        this.account1 = a;
        this.account2 = b;
    }
    public double getTotalBalance()
    {
        return (account1.getBalance()+account2.getBalance());
    }
    public String getBankInfo()
    {
        return ("bank name : " + this.bankName + "\nbank code : "+this.bankCode + "\naccount 1 :" + account1.getAccountInfo() + "\naccount 2 :" + account2.getAccountInfo());
    }
    public String getBankName()
    {
        return bankName;
    }

}
