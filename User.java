class User {

    String userName, emailId, passWord, aadharNum, mobileNumber;
    long accountNumber;
    long pin;
    double balance;

    User(String emailId, String userName, String passWord, String aadharNum, String mobileNumber, long pin) {
        this.emailId = emailId;
        this.userName = userName;
        this.passWord = passWord;
        this.aadharNum = aadharNum;
        this.mobileNumber = mobileNumber;
        this.pin = pin;
        this.balance = 0;

        long min = 100000000;
        long max = 999999999;
        this.accountNumber = min + (long) (Math.random() * (max - min + 1));
    }
}
