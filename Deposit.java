import java.util.Scanner;

class Deposit {

    void deposit(Scanner sc, User u) {
        System.out.println("Enter Amount");
        double amount = sc.nextDouble();

        u.balance += amount;

        System.out.println();
        System.out.println(amount + " Deposited Successfully");
        System.out.println();
    }
}
