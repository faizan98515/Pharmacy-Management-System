import java.io.*;
import java.util.ArrayList;

public class Manager implements Serializable{

    private String CNIC;
    private String name;
    private int age;
    private String address;
    private String occupation;
    private String uniquePassword;

    public Manager(String cnic, String name, int age, String address, String occupation, String password){
        this.CNIC = cnic;
        this.name = name;
        this.age = age;
        this.address = address;
        this.occupation = occupation;
        this.uniquePassword = password;
        this.saveToFile();
    }
    public void saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("Manager.dat"))) {
            oos.writeObject(this);
            System.out.println("Manager saved to Manager.dat");
        } catch (IOException e) {
            System.out.println("Manager could not be saved");
        }
    }
    public static void loadFromFile() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("Manager.dat"))) {
            Manager manager = (Manager) ois.readObject();
            System.out.println("Manager loaded from Manager.dat");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Manager could not be loaded");
        }
    }

}