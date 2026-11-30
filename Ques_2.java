
public class Ques_2 {

    interface BankOperation {
        public void deposits();
        public void withdraw();
        public int display_balance();
    }

    static class Bank_account implements BankOperation {

        int account_no;
        String name;
        int balance;

        Bank_account() {
            account_no = 0;
            name = "B_1";
            balance = 0;
        }
        Bank_account(int a, String n) {
            account_no = a;
            name = n;
            balance = 0;
        }
        Bank_account(int a, String n, int b) {
            account_no = a;
            name = n;
            balance = b;
        }

        public void deposits(int amount) {
            try {
                if (amount <= 0) {
                    throw new Exception("Invalid transaction: Amount must be positive");
                }

                balance += amount;
                System.out.println(amount + " deposited successfully");

            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    
        public void withdraw(int amount) {
            try {
                if (amount <= 0) {
                    throw new Exception("Invalid transaction");
                }

                if (amount > balance) {
                    throw new Exception("Insufficient balance");
                }

                balance -= amount;
                System.out.println(amount + " withdrawn successfully");

            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }

        public int display_balance() {
            return balance;
        }

        void display_details() {
            System.out.println("Account number : " + account_no);
            System.out.println("Name : " + name);
            System.out.println("Balance : " + balance);
        }
    }

    public static void main(String[] args) {

        Bank_account b1 = new Bank_account(101, "Satyam", 5000);

        b1.display_details();
        b1.deposits(2000);
        b1.withdraw(10000);

        System.out.println("Balance : " + b1.display_balance());
    }
}
