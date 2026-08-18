import java.util.*;

public class Bank {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<User> users = new ArrayList<>();   // <-- all registered users live here

        Register register = new Register();
        Login login = new Login();
        Deposit deposit = new Deposit();
        Withdraw withdraw = new Withdraw();
        AccountDetails accountDetails = new AccountDetails();

        int choice;

        do {
            Message.welcome();
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    register.registerUser(sc, users);
                    break;

                case 2:
                    User loggedInUser = login.loginUser(sc, users);

                    if (loggedInUser != null) {
                        int option;
                        do {
                            Message.displayChoice();
                            System.out.println("Enter Choice: ");
                            option = sc.nextInt();

                            switch (option) {
                                case 1:
                                    Message.depositWelcome();
                                    deposit.deposit(sc, loggedInUser);
                                    break;

                                case 2:
                                    Message.withWelcome(loggedInUser);
                                    withdraw.withdraw(sc, loggedInUser);
                                    break;

                                case 3:
                                    System.out.println("Your Balance: " + loggedInUser.balance);
                                    break;

                                case 4:
                                    accountDetails.accountDetails(loggedInUser);
                                    break;

                                case 5:
                                    System.out.println("Logged Out Successfully");
                                    break;

                                default:
                                    System.out.println("Enter a Valid Response");
                            }

                        } while (option != 5);
                    }
                    break;

                case 3:
                    System.out.println("Thank You, Visit Again!!");
                    System.exit(0);

                default:
                    System.out.println();
                    System.out.println("Enter a Valid Response");
                    System.out.println();
            }

        } while (choice != 3);
    }
}
