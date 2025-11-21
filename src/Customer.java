package src;

public class Customer implements Account
{
    //attributes
    String phoneNumber = null;
    String password = null;
    String name = null;
    boolean employeeStatus = false;
    boolean managerStatus = false;

    //CreateAccount method
    public void createAccount(String phoneNumber, String password, String name) {
        this.phoneNumber = phoneNumber;
        this.password = password;
        this.name = name;
        this.employeeStatus = false;
        this.managerStatus = false;
    }

    //changeUsername method
    public void changeUsername(String phoneNumber) {
        this.password = password;
    }

    //changePassword method
    public void changePassword(String password) {
        this.password = password;
    }

    //login method
    public void login(String phoneNumber, String password) {
        //unfinished
    }

}
