public class BankAccount {
    private int accountId;
    private String ownerName;
    private double balance;
    private boolean isActive;
    private static int nextId = 1000;
    private static int totalAccounts =0;

    public BankAccount(String ownerName) {
        this(ownerName, 0);
    }

    public BankAccount(String ownerName, double initialBalance)
    {
        this.ownerName = ownerName;
        this.isActive = true;
        this.accountId = nextId;
        nextId++;
        totalAccounts++;
        if (initialBalance < 0)
            this.balance = 0;
        else
            this.balance = initialBalance;
    }

    public boolean deposit(double amount)
    {
      if (this.isActive && isValidAmount(amount))
      {
          this.balance += amount;
          return true;
      }
      else
          return false;
    }
    public boolean withdraw(double amount)
    {
       if(this.isActive && amount <= this.balance && isValidAmount(amount))
       {
          balance -= amount;
         return true;
       }
       return false;
    }
    public boolean transferTo(BankAccount destination, double amount)
    {
       if(destination!= null && this.balance>=amount && isValidAmount(amount) && this.accountId != destination.accountId && this.isActive&&destination.isActive)
       {
          this.withdraw(amount);
          destination.deposit( amount);
               return true;
       }
       return false;
    }
    public boolean closeAccount()
    {
      if(this.isActive && this.balance ==0)
      {
          this.isActive = false;
          return true;
      }
      return false;
    }
    public String getAccountInfo()
    {
      return ("owner name : " + this.ownerName + "\nid number : "+ this.accountId +" \nbalance : "+ this.balance + "\nis active? "+ this.isActive);
    }


    public int getAccountId()
    {
      return this.accountId;
    }
    public double getBalance()
    {
       return this.balance;
    }
    public String getOwnerName()
    {
       return this.ownerName;
    }
    public boolean isActive()
    {
        return this.isActive;
    }

    public boolean setOwnerName(String name)
    {
        if( name != null && !name.equals("") )
        {
            this.ownerName = name;
            return true;
        }
        return false;
    }



    public  static int getTotalAccounts()
    {
        return totalAccounts;
    }
    public static boolean isValidAmount(double amount)
    {
        return (amount > 0);

    }
    public static int getNextAccountId()
    {
        return nextId;
    }


}
