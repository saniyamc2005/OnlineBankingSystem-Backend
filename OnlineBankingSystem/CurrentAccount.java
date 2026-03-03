class CurrentAccount extends BankAccount{
    CurrentAccount(int accountNumber,String accountHolderName,double balance){
        super(accountNumber,accountHolderName,balance);
    }
    @Override
    public void withdraw(double amount){
        if(amount<0){
            System.out.println("Invalid amount");
        }
        else if(getBalance() - amount >= -5000){
            setBalance(getBalance() - amount);
            System.out.println("Withdraw successful...");
        }
        else{
            System.out.println("Overdraft limit is exceded(₹5000)");        
        }
}
}