import java.util.*;

public class ExpenseManager {

    private static final String EXPENSES_FILE = "data/expenses.txt";
    private static final String SEPARATOR = new String(new char[65]).replace('\0', '-');

    public ExpenseManager() {
        FileManager.ensureFileExists(EXPENSES_FILE);
    }

    public void addExpense(String username, String date, String category, String description, double amount) {
        List<Expense> expenses = getUserExpenses(username);
        int newId = expenses.isEmpty() ? 1 : expenses.get(expenses.size() - 1).getId() + 1;
        Expense expense = new Expense(newId, username, date, category, description, amount);
        FileManager.appendLine(EXPENSES_FILE, expense.toString());
        System.out.println("Expense added successfully with ID: " + newId);
    }

    public void viewExpenses(String username) {
        List<Expense> expenses = getUserExpenses(username);
        if (expenses.isEmpty()) {
            System.out.println("No expenses found.");
            return;
        }
        System.out.println("\n--- Your Expenses ---");
        System.out.printf("%-5s %-12s %-15s %-20s %-10s%n", "ID", "Date", "Category", "Description", "Amount");
        System.out.println(SEPARATOR);
        for (Expense e : expenses) {
            System.out.printf("%-5d %-12s %-15s %-20s %-10.2f%n",
                    e.getId(), e.getDate(), e.getCategory(), e.getDescription(), e.getAmount());
        }
    }

    public void editExpense(String username, int id, String newDate, String newCategory, String newDescription, double newAmount) {
        List<String> allLines = FileManager.readLines(EXPENSES_FILE);
        boolean found = false;

        for (int i = 0; i < allLines.size(); i++) {
            String[] parts = allLines.get(i).split(",");
            if (parts.length == 6 && parts[0].equalsIgnoreCase(username) && Integer.parseInt(parts[1]) == id) {
                Expense updated = new Expense(id, username, newDate, newCategory, newDescription, newAmount);
                allLines.set(i, updated.toString());
                found = true;
                break;
            }
        }

        if (found) {
            FileManager.writeLines(EXPENSES_FILE, allLines);
            System.out.println("Expense updated successfully.");
        } else {
            System.out.println("Expense with ID " + id + " not found.");
        }
    }

    public void deleteExpense(String username, int id) {
        List<String> allLines = FileManager.readLines(EXPENSES_FILE);
        boolean found = false;

        Iterator<String> iterator = allLines.iterator();
        while (iterator.hasNext()) {
            String[] parts = iterator.next().split(",");
            if (parts.length == 6 && parts[0].equalsIgnoreCase(username) && Integer.parseInt(parts[1]) == id) {
                iterator.remove();
                found = true;
                break;
            }
        }

        if (found) {
            FileManager.writeLines(EXPENSES_FILE, allLines);
            System.out.println("Expense deleted successfully.");
        } else {
            System.out.println("Expense with ID " + id + " not found.");
        }
    }

    public void searchExpenses(String username, String keyword) {
        List<Expense> expenses = getUserExpenses(username);
        List<Expense> results = new ArrayList<>();

        for (Expense e : expenses) {
            if (String.valueOf(e.getId()).equals(keyword) ||
                    e.getCategory().equalsIgnoreCase(keyword) ||
                    e.getDescription().equalsIgnoreCase(keyword)) {
                results.add(e);
            }
        }

        if (results.isEmpty()) {
            System.out.println("No matching expenses found.");
            return;
        }

        System.out.println("\n--- Search Results ---");
        System.out.printf("%-5s %-12s %-15s %-20s %-10s%n", "ID", "Date", "Category", "Description", "Amount");
        System.out.println(SEPARATOR);
        for (Expense e : results) {
            System.out.printf("%-5d %-12s %-15s %-20s %-10.2f%n",
                    e.getId(), e.getDate(), e.getCategory(), e.getDescription(), e.getAmount());
        }
    }

    public List<Expense> getUserExpenses(String username) {
        List<Expense> expenses = new ArrayList<>();
        List<String> lines = FileManager.readLines(EXPENSES_FILE);

        for (String line : lines) {
            String[] parts = line.split(",");
            if (parts.length == 6 && parts[0].equalsIgnoreCase(username)) {
                try {
                    int id = Integer.parseInt(parts[1]);
                    double amount = Double.parseDouble(parts[5]);
                    expenses.add(new Expense(id, parts[0], parts[2], parts[3], parts[4], amount));
                } catch (NumberFormatException e) {
                    System.out.println("Skipping malformed entry: " + line);
                }
            }
        }
        return expenses;
    }
}