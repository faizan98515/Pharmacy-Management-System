import java.io.Serializable;

public class SalesMan extends Employee implements Serializable {
    private String occupation;
    private String workExperience;
    private String qualification;
    private String uniquePassword;
    private double totalMonthlySalary;

    public SalesMan(String cnic, String name, int age, String address, String occupation, String workExperience, String qualification, String password){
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

    public double calculateMonthlySalary(){
        return this.totalMonthlySalary;
    }
}
