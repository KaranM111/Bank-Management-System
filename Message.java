class Message {

    static void welcome() {
        System.out.println("==================================================");
        System.out.println("\t  Welcome to Apex Financial");
        System.out.println("==================================================");
        System.out.println();
        System.out.println("....Register/Login Yourself....");
        System.out.println("1. Register");
        System.out.println("2. Login");
        System.out.println("3. Exit");
    }

    static void registerText() {
        System.out.println("====Welcome to Our Bank====");
        System.out.println("Register Yourself");
        System.out.println();
    }

    static void loginText() {
        System.out.println("====Welcome Back!!====");
        System.out.println();
    }

    // isRegister = true right after signing up, false right after logging in
    static void printDetails(User u, boolean isRegister) {
        System.out.println();
        System.out.println("Hello! " + u.userName);
        if (isRegister) {
            System.out.println("Remember Your Password");
        } else {
            System.out.println("Password is Correct!");
        }
        System.out.println();
    }

    static void displayChoice() {
        System.out.println("1. Deposit Money");
        System.out.println("2. Withdraw Money");
        System.out.println("3. Show Balance");
        System.out.println("4. View Account Details");
        System.out.println("5. Exit");
    }

    static void depositWelcome() {
        System.out.println();
        System.out.println("Welcome to Deposit Section!!");
        System.out.println();
    }

    static void withWelcome(User u) {
        System.out.println();
        System.out.println("Welcome to Withdrawal Section!!");
        System.out.println();
        System.out.println("Currently you have balance: " + u.balance);
        System.out.println();
    }
}
