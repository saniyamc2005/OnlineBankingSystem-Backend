class SavingsAccount extends BankAccount{
    SavingsAccount(int accountNumber,String accountHolderName,double balance){
        super(accountNumber,accountHolderName,balance);
    }
    @Override
    public void withdraw(double amount){
        if(amount<0){
            System.out.println("Invalid amount");
        }
        else if(getBalance()-amount>=1000){

            setBalance(getBalance() - amount);
            System.out.println("Withdraw successful...");
        }
        else {
            System.out.println("Minimum balance should be maintained (₹1000)");
        }
    }
}