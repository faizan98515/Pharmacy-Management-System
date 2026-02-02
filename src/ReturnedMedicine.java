import java.io.Serializable;

public class ReturnedMedicine implements Serializable {
    private String returnedMedicineName;
    private double returnedMedicineQuantity;
    private String returnedMedicinePotency;
    private String returnedMedicineFormula;

    public ReturnedMedicine(String name, double quantity, String potency) {
        this.returnedMedicineName = name;
        this.returnedMedicineQuantity = quantity;
        this.returnedMedicinePotency = potency;
    }

    public String getReturnedMedicineName() {
        return returnedMedicineName;
    }

    public double getReturnedMedicineQuantity() {
        return returnedMedicineQuantity;
    }

    public String getReturnedMedicineFormula() {
        return returnedMedicineFormula;
    }

    public String getReturnedMedicinePotency() {
        return returnedMedicinePotency;
    }

    public void setReturnedMedicineName(String returnedMedicineName) {
        this.returnedMedicineName = returnedMedicineName;
    }

    public void setReturnedMedicineQuantity(int returnedMedicineQuantity) {
        this.returnedMedicineQuantity = returnedMedicineQuantity;
    }

    public void setReturnedMedicineFormula(String returnedMedicineFormula) {
        this.returnedMedicineFormula = returnedMedicineFormula;
    }

    public void setReturnedMedicinePotency(String returnedMedicinePotency) {
        this.returnedMedicinePotency = returnedMedicinePotency;
    }

    public String toString() {
        return ("Name: " + this.getReturnedMedicineName() + "   Potency: " + this.getReturnedMedicinePotency()
                + "   Quantity: " + this.getReturnedMedicineQuantity());
    }
}

