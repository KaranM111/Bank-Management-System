import java.util.ArrayList;
import java.util.Scanner;

class Register {

    void registerUser(Scanner sc, ArrayList<User> users) {
        Message.registerText();

        System.out.print("Email ID: ");
        String emailId = sc.next();

        System.out.print("Username: ");
        String userName = sc.next();

        // prevent duplicate usernames
        for (User u : users) {
            if (u.userName.equals(userName)) {
                System.out.println("Username already exists! Please choose another, or login instead.");
                return;
            }
        }

        System.out.print("Password: ");
        String passWord = sc.next();

        System.out.print("Aadhar Number: ");
        String aadharNum = sc.next();

        System.out.print("Mobile Number: ");
        String mobileNumber = sc.next();

        System.out.print("Set Your PIN: ");
        long pin = sc.nextLong();

        User newUser = new User(emailId, userName, passWord, aadharNum, mobileNumber, pin);
        users.add(newUser);

        Message.printDetails(newUser, true);
        System.out.println("Your Account Number => " + newUser.accountNumber);
        System.out.println();
    }
}
