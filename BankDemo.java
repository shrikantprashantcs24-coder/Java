import java.util.Scanner;

class Account {
    String name;
    int accNo;
    String accType;
    double balance;

    void accept() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Name: ");
        name = sc.next();
        System.out.print("Enter Account Number: ");
        accNo = sc.nextInt();
        System.out.print("Enter Balance: ");
        balance = sc.nextDouble();
    }

    void displayBalance() {
        System.out.println("Balance = " + balance);
    }

    void deposit(double amt) {
        balance += amt;
        System.out.println("Amount Deposited");
    }

    void withdraw(double amt) {
        balance -= amt;
    }
}

/* Savings Account */
class SavAcct extends Account {
    double rate = 0.05;

    void computeInterest() {
        double interest = balance * rate;
        balance += interest;
        System.out.println("Interest Added: " + interest);
    }
}

/* Current Account */
class CurAcct extends Account {
    double minBalance = 1000;
    double penalty = 100;

    void checkMinBalance() {
        if (balance < minBalance) {
            balance -= penalty;
            System.out.println("Penalty imposed: " + penalty);
        }
    }
}

class BankDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Savings Account\n2. Current Account");
        System.out.print("Choose account type: ");
        int ch = sc.nextInt();

        if (ch == 1) {
            SavAcct s = new SavAcct();
            s.accept();

            System.out.print("Enter deposit amount: ");
            s.deposit(sc.nextDouble());

            s.computeInterest();

            System.out.print("Enter withdrawal amount: ");
            s.withdraw(sc.nextDouble());

            s.displayBalance();
        } 
        else {
            CurAcct c = new CurAcct();
            c.accept();

            System.out.print("Enter deposit amount: ");
            c.deposit(sc.nextDouble());

            System.out.print("Enter withdrawal amount: ");
            c.withdraw(sc.nextDouble());

            c.checkMinBalance();
            c.displayBalance();
        }
    }
}
