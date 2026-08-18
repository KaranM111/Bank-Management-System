import java.util.ArrayList;
import java.util.Scanner;

class Login {

    User loginUser(Scanner sc, ArrayList<User> users) {
        Message.loginText();

        int attempts = 0;

        while (attempts < 3) {
            System.out.print("Username: ");
            String userName = sc.next();

            System.out.print("Password: ");
            String passWord = sc.next();

            for (User u : users) {
                if (u.userName.equals(userName) && u.passWord.equals(passWord)) {
                    Message.printDetails(u, false);
                    return u;
                }
            }

            attempts++;
            System.out.println("Username or Password is Incorrect");
            System.out.println("You have " + (3 - attempts) + " attempts left");
        }

        System.out.println("Too many failed attempts.");
        return null;
    }
}
