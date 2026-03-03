abstract class BankAccount{
    private int accountNumber;
    private String accountHolderName;
    private double balance;
    public BankAccount(int accountNumber,String accountHolderName,double balance){
        this.accountNumber=accountNumber;
        this.accountHolderName=accountHolderName;
        this.balance=balance;
    }
    public int getAccountNumber(){
        return accountNumber;
    }
    public String getAccountHolderName(){
        return accountHolderName;
    }
    public double getBalance(){
        return balance;
    }
    protected void setBalance(double balance){ //to prevent from direct modification
    this.balance = balance;
}
    public void deposit(double amount){
        if(amount>0){
            this.balance=this.balance+amount;
            System.out.println("Deposit successfull...");
        }
        else{
            System.out.println("Invalid amount");        
        }
        
    }
    public abstract void withdraw(double amount);
    public void displayDetails(){
        System.out.println("Account number : "+accountNumber);
        System.out.println("Account holder name : "+accountHolderName);
        System.out.println("Account balance : "+balance);
    }
}