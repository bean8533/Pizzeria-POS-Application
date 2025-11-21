package src;

import src.Account;

public class Customer implements Account {

  // Class Attributes
  private String phoneNumber;
  private String password;
  private String name;

  public Customer(String phoneNumber, String password, String name) {
    this.phoneNumber = phoneNumber;
    this.password = password;
    this.name = name;
  }

  @Override
  public void createAccount(String phoneNumber, String password, String name) {
      this.phoneNumber = phoneNumber;
      this.password = password;
      this.name = name;

      AccountDatabase.saveAccount(this);
  }

  @Override
  public void changeUsername(String phoneNumber) {
      this.phoneNumber = phoneNumber;
    }

    @Override
    public void changePassword(String password) {
      this.password = password;
    }

    @Override
    public void login(String phoneNumber, String password) {
        // optional 
    }

    public String getPhoneNumber() { 
      return phoneNumber; 
    }
  
    public String getPassword() { 
      return password; 
    }
  
    public String getName() { 
      return name; 
    }
  
    @Override
    public String toString() {
        return phoneNumber + "," + password + "," + name;
    }
}
