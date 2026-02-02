import java.io.Serializable;
import java.util.ArrayList;
import java.util.Scanner;

public class Employee implements Serializable {
    private static int counter = 1;
    private int employeeID;
    private String CNIC;
    private String name;
    private int age;
    private String address;

    public Employee(String cnic, String name, int age, String address) {
        this.employeeID = counter;
        this.CNIC = cnic;
        this.name = name;
        this.age = age;
        this.address = address;
        counter++;
    }

    public int getEmployeeID() {
        return employeeID;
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

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String toString(){
        return ("Employee ID: " + this.getEmployeeID() + "\n" + "CNIC number: " + this.CNIC + "\n" + "Employee name: " + this.getName() + "\n" + "Age: " + this.getAge() + "\n" + "Address: " + this.getAddress());
    }
}
