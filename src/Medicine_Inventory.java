import java.io.*;
import java.util.ArrayList;
import java.util.Formatter;

public class Medicine_Inventory implements Serializable {
    private static ArrayList<Medicine> listOfMedicines = new ArrayList<>();

    public Medicine_Inventory(ArrayList<Medicine> medList){
        listOfMedicines = medList;
    }

    public static ArrayList<Medicine> getListOfMedicines() {
        return listOfMedicines;
    }


    public static void addMedicine(Medicine medicine){
        loadFromFile();
        listOfMedicines.add(medicine);
        saveToFile();
    }
    public static void removeMedicine(Medicine medicine){
        loadFromFile();
        listOfMedicines.remove(medicine);
        saveToFile();
    }
    public static void saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("medicineInventory.dat"))) {
            oos.writeObject(listOfMedicines);
            System.out.println("Medicine list saved to medicineInventory.dat ");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public static void loadFromFile() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("medicineInventory.dat"))) {
            listOfMedicines = (ArrayList<Medicine>) ois.readObject();
            System.out.println("Medicine list loaded from medicineInventory.dat");
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public static void medicineInventoryReport(){
        try{
            loadFromFile();
            Formatter writer = new Formatter(new File("Medicine Inventory Report.txt"));
            for(Medicine m: listOfMedicines){
                writer.format("%s\n\n", m.toString());
            }
            writer.flush();
            saveToFile();
        }
        catch(FileNotFoundException fnfe){
            System.out.println("File could not be saved");
        }
    }
    public static ArrayList<Medicine> searchMedicineByName (String searchName) throws NullPointerException {
        ArrayList<Medicine> foundMedicines = new ArrayList<>();
        String givenName = searchName.toLowerCase();
        String medName;
        loadFromFile();

        for (Medicine medicine : listOfMedicines) {
                medName = medicine.getName().toLowerCase();
                if ((medName.startsWith(givenName))) {
                    foundMedicines.add(medicine);
                }
        }
        if (!(foundMedicines.isEmpty())) {
            return foundMedicines;

        } else {
                return null;
        }
    }
    public static ArrayList<Medicine> searchMedicineByFormula(String formula){
        ArrayList<Medicine> foundMedicines = new ArrayList<>();
        String givenFormula = formula.toLowerCase();
        String medFormula;
        loadFromFile();

        for(Medicine medicine: listOfMedicines){
            medFormula = medicine.getFormula().toLowerCase();
            if(medFormula.contains(givenFormula)){
                foundMedicines.add(medicine);
            }
        }
        if(!(foundMedicines.isEmpty())){
            return foundMedicines;
        }else{
            return null;
        }
    }
    public static Medicine getMedicine(RequestedMedicine requestedMedicine) {
        loadFromFile();

        for (Medicine medicine : listOfMedicines) {
            if (medicine.getName().equalsIgnoreCase(requestedMedicine.getRequestedMedicineName())) {
                return medicine; // Return the matching medicine
            }
        }

        return null;
    }
    public static Medicine getMedicine(ReturnedMedicine returnedMedicine) {
        loadFromFile();

        for (Medicine medicine : listOfMedicines) {
            if (medicine.getName().equalsIgnoreCase(returnedMedicine.getReturnedMedicineName()) &&
                    medicine.getPotency().equalsIgnoreCase(returnedMedicine.getReturnedMedicinePotency())) {
                return medicine; // Return the matching medicine
            }
        }

        return null;
    }
    public static Medicine getMedicine(Medicine returnedMedicine) {
        loadFromFile();

        for (Medicine medicine : listOfMedicines) {
            if (medicine.getName().equalsIgnoreCase(returnedMedicine.getName()) &&
                    medicine.getPotency().equalsIgnoreCase(returnedMedicine.getPotency())) {
                return medicine;
            }
        }

        return null;
    }

    public static ArrayList<Medicine> medicinesToPurchase(){
        loadFromFile();
        ArrayList <Medicine> foundMedicines = new ArrayList<>();
        for(Medicine m : listOfMedicines){
            if(m.getQuantity() < 50){
                foundMedicines.add(m);
            }
        }
        return foundMedicines.isEmpty() ? null : foundMedicines;
    }
}
