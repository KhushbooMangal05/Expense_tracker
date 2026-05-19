import java.io.*;
import java.time.LocalDate;
import java.util.*;

public class ExpenseTracker {

    static ArrayList<Expense> expenses = new ArrayList<>();
    static final String FILE_NAME = "expenses.txt";

    public static void main(String[] args) {
        loadExpenses();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== EXPENSE TRACKER ===");
            System.out.println("1. Add Expense");
            System.out.println("2. View Monthly Summary");
            System.out.println("3. View Category-wise Spending");
            System.out.println("4. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> addExpense(sc);
                case 2 -> monthlySummary(sc);
                case 3 -> categoryWise();
                case 4 -> {
                    saveExpenses();
                    System.out.println("Thank you! Data saved.");
                    System.exit(0);
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    static void addExpense(Scanner sc) {
        System.out.print("Category (Food, Travel, Rent etc): ");
        String category = sc.nextLine();

        System.out.print("Amount: ");
        double amount = sc.nextDouble();
        sc.nextLine();

        System.out.print("Note: ");
        String note = sc.nextLine();

        Expense e = new Expense(category, amount, LocalDate.now(), note);
        expenses.add(e);
        System.out.println("Expense added successfully!");
    }

    // Monthly Summary
    static void monthlySummary(Scanner sc) {
        System.out.print("Enter month (1-12): ");
        int month = sc.nextInt();

        double total = 0;
        for (Expense e : expenses) {
            if (e.getDate().getMonthValue() == month) {
                total += e.getAmount();
            }
        }
        System.out.println("Total expenses for month " + month + ": " + total+"Rs.");
    }

    // Category-wise Spending
    static void categoryWise() {
        HashMap<String, Double> map = new HashMap<>();

        for (Expense e : expenses) {
            map.put(e.getCategory(),
                    map.getOrDefault(e.getCategory(), 0.0) + e.getAmount());
        }

        System.out.println("\nCategory-wise Expenses:");
        for (String key : map.keySet()) {
            System.out.println(key + " : ₹" + map.get(key));
        }
    }

    // Save to file
    static void saveExpenses() {
        try (FileWriter fw = new FileWriter(FILE_NAME)) {
            for (Expense e : expenses) {
                fw.write(e.toString() + "\n");
            }
        } catch (IOException e) {
            System.out.println("Error saving file");
        }
    }

    // Load from file
    static void loadExpenses() {
        File file = new File(FILE_NAME);// tight coupling
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            System.out.println(br);
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                expenses.add(new Expense(
                        data[0],
                        Double.parseDouble(data[1]),
                        LocalDate.parse(data[2]),
                        data[3]
                ));
            }
        } catch (Exception e) {
            System.out.println("Error loading file");
        }
    }
}
