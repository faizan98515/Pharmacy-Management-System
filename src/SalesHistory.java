import java.io.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Formatter;

public class SalesHistory implements Serializable {
    private static ArrayList<Sale> salesHistoryList = new ArrayList<>();
    private SalesHistory() {}
    public static ArrayList<Sale> getSalesHistoryList() {
        return salesHistoryList;
    }

    public static void addSale(Sale sale) {
        salesHistoryList.add(sale);
        saveToFile();
    }

    public static void removeSale(Sale sale) {
        salesHistoryList.remove(sale);
        saveToFile();
    }

    public static void saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("salesHistory.dat"))) {
            oos.writeObject(salesHistoryList);
            System.out.println("Sales history saved to salesHistory.dat");
        } catch (IOException e) {
            e.toString();
        }
    }

    public static void loadFromFile() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("salesHistory.dat"))) {
            salesHistoryList = (ArrayList<Sale>) ois.readObject();
            System.out.println("Sales history loaded from salesHistory.dat");
        } catch (IOException | ClassNotFoundException e) {
            e.toString();
        }
    }

    public static void salesHistoryReport() {
        try {
            Formatter writer = new Formatter(new File("Sales History Report.txt"));
            for (Sale sale : salesHistoryList) {
                writer.format("%s\n\n", sale.toString());
            }
            writer.format("%s\n%f", "Net Sales: ", netSales());
            saveToFile();
            writer.flush();
        } catch (FileNotFoundException fnfe) {
            System.out.println("File could not be saved");
        }
    }
    public static Sale getSaleById(int saleId) {
        loadFromFile();

        for (Sale sale : salesHistoryList) {
            if (sale.getSaleId() == saleId) {
                return sale;
            }
        }

        return null;
    }

    public static ArrayList<Sale> searchSalesByMedicineName(String medicineName) {
        ArrayList<Sale> foundSales = new ArrayList<>();
        String givenName = medicineName.toLowerCase();
        String searchName;
        loadFromFile();

        for (Sale sale : salesHistoryList) {
            for (RequestedMedicine rm: sale.getRequestedMedicines()){
                if(rm != null){
                    searchName = rm.getRequestedMedicineName().toLowerCase();
                    if (searchName.contains(givenName)) {
                        foundSales.add(sale);
                    }
                }
            }

        }

        return foundSales.isEmpty() ? null : foundSales;
    }

    public static ArrayList<Sale> searchSalesByCustomerName(String customerName) {
        ArrayList<Sale> foundSales = new ArrayList<>();
        String givenName = customerName.toLowerCase();
        String searchName;
        loadFromFile();

        for (Sale sale : salesHistoryList) {
            Customer customer = sale.getSoldTo();
            if(customer != null){
                searchName = sale.getSoldTo().getName().toLowerCase();
                if (searchName.contains(givenName)) {
                    foundSales.add(sale);
                }
            }
        }

        return foundSales.isEmpty() ? null : foundSales;
    }
    public static ArrayList<Sale> searchSalesByDate(String currentDate) {
        ArrayList<Sale> foundSales = new ArrayList<>();
        loadFromFile();

        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

        try {
            Date searchDate = dateFormat.parse(currentDate);

            for (Sale sale : salesHistoryList) {
                Date saleDate = sale.getSaleDate();
                if (saleDate != null && saleDate.equals(searchDate)) {
                    foundSales.add(sale);
                }
            }
        } catch (ParseException e) {
            e.toString();
        }

        return foundSales.isEmpty() ? null : foundSales;
    }
    public static Sale getSale(ReturnedMedicine returnedMedicine) {
        loadFromFile();

        for (Sale sale : salesHistoryList) {
            for(RequestedMedicine rm : sale.getRequestedMedicines()){
                if (rm.getRequestedMedicineName().equalsIgnoreCase(returnedMedicine.getReturnedMedicineName()) &&
                        rm.getRequestedMedicinePotency().equalsIgnoreCase(returnedMedicine.getReturnedMedicinePotency())) {
                    return sale; // Return the matching sale
                }
            }
        }

        return null;
    }
    public static double netSales(){
        loadFromFile();
        double netSales = 0.0;
        for(Sale sale: salesHistoryList){
            netSales += sale.getTotalSaleAmountWithDiscount();
        }
        saveToFile();
        return netSales;
    }

}

