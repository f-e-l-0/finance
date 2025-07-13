import javax.print.DocFlavor;

public class User {
    private String firstName;
    private String lastName;
    private String pin;
    private String email;

    public User(String firstName, String lastName, String pin, String mail) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.pin = pin;
        this.email = email;
    }

    public User() {

    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getPin() {
        return pin;
    }

    public void setPin(String pin) {
        this.pin = pin;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {


        this.email = email;
    }

    public boolean isValidDetails () {
        return isValidFirstName()&& isValidLastName()&& isValidPin()&& isValidEmail();

    }

    public boolean isValidFirstName() {
        if (firstName==null|| firstName.trim().isEmpty()){
            System.out.println("name cannot be empty");
            return false;

        }


        return true;

    }

    public boolean isValidLastName() {
        if (lastName==null||firstName.trim().isEmpty()) {
            System.out.println("name cannot be empty");

            return false;
        }
        return true;

    }
    public boolean isValidPin(){
        if (pin==null||!pin.matches("\\d{4}")){
            System.out.println("the pin must contain four digits");
            return false;

        }
        return true;

    }
    public boolean isValidEmail(){
        if (email==null||!email.matches("^[\\W.-]+@[\\W.-]+.[a-zA-Z]{2,6}$")){
            System.out.println("incorrect email");
            return false;
        }
        return true;

    }
}