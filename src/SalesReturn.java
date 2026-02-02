import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;

public class SalesReturn implements Serializable {

    private static int counter = 0;
    private int returnId;
    private ArrayList<ReturnedMedicine> returnedMedicines;
    private ArrayList<Double> returnAmountForEachMedicine = new ArrayList<>();
    private double totalReturnAmount;
    private Date returnDate;
    private Customer returnFrom;

    public SalesReturn(ArrayList<ReturnedMedicine> returnedMedicines,  Customer returnFrom ) {
        this.returnId = counter;
        this.returnedMedicines = returnedMedicines;
        this.returnDate = new Date();
        this.returnFrom = returnFrom;
        counter++;
        this.processReturn();
    }

    public ArrayList<ReturnedMedicine> getReturnedMedicines() {
        return returnedMedicines;
    }

    public Date getReturnDate() {
        return returnDate;
    }

    public Customer getReturnFrom() {
        return returnFrom;
    }

    public double getTotalReturnAmount() {
        return totalReturnAmount;
    }

    public ArrayList<Double> getReturnAmountForEachMedicine() {
        return returnAmountForEachMedicine;
    }

    public int getReturnId() {
        return returnId;
    }

    public void processReturn() {
        for (ReturnedMedicine returnedMedicine : this.returnedMedicines) {
            // Update the quantity in medicine inventory
            try {
                Medicine medicine = Medicine_Inventory.getMedicine(returnedMedicine);
                if (medicine != null) {
                    // Increase the quantity of the Medicine object in the inventory
                    double newQuantity = medicine.getQuantity() + returnedMedicine.getReturnedMedicineQuantity();
                    medicine.updateQuantity(newQuantity);
                    returnAmountForEachMedicine.add(medicine.getSalePrice() * returnedMedicine.getReturnedMedicineQuantity());
                }
            } catch (NullPointerException nullPointerException) {
                System.out.println(nullPointerException);
            }
        }
        // Calculate the total amount of sale return
        this.calculateTotalReturnAmount();

        // Deduct the quantity and sale return amount from the sale object
        this.deductionFromSale();

        // Save the updated sales in Sales History
        SalesHistory.saveToFile();

        // Save the updated inventory in file
        Medicine_Inventory.saveToFile();

        // Update the net sales
        SalesHistory.netSales();
        }

    public void calculateTotalReturnAmount() {
        for (double returnAmount : returnAmountForEachMedicine) {
            this.totalReturnAmount += returnAmount;
        }
    }
    public void deductionFromSale() {
        for (ReturnedMedicine returnedMedicine : this.returnedMedicines) {
            Sale sale = SalesHistory.getSale(returnedMedicine);

            if (sale != null) {
                sale.setTotalSaleAmountWithDiscount(sale.getTotalSaleAmountWithDiscount() - this.getTotalReturnAmount());
                sale.setTotalSaleAmountWithoutDiscount(sale.getTotalSaleAmountWithoutDiscount() - this.getTotalReturnAmount());

                for (RequestedMedicine requestedMedicine : sale.getRequestedMedicines()) {
                    if (requestedMedicine.getRequestedMedicineName().equalsIgnoreCase(returnedMedicine.getReturnedMedicineName()) && requestedMedicine.getRequestedMedicinePotency().equalsIgnoreCase(returnedMedicine.getReturnedMedicinePotency())) {
                        double newQuantity = requestedMedicine.getRequestedMedicineQuantity() - returnedMedicine.getReturnedMedicineQuantity();
                        requestedMedicine.setRequestedMedicineQuantity(newQuantity);
                    }
                }
            }
        }
    }
    public String toString() {
        StringBuilder returnDetails = new StringBuilder("SalesReturn ID: " + this.returnId + "\nReturn Date: " + this.returnDate
                + "\nReturn from: " + this.returnFrom  + "\nReturned Medicines:\n");

        for (ReturnedMedicine rm : this.returnedMedicines) {
            returnDetails.append(rm.toString()).append("\n");
        }

        returnDetails.append("\nTotal Return Amount: ").append(this.totalReturnAmount);

        return returnDetails.toString();
    }
}

