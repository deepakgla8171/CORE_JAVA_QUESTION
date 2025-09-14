package Lab_Sheet_2;

public class BankAccount {
	
    private String accountNumber;
    private double balance;


    public BankAccount(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        setBalance(balance); 
    }

  
    public String getAccountNumber() {
        return accountNumber;
    }


    public double getBalance() {
        return balance;
    }

   
    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        } else {
            System.out.println("Balance cannot be negative. Setting balance to 0.");
            this.balance = 0;
        }
    }

  
    public void displayAccount() {
        System.out.println("Account: " + accountNumber + ", Balance: " + balance);
    }




    public static void main(String[] args) {
     BankAccount account = new BankAccount("AC12345", 1000);
        account.displayAccount();
    }
    }
