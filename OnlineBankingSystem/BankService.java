import java.util.ArrayList;
import java.util.Scanner;
class BankService{
    private ArrayList<BankAccount> accounts = new ArrayList<>();
    private Scanner sc=new Scanner(System.in);
    
    public void createAccount(){
    
        System.out.println("Enter account number ");
        int accountNumber=sc.nextInt();
        sc.nextLine();
        if (findAccount(accountNumber) != null) {
        System.out.println("Account number already exists!");
        return;
        }
        System.out.println("Enter account holder name ");
        String accountHolderName=sc.nextLine();
        System.out.println("Enter initial balance:");
        double balance = sc.nextDouble();
        System.out.println("1.create Savings account");
        System.out.println("2.create Current account");
        int choice=sc.nextInt();
        BankAccount account;
        if(choice==2){
            account = new CurrentAccount(accountNumber,accountHolderName,balance);
        }
        else{
            account = new SavingsAccount(accountNumber,accountHolderName,balance);  
        }
        accounts.add(account);
        System.out.println("Account created successfully...");
    }
    private BankAccount findAccount(int accountNumber){

    for(BankAccount b : accounts){
        if(b.getAccountNumber() == accountNumber){
            return b;
        }
    }
    return null;
}
    public void depositMoney(){
    System.out.println("Enter account number:");
    int accountNumber = sc.nextInt();

    System.out.println("Enter amount:");
    double amount = sc.nextDouble();

    BankAccount acc = findAccount(accountNumber);

    if(acc != null){
        acc.deposit(amount);
    }
    else{
        System.out.println("Account not found");
    }
}
public void withdrawMoney(){
    System.out.println("Enter account number:");
    int accountNumber = sc.nextInt();

    System.out.println("Enter amount:");
    double amount = sc.nextDouble();

    BankAccount acc = findAccount(accountNumber);

    if(acc != null){
        acc.withdraw(amount);
    }
    else{
        System.out.println("Account not found");
    }
}
public void transferMoney(){

    System.out.println("Enter sender account number:");
    int fromAcc = sc.nextInt();

    System.out.println("Enter receiver account number:");
    int toAcc = sc.nextInt();

    System.out.println("Enter amount:");
    double amount = sc.nextDouble();

    BankAccount sender = findAccount(fromAcc);
    BankAccount receiver = findAccount(toAcc);

    if(sender == null || receiver == null){
        System.out.println("One or both accounts not found!");
        return;
    }

    double beforeBalance = sender.getBalance();

    sender.withdraw(amount);

    if(sender.getBalance() != beforeBalance){
        receiver.deposit(amount);
        System.out.println("Transfer successful!");
    }
    else{
        System.out.println("Transfer failed!");
    }
}
public void displayAllAccounts(){

    if(accounts.isEmpty()){
        System.out.println("No accounts available.");
        return;
    }

    for(BankAccount acc : accounts){
        acc.displayDetails();
        System.out.println("----------------------");
    }
}
}