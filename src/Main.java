import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Date;
import java.util.Formatter;
import java.util.Scanner;

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static void main(String[] args) {
//        Medicine medicine1 = new Medicine("Paracetamol", "ABC Pharmaceuticals", "Tablet", "500mg", "2023-12-31", 100, 10, 2.5, 5.0, "High");
//        Medicine medicine2 = new Medicine("Ibuprofen", "XYZ Pharma", "Capsule", "200mg", "2023-11-30", 50, 5, 3.0, 6.5, "Medium");
//        Medicine medicine3 = new Medicine("Ciprofloxacin", "MediLife", "Tablet", "250mg", "2023-12-15", 80, 8, 4.0, 8.0, "Low");
//        Medicine medicine4 = new Medicine("Aspirin", "Generic Meds", "Tablet", "100mg", "2023-11-30", 120, 12, 1.0, 2.0, "High");
//        Medicine medicine5 = new Medicine("Omeprazole", "Healthy Pharmaceuticals", "Capsule", "20mg", "2023-12-31", 60, 6, 5.5, 10.0, "Medium");
//        Medicine medicine6 = new Medicine("Amoxicillin", "Wellness Drugs", "Capsule", "500mg", "2023-12-15", 90, 9, 3.5, 7.0, "Low");
//        Medicine medicine7 = new Medicine("Diazepam", "Mega Cure", "Tablet", "10mg", "20235-11-30", 40, 4, 2.0, 4.5, "Medium");
//        Medicine medicine8 = new Medicine("Lisinopril", "Pharma Haven", "Tablet", "5mg", "2023-12-31", 70, 7, 4.5, 9.0, "High");
//        Medicine medicine9 = new Medicine("Simvastatin", "Cure Express", "Tablet", "20mg", "2023-12-15", 110, 11, 6.0, 12.0, "Low");
//        Medicine medicine10 = new Medicine("Prednisone", "Swift Pharma", "Tablet", "10mg", "2023-11-30", 30, 3, 2.8, 5.5, "High");
//        Medicine_Inventory.getListOfMedicines().add(medicine1);
//        Medicine_Inventory.getListOfMedicines().add(medicine2);
//        Medicine_Inventory.getListOfMedicines().add(medicine3);
//        Medicine_Inventory.getListOfMedicines().add(medicine4);
//        Medicine_Inventory.getListOfMedicines().add(medicine5);
//        Medicine_Inventory.getListOfMedicines().add(medicine6);
//        Medicine_Inventory.getListOfMedicines().add(medicine7);
//        Medicine_Inventory.getListOfMedicines().add(medicine8);
//        Medicine_Inventory.getListOfMedicines().add(medicine9);
//        Medicine_Inventory.getListOfMedicines().add(medicine10);


        System.out.println("\n\n-------------------------------- Welcome to Pharmacy Management System! --------------------------------\n\n");
        while(true) {
            System.out.println("Which operations do you want to perform:\n");
            System.out.println("1. Registration");
            System.out.println("2. Sale");
            System.out.println("3. Sale Return");
            System.out.println("4. Check Sales History and generate report");
            System.out.println("5. Purchase");
            System.out.println("6. Purchase Return");
            System.out.println("7. Check Purchase History and generate report");
            System.out.println("8. Check Employee Record and generate report");
            System.out.println("9. Search a Medicine in the inventory");
            System.out.println("10.Generate a medicine inventory report");

            Scanner sc = new Scanner(System.in);
            int chosenOption = sc.nextInt();

            switch (chosenOption) {
                case 1:
                    registration();
                    break;

                case 2:
                    sale();
                    break;

                case 3:
                    saleReturn();
                    break;

                case 4:
                    checkSalesHistory();
                    break;

                case 5:
                    purchase();
                    break;

                case 6:
                    purchaseReturn();
                    break;

                case 7:
                    checkPurchaseHistory();
                    break;

                case 8:
                    checkEmployeeRecord();
                    break;

                case 9:
                    searchMedicineInTheInventory();
                    break;

                case 10:
                    generateMedicineInventoryReport();
                    break;

                default:
                    System.out.println("Invalid option! Please select a valid option");
                    break;
            }

            System.out.println("Press 0 to terminate the system");
            System.out.println("Press 1 to continue");
            int option = sc.nextInt();
            if(option == 0){
                break;
            }
        }
    }
    public static void registration(){
        System.out.println("Register as:\n");
        System.out.println("1. Manager");
        System.out.println("2. Pharmacist");
        System.out.println("3. Sales Man");
        Scanner sc = new Scanner(System.in);
        int chosenOption = sc.nextInt();

        switch (chosenOption){
            case 1:
                System.out.println("Enter your CNIC: ");
                String cnic =  sc.nextLine();
                System.out.println("Enter your name: ");
                String name = sc.nextLine();
                System.out.println("Enter your age: ");
                int age = sc.nextInt();
                System.out.println("Enter your address:");
                String address = sc.nextLine();
                System.out.println("Enter your occupation:");
                String occupation = sc.nextLine();
                System.out.println("Enter your password to set:");
                String password = sc.nextLine();
                Manager manager = new Manager(cnic, name, age, address, occupation, password);
                System.out.println("You are successfully registered as a manager!");
                break;

            case 2:
                System.out.println("Enter your CNIC: ");
                String phCnic =  sc.nextLine();
                System.out.println("Enter your name: ");
                String phName = sc.nextLine();
                System.out.println("Enter your age: ");
                int phAge = sc.nextInt();
                System.out.println("Enter your address:");
                String phAddress = sc.nextLine();
                System.out.println("Enter your occupation:");
                String phOccupation = sc.nextLine();
                System.out.println("Enter your work experience:");
                String workExp = sc.nextLine();
                System.out.println("Enter your qualification:");
                String qualification = sc.nextLine();
                System.out.println("Enter your password to set:");
                String phPassword = sc.nextLine();
                Pharmacist pharmacist = new Pharmacist(phCnic, phName, phAge, phAddress, phOccupation, workExp, qualification, phPassword);
                break;

            case 3:
                System.out.println("Enter your CNIC: ");
                String saCnic =  sc.nextLine();
                System.out.println("Enter your name: ");
                String saName = sc.nextLine();
                System.out.println("Enter your age: ");
                int saAge = sc.nextInt();
                System.out.println("Enter your address:");
                String saAddress = sc.nextLine();
                System.out.println("Enter your occupation:");
                String saOccupation = sc.nextLine();
                System.out.println("Enter your work experience:");
                String saworkExp = sc.nextLine();
                System.out.println("Enter your qualification:");
                String saqualification = sc.nextLine();
                System.out.println("Enter your password to set:");
                String saPassword = sc.nextLine();
                SalesMan salesMan = new SalesMan(saCnic, saName, saAge, saAddress, saOccupation, saworkExp,saqualification, saPassword);
                break;

            default:
                System.out.println("Registration could not be done. Please choose valid option");
                break;
        }
    }
    public static void sale(){
        System.out.println("Enter the medicines requested by the customer:");
        Scanner sc = new Scanner(System.in);
        while(true) {
            String requestedMedicine = sc.next();
            try {
                ArrayList<Medicine> availableMedicines = Medicine_Inventory.searchMedicineByName(requestedMedicine);
                if (!(availableMedicines.isEmpty())) {
                    for (Medicine medicine : availableMedicines) {
                        System.out.println(medicine);
                    }
                }

            } catch (NullPointerException npe) {
                System.out.println("No medicine found with the name!");
                System.out.println("Enter the Formula of medicine:");
                String formula = sc.next();
                ArrayList<Medicine> alternativesAvailable = Medicine_Inventory.searchMedicineByFormula(formula);
                try {
                    if (!(alternativesAvailable.isEmpty())) {
                        for (Medicine medicine : alternativesAvailable) {
                            System.out.println(medicine);
                        }
                    }
                } catch(NullPointerException np ){
                    System.out.println("No Alternatives are available for this medicine!");
                    }
                }

            System.out.println("Press 1 to search other medicines");
            System.out.println("Press 0 to proceed with the billing");
            int option = sc.nextInt();

            if(option == 0){
                break;
            }
        }

        System.out.println("Now enter the medicine/medicines details if it is available in the inventory");
        System.out.println("First Enter the number of medicines to be sold");
        int numberOfMedicinesToBeSold = sc.nextInt();
        ArrayList<RequestedMedicine> requestedMedicines = new ArrayList<>();
        for (int i = 0 ; i < numberOfMedicinesToBeSold ; i++){
            System.out.println("Enter the name of medicine:");
            String name = sc.next();
            System.out.println("Enter Quantity:");
            double quantity = sc.nextInt();
            System.out.println("Enter the potency:");
            String potency = sc.next();

            RequestedMedicine rm = new RequestedMedicine(name,quantity, potency);
            requestedMedicines.add(rm);
        }
        System.out.println("Enter the customer details:");
        System.out.println("Enter customer name:");
        String cName = sc.next();
        System.out.println("Enter customer age:");
        int cAge = sc.nextInt();
        System.out.println("Enter customer address");
        String cAddress = sc.next();
        System.out.println("Enter customer contact info");
        String cContact = sc.next();
        Customer customer = new Customer(cName, cAge, cAddress, cContact);

        Sale sale = new Sale(requestedMedicines, customer);
        System.out.println(sale);
    }

    public static void saleReturn(){
        System.out.println("Enter the medicines returned by the customer:");
        Scanner sc = new Scanner(System.in);
        String returnedMedicine = sc.next();
        try{
            ArrayList<Sale> soldMedicines =  SalesHistory.searchSalesByMedicineName(returnedMedicine);

            if(!(soldMedicines.isEmpty())){
                for (Sale sale: soldMedicines){
                    System.out.println(sale);
                }
            }
            else {
                System.out.println("No Sales of this medicine name");
                System.out.println("Enter the customer name who purchased the medicine :");
                String customerName = sc.next();
                ArrayList<Sale> soldMedicines1 = SalesHistory.searchSalesByCustomerName(customerName);
                //assert soldMedicines1 != null;
                if (!(soldMedicines1.isEmpty())) {
                    for (Sale sale : soldMedicines1) {
                        System.out.println(sale);
                    }
                }
                else {
                    System.out.println("No Medicines sold to this customer");
                }
            }

        }catch(NullPointerException npe){
            System.out.println("Sales could not be found! Enter the medicine name again.");
        }

        System.out.println("Now enter the medicine/medicines details to be returned");
        System.out.println("First Enter the number of medicines to be returned");
        int numberOfMedicinesToBeReturned = sc.nextInt();
        ArrayList<ReturnedMedicine> returnedMedicines = new ArrayList<>();

        for (int i = 0 ; i < numberOfMedicinesToBeReturned ; i++){
            System.out.println("Enter the name of medicine:");
            String name = sc.next();
            System.out.println("Enter Quantity:");
            double quantity = sc.nextInt();
            System.out.println("Enter the potency:");
            String potency = sc.next();

            ReturnedMedicine rm = new ReturnedMedicine(name,quantity, potency);
            returnedMedicines.add(rm);
        }

        System.out.println("Enter the customer details:");
        System.out.println("Enter customer name:");
        String cName = sc.next();
        System.out.println("Enter customer age:");
        int cAge = sc.nextInt();
        System.out.println("Enter customer address");
        String cAddress = sc.next();
        System.out.println("Enter customer contact info");
        String cContact = sc.next();
        Customer customer = new Customer(cName, cAge, cAddress, cContact);

        SalesReturn saleReturn = new SalesReturn(returnedMedicines, customer);
        System.out.println(saleReturn);
    }

    public static void purchase(){
        System.out.println("The medicines to be Purchased are: ");
        ArrayList<Medicine> medicinesToPurchase = Medicine_Inventory.medicinesToPurchase();
        assert medicinesToPurchase != null;
        if(!(medicinesToPurchase.isEmpty())){
            for(Medicine m : medicinesToPurchase){
                System.out.println(m);
            }
        }
        else{
            System.out.println("No medicines found");
        }

        System.out.println("Enter the medicines to be purchased:");
        Scanner sc = new Scanner(System.in);
        String requestedMedicine = sc.next();


        System.out.println("Now enter the medicine/medicines details:");
        System.out.println("First Enter the number of medicines to be Purchased");
        int numberOfMedicinesToBePurchased = sc.nextInt();
        ArrayList<Medicine> requestedMedicines = new ArrayList<>();
        for (int i = 0 ; i < numberOfMedicinesToBePurchased ; i++){
            System.out.println("Enter the name of medicine:");
            String name = sc.next();
            System.out.println("Enter the manufacturer:");
            String manufacturer = sc.next();
            System.out.println("Formula");
            String formula = sc.next();
            System.out.println("Enter the potency:");
            String potency = sc.next();
            System.out.println("Expiry  date:");
            String expDate = sc.next();
            System.out.println("Enter Quantity:");
            double quantity = sc.nextInt();
            System.out.println("Enter Quantity in one pack:");
            double quantityInOne = sc.nextInt();
            System.out.println("Enter cost price");
            double costPrice = sc.nextDouble();
            System.out.println("Enter sale price");
            double salePrice = sc.nextDouble();
            System.out.println("Demand:");
            String demand = sc.next();

            Medicine m = new Medicine(name, manufacturer, formula, potency, expDate, quantity, quantityInOne, costPrice, salePrice, demand);
            requestedMedicines.add(m);
        }
        System.out.println("Enter the supplier details:");
        System.out.println("Enter supplier name:");
        String cName = sc.next();
        System.out.println("Enter supplier age:");
        int cAge = sc.nextInt();
        System.out.println("Enter supplier address");
        String cAddress = sc.next();
        System.out.println("Enter supplier contact info");
        String cContact = sc.next();
        Supplier sp = new Supplier(cName, cContact,cAddress);

        Purchase purchase = new Purchase(requestedMedicines, sp);
        System.out.println(purchase);
    }

    public static void purchaseReturn(){
        System.out.println("Enter the medicine/medicines to be returned:");
        Scanner sc = new Scanner(System.in);
        String returnedMedicine = sc.next();
        try{
            ArrayList<Purchase> purchasedMedicines =  PurchaseHistory.searchPurchaseByMedicineName(returnedMedicine);
            //assert purchasedMedicines != null;
            if(!(purchasedMedicines.isEmpty())){
                for (Purchase purchase: purchasedMedicines){
                    System.out.println(purchase);
                }
            }
            else {
                System.out.println("No Purchase of this medicine name");
            }

        }catch(NullPointerException npe){
            System.out.println("Purchases could not be found! Enter the medicine name again.");
        }

        System.out.println("Now enter the medicine/medicines details:");
        System.out.println("First Enter the number of medicines to be returned");
        int numberOfMedicinesToBeReturned = sc.nextInt();
        ArrayList<Medicine> requestedMedicines = new ArrayList<>();
        for (int i = 0 ; i < numberOfMedicinesToBeReturned ; i++){
            System.out.println("Enter the name of medicine:");
            String name = sc.next();
            System.out.println("Enter the manufacturer:");
            String manufacturer = sc.next();
            System.out.println("Formula");
            String formula = sc.next();
            System.out.println("Enter the potency:");
            String potency = sc.next();
            System.out.println("Expiry  date:");
            String expDate = sc.next();
            System.out.println("Enter Quantity:");
            double quantity = sc.nextInt();
            System.out.println("Enter Quantity in one pack:");
            double quantityInOne = sc.nextInt();
            System.out.println("Enter cost price");
            double costPrice = sc.nextDouble();
            System.out.println("Enter sale price");
            double salePrice = sc.nextDouble();
            System.out.println("Demand:");
            String demand = sc.next();

            Medicine m = new Medicine(name, manufacturer, formula, potency, expDate, quantity, quantityInOne, costPrice, salePrice, demand);
            requestedMedicines.add(m);
        }
        System.out.println("Enter the supplier details:");
        System.out.println("Enter supplier name:");
        String cName = sc.next();
        System.out.println("Enter supplier age:");
        int cAge = sc.nextInt();
        System.out.println("Enter supplier address");
        String cAddress = sc.next();
        System.out.println("Enter supplier contact info");
        String cContact = sc.next();
        Supplier sp = new Supplier(cName, cContact,cAddress);

        PurchaseReturn purchaseReturn = new PurchaseReturn(requestedMedicines, sp);
        System.out.println(purchaseReturn);
    }

    public static void checkPurchaseHistory(){
        System.out.println("Purchase History and Purchase Return History loading from file.......");
        PurchaseHistory.loadFromFile();
        for(Purchase purchase: PurchaseHistory.purchaseHistoryList){
            System.out.println(purchase);
        }
        for(PurchaseReturn purchaseReturn: PurchaseHistory.purchaseReturnList){
            System.out.println(purchaseReturn);
        }

        PurchaseHistory.purchaseHistoryReport();
    }

    public static void checkSalesHistory(){
        System.out.println("Sales History loading from file.......");
        SalesHistory.loadFromFile();
        for(Sale sale: SalesHistory.getSalesHistoryList()){
            System.out.println(sale);
        }

        SalesHistory.salesHistoryReport();
    }

    public static void checkEmployeeRecord(){
        System.out.println("Employee Record loading from file......");
        EmployeeRecord.loadFromFile();
        for(Employee e: EmployeeRecord.getEmployees()){
            System.out.println(e);
        }

        EmployeeRecord.generateEmployeeRecord();
    }

    public static void searchMedicineInTheInventory(){
        System.out.println("Enter the medicine you want to search in the inventory");
        Scanner sc = new Scanner(System.in);
        String medName = sc.next();

        try{
            ArrayList<Medicine> medicines = new ArrayList<>();
            medicines = Medicine_Inventory.searchMedicineByName(medName);
            for(Medicine m: medicines){
                System.out.println(m);
            }
        }
        catch (NullPointerException e){
            System.out.println("No medicines found with the given name");
        }
    }
    public static void generateMedicineInventoryReport(){
        Medicine_Inventory.medicineInventoryReport();
    }
}