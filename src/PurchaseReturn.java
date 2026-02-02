import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;

public class PurchaseReturn implements Serializable {

    private static int counter = 0;
    private int returnId;
    private ArrayList<Medicine> returnedMedicines;
    private double totalReturnAmount;
    private Date returnDate;
    private Supplier returnTo;

    public PurchaseReturn(ArrayList<Medicine> returnedMedicines, Supplier returnTo) {
        this.returnId = counter++;
        this.returnedMedicines = returnedMedicines;
        this.returnDate = new Date();
        this.returnTo = returnTo;
        this.processReturn();
    }

    public ArrayList<Medicine> getReturnedMedicines() {
        return returnedMedicines;
    }

    public Date getReturnDate() {
        return returnDate;
    }

    public Supplier getReturnTo() {
        return returnTo;
    }

    public double getTotalReturnAmount() {
        return totalReturnAmount;
    }

    public int getReturnId() {
        return returnId;
    }

    private void processReturn() {
        updateInventory();
        calculateTotalReturnAmount();
        saveToFile();
    }

    private void updateInventory() {
        for (Medicine returnedMedicine : this.returnedMedicines) {
            Medicine medicine = Medicine_Inventory.getMedicine(returnedMedicine);
            if (medicine != null) {
                double newQuantity = medicine.getQuantity() - returnedMedicine.getQuantity();
                medicine.updateQuantity(newQuantity);
            }
        }
        Medicine_Inventory.saveToFile();
    }

    private void calculateTotalReturnAmount() {
        for (Medicine returnedMedicine : this.returnedMedicines) {
            this.totalReturnAmount += returnedMedicine.getCostPrice() * returnedMedicine.getQuantity();
        }
    }

    private void saveToFile() {
        PurchaseHistory.removePurchaseReturn(this);
        PurchaseHistory.saveToFile();
    }

    @Override
    public String toString() {
        StringBuilder returnDetails = new StringBuilder("Return ID: " + this.returnId + "\nReturn Date: " + this.returnDate
                + "\nReturn To: " + this.returnTo + "\nReturned Medicines:\n");

        for (Medicine rm : this.returnedMedicines) {
            returnDetails.append(rm.toString()).append("\n");
        }

        returnDetails.append("\nTotal Return Amount: ").append(this.totalReturnAmount);

        return returnDetails.toString();
    }
}
