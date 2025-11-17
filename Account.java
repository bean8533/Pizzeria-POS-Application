public interface Account
{
    //attributes
    String phoneNumber = null;
    String password = null;
    String name = null;
    boolean employeeStatus = false;
    boolean managerStatus = false;

    //CreateAccount method
    public void createAccount(String phoneNumber, String password, String name, boolean employeeStatus, boolean managerStatus);

    //changeUsername method
    public void changeUsername(String phoneNumber);

    //changePassword method
    public void changePassword(String password);

    //login method
    public void login(String phoneNumber, String password);
    
}
