public class Account
{
    private String phoneNumber;
    private String password;
    private String name;
    private boolean employeeStatus;
    private boolean managerStatus;

    public Account(String phoneNumber, String password, String name, boolean employeeStatus, boolean managerStatus)
    {
        this.phoneNumber = phoneNumber;
        this.password = password;
        this.name = name;
        this.employeeStatus = employeeStatus;
        this.managerStatus = managerStatus;
    }
}
