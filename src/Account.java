package src;

public interface Account
{
    //CreateAccount method
    public void createAccount(String phoneNumber, String password, String name);

    //getAccount method
    static Account getAccount(String phoneNumber) {
        return AccountDatabase.loadAccount(phoneNumber);
    }

    //changeUsername method
    void changeUsername(String phoneNumber);

    //changePassword method
    void changePassword(String password);

    //login method
    void login(String phoneNumber, String password);
}
