public class BankAccount {

    private String accountNumber;
    private String accountHolder;
    private double balance;
    private String accountType;

    public BankAccount(String accountNumber, String accountHolder, double initialBalance, 
        String accountType){
        if (initialBalance < 0){
            throw new IllegalArgumentException("Initial balance cannot be negative");
        }
        if (!accountType.equals("SAVINGS") && !accountType.equals("CHECKING")){
            throw new IllegalArgumentException("Invalid account type");
        }
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.accountType = accountType;
        this.balance = initialBalance;
    }

    public String deposit (double amount){
        if (amount > 0){
            this.balance = this.balance + amount;
            return "The transaction was successful.";
        }
        return "Error!" ;
    }

    public String withdraw (double amount){
        if (amount > 0 && amount <= balance) {
            this.balance = this.balance - amount;
            return "The transaction was successful.";
        }
        return "Error!";
    }

    public String transfer (BankAccount targetAccount, double amount){
        if (amount > 0 && amount <= balance){
            this.balance -= amount;
            targetAccount.deposit(amount);
            return "The transaction was successful.";
        }
        return "Error!" ;
    }

    public String getAccountInfo(){
        return "\nAccount Number : " + accountNumber + 
        "\nAccount Holder : " + accountHolder +
        "\nBalance : " + balance + 
        "\nAccount Type : " + accountType;
    }

    public double getBalance(){
        return this.balance;
    }
}
