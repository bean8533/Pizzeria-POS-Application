package src;

public interface Account
{
    //attributes
    String phoneNumber = null;
    String password = null;
    String name = null;
    boolean employeeStatus = false;
    boolean managerStatus = false;

    //CreateAccount method
    public void createAccount(String phoneNumber, String password, String name);

    //changeUsername method
    void changeUsername(String phoneNumber);

    //changePassword method
    void changePassword(String password);

    //login method
    void login(String phoneNumber, String password);
}
