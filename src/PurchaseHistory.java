import java.io.*;
import java.util.ArrayList;
import java.util.Formatter;

public class PurchaseHistory implements Serializable {

    public static ArrayList<Purchase> purchaseHistoryList = new ArrayList<>();
    public static ArrayList<PurchaseReturn> purchaseReturnList = new ArrayList<>();

    public static void addPurchase(Purchase purchase) {
        purchaseHistoryList.add(purchase);
        saveToFile();
    }

    public static void addPurchaseReturn(PurchaseReturn purchaseReturn) {
        purchaseReturnList.add(purchaseReturn);
        saveToFile();
    }

    public static void removePurchaseReturn(PurchaseReturn purchaseReturn) {
        purchaseReturnList.remove(purchaseReturn);
        saveToFile();
    }

    public static void saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("PurchaseHistory.dat"))) {
            oos.writeObject(purchaseHistoryList);
            oos.writeObject(purchaseReturnList);
            System.out.println("Purchase history saved to PurchaseHistory.dat");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void loadFromFile() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("PurchaseHistory.dat"))) {
            purchaseHistoryList = (ArrayList<Purchase>) ois.readObject();
            purchaseReturnList = (ArrayList<PurchaseReturn>) ois.readObject();
            System.out.println("Purchase history loaded from PurchaseHistory.dat");
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public static void purchaseHistoryReport() {
        try {
            Formatter writer = new Formatter(new File("Purchase History Report.txt"));
            for (Purchase purchase : purchaseHistoryList) {
                writer.format("%s\n\n", purchase.toString());
            }
            for (PurchaseReturn purchaseReturn : purchaseReturnList) {
                writer.format("%s\n\n", purchaseReturn.toString());
            }
            writer.format("%s   %f","Net Purchase amount: ", calculateNetPurchaseAmount() );
            writer.flush();
            System.out.println("Purchase history report generated");
        } catch (FileNotFoundException fnfe) {
            System.out.println("File could not be saved");
        }
    }

    public static Purchase getPurchaseById(int purchaseId) {
        for (Purchase purchase : purchaseHistoryList) {
            if (purchase.getPurchaseId() == purchaseId) {
                return purchase;
            }
        }
        return null;
    }

    public static PurchaseReturn getPurchaseReturnById(int returnId) {
        for (PurchaseReturn purchaseReturn : purchaseReturnList) {
            if (purchaseReturn.getReturnId() == returnId) {
                return purchaseReturn;
            }
        }
        return null;
    }

    // Additional methods for searching and reporting
    public static ArrayList<Purchase> searchPurchaseBySupplier(String supplierName) {
        ArrayList<Purchase> foundPurchases = new ArrayList<>();
        String givenName = supplierName.toLowerCase();

        for (Purchase purchase : purchaseHistoryList) {
            Supplier supplier = purchase.getPurchasedFrom();
            if (supplier.getName().toLowerCase().contains(givenName)) {
                foundPurchases.add(purchase);
            }
        }

        if (!foundPurchases.isEmpty()) {
            return foundPurchases;
        } else {
            return null;
        }
    }

    public static ArrayList<PurchaseReturn> searchPurchaseReturnBySupplier(String supplierName) {
        ArrayList<PurchaseReturn> foundPurchaseReturns = new ArrayList<>();
        String givenName = supplierName.toLowerCase();

        for (PurchaseReturn purchaseReturn : purchaseReturnList) {
            Supplier supplier = purchaseReturn.getReturnTo();
            if (supplier.getName().toLowerCase().contains(givenName)) {
                foundPurchaseReturns.add(purchaseReturn);
            }
        }

        if (!foundPurchaseReturns.isEmpty()) {
            return foundPurchaseReturns;
        } else {
            return null;
        }
    }
    public static ArrayList<Purchase> searchPurchaseByMedicineName(String medicineName) {
        ArrayList<Purchase> foundPurchases = new ArrayList<>();
        String givenName = medicineName.toLowerCase();

        for (Purchase purchase : purchaseHistoryList) {
            for (Medicine purchasedMedicine : purchase.getReceivedMedicines()) {
                if (purchasedMedicine.getName().toLowerCase().contains(givenName)) {
                    foundPurchases.add(purchase);
                    break; // Add the purchase once if any item matches the medicine name
                }
            }
        }

        if (!foundPurchases.isEmpty()) {
            return foundPurchases;
        } else {
            return null;
        }
    }
    public static double calculateNetPurchaseAmount() {
        double netPurchaseAmount = 0;

        for (Purchase purchase : purchaseHistoryList) {
            netPurchaseAmount += purchase.getTotalPurchaseAmount();
        }

        for (PurchaseReturn purchaseReturn : purchaseReturnList) {
            netPurchaseAmount -= purchaseReturn.getTotalReturnAmount();
        }

        return netPurchaseAmount;
    }

}
