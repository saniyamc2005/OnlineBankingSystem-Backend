import java.util.Scanner;
class Main{
    public static void main(String[] args){
    BankService service = new BankService();
    Scanner sc = new Scanner(System.in);
    while(true){
        System.out.println("===== Welcome to Web Plus Bank =====");
        System.out.println("1. Create Account");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Transfer");
        System.out.println("5. View All Accounts");
        System.out.println("6. Exit");
        System.out.println("Enter choice:");
        int choice = sc.nextInt();
        switch(choice) {
            case 1 : {
                service.createAccount();
                break;
            }
            case 2 : {
                service.depositMoney();
                break;
            }
            case 3 : {
                service.withdrawMoney();
                break;
            }
            case 4 : {
                service.transferMoney();
                break;
            }
            case 5 : {
                service.displayAllAccounts();
                break;
            }
            case 6 : {
                System.out.println("Thank you... for using Web Plus Bank");
                return;
            }
            default : {
                System.out.println("Invalid choice!");        
            }
    }
    }
}
}