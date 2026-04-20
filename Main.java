import java.io.*;
import java.util.*;

public class Main {

    //static final String FILE_PATH = "../data/expenses.txt";
    static final String FILE_PATH = "C:\\Users\\Dell\\Desktop\\Expense2\\data\\expenses.txt";

    public static void main(String[] args) {

        clearFile(); // 

        System.out.println("File path: " + new File(FILE_PATH).getAbsolutePath());

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("Enter description: ");
            String desc = sc.nextLine();

            System.out.print("Enter amount: ");
            double amount = sc.nextDouble();
            sc.nextLine(); // buffer clear

            System.out.print("Enter date (dd-mm-yyyy): ");
            String date = sc.nextLine();

            saveExpense(desc, amount, date);

            System.out.println("Expense saved!");

            double total = calculateTotal();
            System.out.println("Total Expense: " + total);

            System.out.print("Add more? (yes/no): ");
            String choice = sc.nextLine();

            if (choice.equalsIgnoreCase("no")) {
                break;
            }
        }

        sc.close();
    }

    // ⭐ FILE CLEAR FUNCTION
    public static void clearFile() {
        try {
            FileWriter fw = new FileWriter(FILE_PATH);
            fw.write(""); // file empty
            fw.close();
        } catch (IOException e) {
            System.out.println("Error clearing file");
        }
    }

    // SAVE FUNCTION
    public static void saveExpense(String desc, double amount, String date) {
        try {
            FileWriter fw = new FileWriter(FILE_PATH, true);
            fw.write(desc + "," + amount + "," + date + "\n");
            fw.close();
        } catch (IOException e) {
            System.out.println("Error saving file");
        }
    }

    // TOTAL CALCULATE FUNCTION
    public static double calculateTotal() {
        double total = 0;

        try {
            File file = new File(FILE_PATH);

            if (!file.exists()) {
                return 0;
            }

            Scanner sc = new Scanner(file);

            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] parts = line.split(",");

                total += Double.parseDouble(parts[1]);
            }

            sc.close();

        } catch (Exception e) {
            System.out.println("Error reading file");
        }

        return total;
    }
}