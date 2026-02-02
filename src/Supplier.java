import java.io.Serializable;

public class Supplier implements Serializable {

    private static int counter = 0;
    private int supplierID;
    private String name;
    private String contactInfo;
    private String address;

    public Supplier(String name, String contactInfo, String address) {
        this.supplierID = counter++;
        this.name = name;
        this.contactInfo = contactInfo;
        this.address = address;
    }

    public int getSupplierID() {
        return supplierID;
    }

    public String getName() {
        return name;
    }

    public String getContactInfo() {
        return contactInfo;
    }

    public String getAddress() {
        return address;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setContactInfo(String contactInfo) {
        this.contactInfo = contactInfo;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "Supplier ID: " + this.supplierID + "\nName: " + this.name + "\nContact Info: " + this.contactInfo + "\nAddress: " + this.address;
    }
}
