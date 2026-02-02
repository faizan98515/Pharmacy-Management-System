import java.io.Serializable;

public class Customer implements Serializable {
    private static int counter = 0;
    private int customerID;
    private String name;
    private int age;
    private String address;
    private String contactInfo;
    public Customer(String name, int age, String address, String contactInfo){
        this.customerID = counter;
        this.name = name;
        this.age = age;
        this.address = address;
        this.contactInfo = contactInfo;
        counter++;
    }

    public int getCustomerID() {
        return customerID;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getAddress() {
        return address;
    }

    public String getContactInfo() {
        return contactInfo;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setContactInfo(String contactInfo) {
        this.contactInfo = contactInfo;
    }
    public String toString(){
        return ("Name: " + this.getName() + "   Age: " + this.getAge() + "   Contact info: " + this.getContactInfo());
    }
}
