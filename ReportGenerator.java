import java.util.*;
import java.io.*;

public class ReportGenerator {

    private static final String BUDGET_FILE = "data/budget.txt";
    private static final String REPORT_FILE = "Expense_Report.txt";

    public ReportGenerator() {
        FileManager.ensureFileExists(BUDGET_FILE);
    }

    public void setMonthlyBudget(String username, double budget) {
        List<String> lines = FileManager.readLines(BUDGET_FILE);
        boolean found = false;

        for (int i = 0; i < lines.size(); i++) {
            String[] parts = lines.get(i).split(",");
            if (parts.length == 2 && parts[0].equalsIgnoreCase(username)) {
                lines.set(i, username + "," + budget);
                found = true;
                break;
            }
        }

        if (!found) {
            lines.add(username + "," + budget);
        }

        FileManager.writeLines(BUDGET_FILE, lines);
        System.out.println("Budget set to: " + budget);
    }

    public double getMonthlyBudget(String username) {
        List<String> lines = FileManager.readLines(BUDGET_FILE);
        for (String line : lines) {
            String[] parts = line.split(",");
            if (parts.length == 2 && parts[0].equalsIgnoreCase(username)) {
                try {
                    return Double.parseDouble(parts[1]);
                } catch (NumberFormatException e) {
                    System.out.println("Invalid budget value in file.");
                }
            }
        }
        return 0.0;
    }

    public double getTotalSpending(List<Expense> expenses) {
        double total = 0;
        for (Expense e : expenses) {
            total += e.getAmount();
        }
        return total;
    }

    public Map<String, Double> getCategoryWiseSpending(List<Expense> expenses) {
        Map<String, Double> categoryMap = new LinkedHashMap<>();
        for (Expense e : expenses) {
            String category = e.getCategory();
            categoryMap.put(category, categoryMap.getOrDefault(category, 0.0) + e.getAmount());
        }
        return categoryMap;
    }

    public void showTotalSpending(String username, List<Expense> expenses) {
        double total = getTotalSpending(expenses);
        double budget = getMonthlyBudget(username);
        double remaining = budget - total;

        System.out.println("\n--- Spending Summary ---");
        System.out.printf("Total Spending  : %.2f%n", total);

        if (budget > 0) {
            System.out.printf("Monthly Budget  : %.2f%n", budget);
            System.out.printf("Remaining Budget: %.2f%n", remaining);
            if (total > budget) {
                System.out.println("WARNING: You have exceeded your monthly budget!");
            }
        } else {
            System.out.println("No budget set. Use 'Set Monthly Budget' to set one.");
        }
    }

    public void showCategoryWiseSpending(List<Expense> expenses) {
        Map<String, Double> categoryMap = getCategoryWiseSpending(expenses);
        if (categoryMap.isEmpty()) {
            System.out.println("No expenses to display.");
            return;
        }
        System.out.println("\n--- Category-wise Spending ---");
        System.out.printf("%-20s %-10s%n", "Category", "Amount");
        System.out.println(new String(new char[32]).replace('\0', '-'));
        for (Map.Entry<String, Double> entry : categoryMap.entrySet()) {
            System.out.printf("%-20s %-10.2f%n", entry.getKey(), entry.getValue());
        }
    }

    public void exportReport(String username, List<Expense> expenses) {
        double total = getTotalSpending(expenses);
        double budget = getMonthlyBudget(username);
        double remaining = budget - total;
        Map<String, Double> categoryMap = getCategoryWiseSpending(expenses);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(REPORT_FILE))) {
            writer.write("========================================");
            writer.newLine();
            writer.write("         PERSONAL EXPENSE REPORT        ");
            writer.newLine();
            writer.write("========================================");
            writer.newLine();
            writer.write("Username        : " + username);
            writer.newLine();
            writer.write("Total Spending  : " + String.format("%.2f", total));
            writer.newLine();
            writer.write("Monthly Budget  : " + (budget > 0 ? String.format("%.2f", budget) : "Not set"));
            writer.newLine();
            writer.write("Remaining Budget: " + (budget > 0 ? String.format("%.2f", remaining) : "N/A"));
            writer.newLine();
            writer.write("----------------------------------------");
            writer.newLine();
            writer.write("Category-wise Spending:");
            writer.newLine();
            writer.write("----------------------------------------");
            writer.newLine();

            if (categoryMap.isEmpty()) {
                writer.write("No expenses recorded.");
                writer.newLine();
            } else {
                for (Map.Entry<String, Double> entry : categoryMap.entrySet()) {
                    writer.write(String.format("%-20s: %.2f", entry.getKey(), entry.getValue()));
                    writer.newLine();
                }
            }

            writer.write("========================================");
            writer.newLine();

            System.out.println("Report exported successfully to: " + REPORT_FILE);
        } catch (IOException e) {
            System.out.println("Error exporting report: " + e.getMessage());
        }
    }
}