
public class Main
{
    public static void main(String[] args)
    {
       BankAccount a1 = new BankAccount("efi",2546);
       BankAccount a2 = new BankAccount("liran",6854);
        System.out.println("id 1: " + a1.getAccountId());
        System.out.println("id 2: " + a2.getAccountId());
        a1.deposit(500);
        a2.withdraw(200);
        a1.transferTo(a2,300);
        System.out.println("balance 1 = "+a1.getBalance());
        System.out.println("balance 2 = "+a2.getBalance());
        a1.withdraw(10000);
        System.out.println("balance 1 = "+a1.getBalance());

        System.out.println("account 1 = " + a1.getAccountInfo());
        System.out.println("account 2 = " + a2.getAccountInfo());
        System.out.println("count of accounts  = " + BankAccount.getTotalAccounts());
        System.out.println("next id = " + BankAccount.getNextAccountId());
        BankAccount a3 = new BankAccount("meni",6000);
        System.out.println("id 3 = " + a3.getAccountId());

        a3.deposit(-50);
        System.out.println("balance 3  = " + a3.getBalance());
        a3.transferTo(a3,200);
        System.out.println("balance 3  = " + a3.getBalance());

        Bank b1 = new Bank("banko",654);
        b1.setAccounts(a1,a2);
        System.out.println("bank  = " + b1.getBankInfo());
        System.out.println("balance sum  = " + b1.getTotalBalance());


    }
}