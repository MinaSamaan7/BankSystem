public class clsPerson {

    private String firstName;
    private String lastName;
    private String email;
    private String phone;

    public clsPerson(String firstName, String lastName, String email, String phone) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String fullName(){
        return firstName + " " + lastName;
    }

    public void print(){
        System.out.println("\nInfo:");
        System.out.println("___________________");
        System.out.println("FirstName: " + firstName);
        System.out.println("LastName : " + lastName);
        System.out.println("Full Name: " + fullName());
        System.out.println("Email    : " + email);
        System.out.println("Phone    : " + phone);
        System.out.println("___________________\n");
    }

}
