import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;

public class Sale implements Serializable {

    private static int counter = 0;
    private static double discountAllowed;
    private int saleId;
    private ArrayList<RequestedMedicine> requestedMedicines = new ArrayList<>();
    private ArrayList<Double> saleAmountForEachMedicine = new ArrayList<>();
    private double totalSaleAmountWithoutDiscount;
    private double totalSaleAmountWithDiscount;
    private Date saleDate;
    private Customer soldTo;

    // Constructor
    public Sale(ArrayList<RequestedMedicine> requestedMedicines, Customer soldTo) {
        this.saleId = counter;
        this.requestedMedicines = requestedMedicines;
        this.saleDate = new Date();
        this.soldTo = soldTo;
        counter++;
        this.processSale();
        SalesHistory.addSale(this);
    }

    public Date getSaleDate() {
        return this.saleDate;
    }

    public Customer getSoldTo() {
        return this.soldTo;
    }

    public ArrayList<RequestedMedicine> getRequestedMedicines() {
        return requestedMedicines;
    }

    public double getTotalSaleAmountWithoutDiscount() {
        return totalSaleAmountWithoutDiscount;
    }

    public double getTotalSaleAmountWithDiscount() {
        return totalSaleAmountWithDiscount;
    }

    public int getSaleId() {
        return this.saleId;
    }

    public void setRequestedMedicines(ArrayList<RequestedMedicine> requestedMedicines) {
        this.requestedMedicines = requestedMedicines;
    }

    public static double getDiscountAllowed() {
        return discountAllowed;
    }

    public static void setDiscountAllowed(double discount) {
        discountAllowed = discount;
    }

    public void setTotalSaleAmountWithDiscount(double totalSaleAmountWithDiscount) {
        this.totalSaleAmountWithDiscount = totalSaleAmountWithDiscount;
    }

    public void setTotalSaleAmountWithoutDiscount(double totalSaleAmountWithoutDiscount) {
        this.totalSaleAmountWithoutDiscount = totalSaleAmountWithoutDiscount;
    }

    public void processSale() {
        // If all requested medicines are available, proceed with the sale
        for (RequestedMedicine requestedMedicine : this.requestedMedicines) {
            try {
                Medicine medicine = Medicine_Inventory.getMedicine(requestedMedicine);
                if (medicine != null) {
                    // Deduct the quantity of the Medicine object in the inventory
                    double newQuantity = medicine.getQuantity() - requestedMedicine.getRequestedMedicineQuantity();
                    medicine.updateQuantity(newQuantity);
                }
            } catch (NullPointerException nullPointerException) {
                System.out.println(nullPointerException);
            }
        }
        // Save the updated inventory in file
        Medicine_Inventory.saveToFile();

        // Calculate the amount of sale for each medicine
        calculateSaleAmountForEachMedicine();

        // Calculate the total amount of sale without discount
        calculateSaleAmountWithoutDiscount();

        // Calculate the total amount of sale with discount
        calculateSaleAmountWithDiscount();
    }

    public void calculateSaleAmountForEachMedicine() {
        for (RequestedMedicine requestedMedicine : this.requestedMedicines) {
            Medicine medicine = Medicine_Inventory.getMedicine(requestedMedicine);
            if (medicine != null) {
                this.saleAmountForEachMedicine.add(medicine.getSalePrice() * requestedMedicine.getRequestedMedicineQuantity());
            }
        }
    }

    public void calculateSaleAmountWithoutDiscount() {
        for (double saleAmount : this.saleAmountForEachMedicine) {
            this.totalSaleAmountWithoutDiscount = this.totalSaleAmountWithoutDiscount + saleAmount;
        }
    }
    public void calculateSaleAmountWithDiscount(){
        double discount = (getDiscountAllowed()/100) * this.totalSaleAmountWithoutDiscount;
        this.totalSaleAmountWithDiscount = this.totalSaleAmountWithoutDiscount - discount;
    }
    public void removeRequestedMedicine(RequestedMedicine requestedMedicine){
        this.requestedMedicines.remove(requestedMedicine);
    }

    public String toString() {
        String saleDetails = "sale ID: " + this.getSaleId() + "\n" +
                "Date: " + this.saleDate.toString() + "\n" + "Sold to: " + "\n" + this.getSoldTo().toString() + "\n\n" +
                "Medicines Sold: " + "\n";

        for (RequestedMedicine rm : this.requestedMedicines) {
            saleDetails += rm.toString() + "   Sale price per unit: " + Medicine_Inventory.getMedicine(rm).getSalePrice() + "   Amount: " + rm.getRequestedMedicineQuantity() * Medicine_Inventory.getMedicine(rm).getSalePrice() + "\n" ;
        }
        saleDetails += "\n" + "Total Sale Amount: " + this.totalSaleAmountWithoutDiscount + "\n"
                + "Discount: " + getDiscountAllowed() + "%" + "\n"
                + "Total Sale Amount with discount: " + this.totalSaleAmountWithDiscount;

        return saleDetails;
    }
}

