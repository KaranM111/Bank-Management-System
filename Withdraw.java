import java.util.Scanner;

class Withdraw {

    void withdraw(Scanner sc, User u) {
        System.out.println("Enter Amount");
        double amount = sc.nextDouble();

        if (amount <= u.balance) {
            u.balance -= amount;
            System.out.println();
            System.out.println(amount + " Withdrawn Successfully");
            System.out.println();
        } else {
            System.out.println("Insufficient Balance");
            System.out.println("You fell short of: " + (amount - u.balance) + " rupees");
        }
    }
}
