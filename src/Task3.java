
class BankAccount{
    private String accountNumber;
    private String accountHolderName;
    private long balance;

    public BankAccount(String accountNumber, String accountHolderName, long balance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        if(balance<0){
            balance=0;
            System.out.println("balance can't be negative, setting default value to 0");
        }
        else{
            this.balance = balance;
        }
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public void setAccountHolderName(String accountHolderName) {
        this.accountHolderName = accountHolderName;
    }

    public long getBalance() {
        return balance;
    }

    public void setBalance(long balance) {
        if(balance<0){
            System.out.println("balance can't be negative");
        }
        else{
            this.balance = balance;
        }
    }
    public void deposit(long amount){
        if(amount<0){
            System.out.println("can't deposit a negative amount");
        }
        else{
            balance+=amount;
        }
    }
    public void withdraw(long amount){
        if(amount<0){
            System.out.println("can't withdraw a negative amount");
        }
        else{
            if(amount>balance){
                System.out.println("not enough balance");
            }
            else {
                balance-=amount;
            }
        }
    }
    public void displayAccountDetails(){
        System.out.println("BankAccount{" +
                "accountNumber='" + accountNumber + '\'' +
                ", accountHolderName='" + accountHolderName + '\'' +
                ", balance=" + balance +
                '}');
    }
}

public class Task3 {
    public static void main(String[] args) {
        BankAccount account=new BankAccount("123456789","Amit Kumar", 25000);
        account.deposit(10000);
        account.withdraw(5000);
        account.displayAccountDetails();
    }

}
