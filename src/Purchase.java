import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;

public class Purchase implements Serializable {

    private static int counter = 0;
    private int purchaseId;
    private ArrayList<Medicine> receivedMedicines;
    private double totalPurchaseAmount;
    private Date purchaseDate;
    private Supplier purchasedFrom;

    public Purchase(ArrayList<Medicine> receivedMedicines, Supplier purchasedFrom) {
        this.purchaseId = counter++;
        this.receivedMedicines = receivedMedicines;
        this.purchaseDate = new Date();
        this.purchasedFrom = purchasedFrom;
        this.processPurchase();
    }

    public Date getPurchaseDate() {
        return this.purchaseDate;
    }

    public Supplier getPurchasedFrom() {
        return this.purchasedFrom;
    }

    public ArrayList<Medicine> getReceivedMedicines() {
        return receivedMedicines;
    }

    public double getTotalPurchaseAmount() {
        return totalPurchaseAmount;
    }

    public int getPurchaseId() {
        return this.purchaseId;
    }

    private void processPurchase() {
        updateInventory();
        calculateTotalPurchaseAmount();
        saveToFile();
    }

    private void updateInventory() {
        for (Medicine receivedMedicine : this.receivedMedicines) {
            Medicine medicine = Medicine_Inventory.getMedicine(receivedMedicine);
            if (medicine != null) {
                double newQuantity = medicine.getQuantity() + receivedMedicine.getQuantity();
                medicine.updateQuantity(newQuantity);
            } else {
                // If the medicine is not in inventory, add it to the inventory
                Medicine_Inventory.addMedicine(new Medicine(
                        receivedMedicine.getName(),
                        receivedMedicine.getManufacturer(),
                        receivedMedicine.getFormula(),
                        receivedMedicine.getPotency(),
                        receivedMedicine.getExpiryDate(),
                        receivedMedicine.getQuantity(),
                        receivedMedicine.getQuantityInOnePack(),
                        receivedMedicine.getCostPrice(),
                        receivedMedicine.getSalePrice(),
                        receivedMedicine.getDemand()
                ));
            }
        }
        Medicine_Inventory.saveToFile();
    }


    private void calculateTotalPurchaseAmount() {
        for (Medicine receivedMedicine : this.receivedMedicines) {
            this.totalPurchaseAmount += receivedMedicine.getCostPrice() * receivedMedicine.getQuantity();
        }
    }

    private void saveToFile() {
        PurchaseHistory.addPurchase(this);
        PurchaseHistory.saveToFile();
    }

    @Override
    public String toString() {
        StringBuilder purchaseDetails = new StringBuilder("Purchase ID: " + this.purchaseId + "\nPurchase Date: " + this.purchaseDate
                + "\nPurchased From: " + this.purchasedFrom + "\nReceived Medicines:\n");

        for (Medicine rm : this.receivedMedicines) {
            purchaseDetails.append(rm.toString()).append("\n");
        }

        purchaseDetails.append("\nTotal Purchase Amount: ").append(this.totalPurchaseAmount);

        return purchaseDetails.toString();
    }
}
