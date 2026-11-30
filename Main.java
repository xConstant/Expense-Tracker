import java.util.*;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final UserManager userManager = new UserManager();
    private static final ExpenseManager expenseManager = new ExpenseManager();
    private static final ReportGenerator reportGenerator = new ReportGenerator();
    private static User loggedInUser = null;

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("     Welcome to Personal Expense Tracker");
        System.out.println("========================================");

        while (true) {
            if (loggedInUser == null) {
                showAuthMenu();
            } else {
                showMainMenu();
            }
        }
    }

    private static void showAuthMenu() {
        System.out.println("\n1. Register");
        System.out.println("2. Login");
        System.out.println("3. Exit");
        System.out.print("Choose an option: ");

        String choice = scanner.nextLine().trim();
        switch (choice) {
            case "1":
                handleRegister();
                break;
            case "2":
                handleLogin();
                break;
            case "3":
                System.out.println("Goodbye!");
                System.exit(0);
            default:
                System.out.println("Invalid option. Please try again.");
        }
    }

    private static void showMainMenu() {
        System.out.println("\n========================================");
        System.out.println("  Logged in as: " + loggedInUser.getUsername());
        System.out.println("========================================");
        System.out.println("1. Add Expense");
        System.out.println("2. View Expenses");
        System.out.println("3. Edit Expense");
        System.out.println("4. Delete Expense");
        System.out.println("5. Search Expense");
        System.out.println("6. Show Total Spending");
        System.out.println("7. Show Category-wise Spending");
        System.out.println("8. Set Monthly Budget");
        System.out.println("9. Export Report");
        System.out.println("10. Logout");
        System.out.print("Choose an option: ");

        String choice = scanner.nextLine().trim();
        switch (choice) {
            case "1":  handleAddExpense();            break;
            case "2":  handleViewExpenses();          break;
            case "3":  handleEditExpense();           break;
            case "4":  handleDeleteExpense();         break;
            case "5":  handleSearchExpense();         break;
            case "6":  handleTotalSpending();         break;
            case "7":  handleCategorySpending();      break;
            case "8":  handleSetBudget();             break;
            case "9":  handleExportReport();          break;
            case "10": handleLogout();                break;
            default:   System.out.println("Invalid option. Please try again.");
        }
    }

    private static void handleRegister() {
        System.out.print("Enter username: ");
        String username = scanner.nextLine().trim();
        if (username.isEmpty()) {
            System.out.println("Username cannot be empty.");
            return;
        }
        System.out.print("Enter password: ");
        String password = scanner.nextLine().trim();
        if (password.isEmpty()) {
            System.out.println("Password cannot be empty.");
            return;
        }
        userManager.register(username, password);
    }

    private static void handleLogin() {
        System.out.print("Enter username: ");
        String username = scanner.nextLine().trim();
        System.out.print("Enter password: ");
        String password = scanner.nextLine().trim();
        loggedInUser = userManager.login(username, password);
    }

    private static void handleLogout() {
        System.out.println("Logged out successfully. Goodbye, " + loggedInUser.getUsername() + "!");
        loggedInUser = null;
    }

    private static void handleAddExpense() {
        System.out.print("Enter date (DD-MM-YYYY): ");
        String date = scanner.nextLine().trim();
        if (date.isEmpty()) {
            System.out.println("Date cannot be empty.");
            return;
        }
        System.out.print("Enter category: ");
        String category = scanner.nextLine().trim();
        if (category.isEmpty()) {
            System.out.println("Category cannot be empty.");
            return;
        }
        System.out.print("Enter description: ");
        String description = scanner.nextLine().trim();
        if (description.isEmpty()) {
            System.out.println("Description cannot be empty.");
            return;
        }
        System.out.print("Enter amount: ");
        double amount = parseDouble(scanner.nextLine().trim());
        if (amount < 0) return;

        expenseManager.addExpense(loggedInUser.getUsername(), date, category, description, amount);
    }

    private static void handleViewExpenses() {
        expenseManager.viewExpenses(loggedInUser.getUsername());
    }

    private static void handleEditExpense() {
        expenseManager.viewExpenses(loggedInUser.getUsername());
        System.out.print("Enter expense ID to edit: ");
        int id = parseInt(scanner.nextLine().trim());
        if (id < 0) return;

        System.out.print("Enter new date (DD-MM-YYYY): ");
        String date = scanner.nextLine().trim();
        System.out.print("Enter new category: ");
        String category = scanner.nextLine().trim();
        System.out.print("Enter new description: ");
        String description = scanner.nextLine().trim();
        System.out.print("Enter new amount: ");
        double amount = parseDouble(scanner.nextLine().trim());
        if (amount < 0) return;

        expenseManager.editExpense(loggedInUser.getUsername(), id, date, category, description, amount);
    }

    private static void handleDeleteExpense() {
        expenseManager.viewExpenses(loggedInUser.getUsername());
        System.out.print("Enter expense ID to delete: ");
        int id = parseInt(scanner.nextLine().trim());
        if (id < 0) return;
        expenseManager.deleteExpense(loggedInUser.getUsername(), id);
    }

    private static void handleSearchExpense() {
        System.out.print("Enter ID, category, or description to search: ");
        String keyword = scanner.nextLine().trim();
        if (keyword.isEmpty()) {
            System.out.println("Search keyword cannot be empty.");
            return;
        }
        expenseManager.searchExpenses(loggedInUser.getUsername(), keyword);
    }

    private static void handleTotalSpending() {
        List<Expense> expenses = expenseManager.getUserExpenses(loggedInUser.getUsername());
        reportGenerator.showTotalSpending(loggedInUser.getUsername(), expenses);
    }

    private static void handleCategorySpending() {
        List<Expense> expenses = expenseManager.getUserExpenses(loggedInUser.getUsername());
        reportGenerator.showCategoryWiseSpending(expenses);
    }

    private static void handleSetBudget() {
        System.out.print("Enter monthly budget: ");
        double budget = parseDouble(scanner.nextLine().trim());
        if (budget < 0) return;
        reportGenerator.setMonthlyBudget(loggedInUser.getUsername(), budget);
    }

    private static void handleExportReport() {
        List<Expense> expenses = expenseManager.getUserExpenses(loggedInUser.getUsername());
        reportGenerator.exportReport(loggedInUser.getUsername(), expenses);
    }

    private static double parseDouble(String input) {
        try {
            double value = Double.parseDouble(input);
            if (value < 0) {
                System.out.println("Value cannot be negative.");
                return -1;
            }
            return value;
        } catch (NumberFormatException e) {
            System.out.println("Invalid number. Please enter a valid value.");
            return -1;
        }
    }

    private static int parseInt(String input) {
        try {
            int value = Integer.parseInt(input);
            if (value < 0) {
                System.out.println("ID cannot be negative.");
                return -1;
            }
            return value;
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID. Please enter a valid number.");
            return -1;
        }
    }
}