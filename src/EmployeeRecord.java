import java.io.*;
import java.util.Formatter;
import java.util.ArrayList;

public class EmployeeRecord implements Serializable {
    private static ArrayList<Employee> employees = new ArrayList<>();

    public static void addEmployee(Employee employee){
        employees.add(employee);
        saveToFile();
    }
    public static void removeEmployee(Employee employee){
        loadFromFile();
        employees.remove(employee);
        saveToFile();
    }

    public static ArrayList<Employee> getEmployees() {
        return employees;
    }

    public static void saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("EmployeeRecord.dat"))) {
            oos.writeObject(employees);
            System.out.println("Employees record saved to EmployeeRecord.dat");
        } catch (IOException e) {
            e.toString();
        }
    }
    public static void loadFromFile() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("EmployeeRecord.dat"))) {
            employees = (ArrayList<Employee>) ois.readObject();
            System.out.println("Employee record loaded from EmployeeRecord.dat");
        } catch (IOException | ClassNotFoundException e) {
            e.toString();
        }
    }
    public static void generateEmployeeRecord(){
        try{
            Formatter writer = new Formatter(new File("Employee Record.txt"));
            for(Employee e: employees){
                writer.format("%s\n\n", e);
            }
            writer.flush();
            saveToFile();
        }
        catch(FileNotFoundException fnfe){
            System.out.println("File could not be saved");
        }
    }
}
