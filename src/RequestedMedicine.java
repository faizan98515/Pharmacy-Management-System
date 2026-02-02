import java.io.Serializable;

public class RequestedMedicine implements Serializable {
    private String requestedMedicineName;
    private double requestedMedicineQuantity;
    private String requestedMedicinePotency;
    private String requestedMedicineFormula;
    public RequestedMedicine(String name, double quantity, String potency){
        this.requestedMedicineName = name;
        this.requestedMedicineQuantity = quantity;
        this.requestedMedicinePotency = potency;
    }

    public String getRequestedMedicineName() {
        return requestedMedicineName;
    }

    public double getRequestedMedicineQuantity() {
        return requestedMedicineQuantity;
    }

    public String getRequestedMedicineFormula() {
        return requestedMedicineFormula;
    }

    public String getRequestedMedicinePotency() {
        return requestedMedicinePotency;
    }

    public void setRequestedMedicineName(String requestedMedicineName) {
        this.requestedMedicineName = requestedMedicineName;
    }

    public void setRequestedMedicineQuantity(double requestedMedicineQuantity) {
        this.requestedMedicineQuantity = requestedMedicineQuantity;
    }

    public void setRequestedMedicineFormula(String requestedMedicineFormula) {
        this.requestedMedicineFormula = requestedMedicineFormula;
    }

    public void setRequestedMedicinePotency(String requestedMedicinePotency) {
        this.requestedMedicinePotency = requestedMedicinePotency;
    }
    public String toString(){
        return ("Name: " + this.getRequestedMedicineName() + "   Potency: " + this.getRequestedMedicinePotency() + "   Quantity: " + this.getRequestedMedicineQuantity()  );
    }

}
