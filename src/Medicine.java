import java.io.Serializable;
import java.util.Date;

public class Medicine implements Serializable {
    private static int counter = 0;
    private int medicineID;
    private String name;
    private String manufacturer;
    private String formula;
    private String potency;
    private String expiryDate;
    private double quantity;
    private double quantityInOnePack;
    private double costPricePerUnit;
    private double salePricePerUnit;
    private String demand;

    public Medicine(String name, String manufacturer,String formula, String potency,String expiryDate, double quantity, double quantityInOnePack ,double costPrice, double salePrice, String demand){
        this.medicineID = counter;
        this.name = name;
        this.manufacturer = manufacturer;
        this.formula = formula;
        this.potency = potency;
        this.expiryDate = expiryDate;
        this.quantity = quantity;
        this.quantityInOnePack = quantityInOnePack;
        this.costPricePerUnit = costPrice;
        this.salePricePerUnit = salePrice;
        this.demand = demand;
        counter++;
        Medicine_Inventory.addMedicine(this);
    }

    public int getMedicineID() {
        return medicineID;
    }

    public String getName() {
        return name;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public String getFormula() {
        return formula;
    }

    public String getPotency() {
        return potency;
    }

    public String getExpiryDate() {
        return expiryDate;
    }

    public double getQuantity() {
        return quantity;
    }

    public double getQuantityInOnePack() {
        return quantityInOnePack;
    }

    public double getCostPrice() {
        return costPricePerUnit;
    }

    public double getSalePrice() {
        return salePricePerUnit;
    }

    public String getDemand() {
        return demand;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public void setFormula(String formula) {
        this.formula = formula;
    }

    public void setPotency(String potency) {
        this.potency = potency;
    }

    public void setExpiryDate(String expiryDate) {
        this.expiryDate = expiryDate;
    }

    public void setQuantity(double quantity) {
        this.quantity = quantity;
    }

    public void setQuantityInOnePack(double quantityInOnePack) {
        this.quantityInOnePack = quantityInOnePack;
    }

    public void setCostPrice(double costPrice) {
        this.costPricePerUnit = costPrice;
    }

    public void setSalePrice(double salePrice) {
        this.salePricePerUnit = salePrice;
    }

    public void setDemand(String demand) {
        this.demand = demand;
    }

    public String toString(){
        return ("Medicine ID: " + this.getMedicineID() + "\n" + "Medicine name: " + this.getName() + "\n" + "Manufacturer: " + this.getManufacturer() + "\n" + "Expiry Date: " + this.getExpiryDate() + "\n" + "Quantity: " + this.getQuantity() + "\n" + "Cost Price: " + this.getCostPrice() + "\n" + "Sale Price: " + this.getSalePrice() + "\n" + "Demand: " + this.getDemand() + "\n");
    }
    public void updateQuantity(double newQuantity){
        this.quantity = newQuantity;
    }
    public void updatePrice(double newCostPrice, double newSalePrice){
        this.costPricePerUnit = newCostPrice;
        this.salePricePerUnit = newSalePrice;
    }
}
