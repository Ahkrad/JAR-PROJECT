package app.classes;

public class Account {

    private String accountNumber;
    private String accountName;
    private String accountSex;
    private int accountAge;
    private String accountEmail;
    private String accountType;
    private String accountPin;
    private double accountBalance;

    public Account (String accountNumber, String accountName, String accountSex, int accountAge, String accountEmail, String accountType, String accountPin, double accountBalance) {
        
        this.accountNumber = accountNumber;
        this.accountName = accountName;
        this.accountSex = accountSex;
        this.accountAge = accountAge;
        this.accountEmail = accountEmail;
        this.accountType = accountType;
        this.accountPin = accountPin;
        this.accountBalance = accountBalance;
    }

    public String getAccountNumber() { return accountNumber; }
    public String getAccountName()   { return accountName; }
    public String getAccountSex()    { return accountSex; }
    public int getAccountAge()    { return accountAge; }
    public String getAccountEmail()  { return accountEmail; }
    public String getAccountType()   { return accountType; }
    public String getAccountPin()    { return accountPin; }
    public double getAccountBalance(){ return accountBalance; }

    public void setAccountBalance(double accountBalance) {
        
        this.accountBalance = accountBalance;
    }

    public void deposit (double amount) {
        
        if (amount > 0) {
            this.accountBalance += amount;
        }
    }

    public void withdraw(double amount) {
        
        if (amount > 0 && amount <= this.accountBalance) {
            this.accountBalance -= amount;
        } else if (amount > this.accountBalance) {
            System.out.println("Insufficient Balance.");
        } else {
            System.out.println("Withdrawal amount must be positive.");
        }
    }
}
