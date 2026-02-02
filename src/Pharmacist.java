import java.io.Serializable;
import java.util.Scanner;

public class Pharmacist extends Employee implements Serializable {
    private String occupation;
    private String workExperience;
    private String qualification;
    private String uniquePassword;
    private double totalMonthlySalary;

    public Pharmacist(String cnic, String name, int age, String address, String occupation, String workExperience, String qualification, String password){
        super(cnic, name, age, address);
        this.occupation = occupation;
        this.workExperience = workExperience;
        this.qualification = qualification;
        this.uniquePassword = password;
        EmployeeRecord.addEmployee(this);
    }

    public String getUniquePassword() {
        return uniquePassword;
    }

    public void setUniquePassword(String uniquePassword) {
        this.uniquePassword = uniquePassword;
    }

    public void setTotalMonthlySalary(double salary){
        this.totalMonthlySalary = salary;
    }

    public double calculateMonthlySalary(){
        return this.totalMonthlySalary;
    }

    public String toString(){
        return (super.toString() + "\n" + "Occupation: " + this.occupation + "Work experience: " + this.workExperience + "\n" + "Qualification: " + this.qualification);
    }
}
