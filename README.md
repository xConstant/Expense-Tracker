# 💰 Personal Expense Tracker

A menu-driven, console-based **multi-user expense tracker** written in core Java. Each user registers, logs in, and manages only their own expenses. All data is stored in plain text files, so no database or external libraries are needed.

## ✨ Features

**Authentication**
- Register, login, and logout
- Each user sees only their own expenses

**Expense Management**
- Add, view, edit, and delete expenses
- Search by ID, category, or description (partial match)
- Sort by amount (ascending or descending)
- Filter by category

**Reports**
- Total and average spending
- Highest and lowest expense
- Monthly report
- Category-wise report

**Budget**
- Set a monthly budget
- View current spending and remaining budget
- Shows `WARNING: Budget Exceeded!` when spending goes over the budget

**Export**
- Export a full report (totals, monthly, category, highest and lowest expense) to `Expense_Report.txt`

## 🧠 Java Concepts Demonstrated

- Classes and objects
- Encapsulation (private fields, getters and setters)
- `ArrayList` and `Map` (`LinkedHashMap`)
- File handling (`BufferedReader` and `BufferedWriter`)
- Exception handling (`try-catch`, `try-with-resources`)
- Methods, loops, and `switch` statements
- Searching and sorting

## 🗂️ Project Structure

```
Personal-Expense-Tracker/
├── Main.java              # Menus, navigation, login/register, dashboard
├── User.java              # User model (username, password)
├── Expense.java           # Expense model (id, username, date, category, description, amount)
├── UserManager.java       # Register, login, validation, load/save users
├── ExpenseManager.java    # Add, edit, delete, search, sort, filter, load/save expenses
├── FileManager.java       # Reads and writes text files (no business logic)
├── ReportGenerator.java   # Reports, budget check, and export
└── data/                  # Created automatically on first run
    ├── users.txt
    ├── expenses.txt
    └── Expense_Report.txt
```

## 📄 Data Format

**data/users.txt**
```
username,password
john,1234
alice,password
```

**data/expenses.txt**
```
username,id,date,category,description,amount
john,1,25-06-2026,Food,Pizza,450.0
john,2,26-06-2026,Travel,Bus,80.0
alice,1,24-06-2026,Shopping,Shoes,2200.0
```

Dates use the format `dd-MM-yyyy`. Expense IDs are unique per user.

## 🚀 Getting Started

**Requirements:** Java 8 or higher.

```bash
# Clone the repository
git clone https://github.com/xConstant/Personal-Expense-Tracker.git
cd Personal-Expense-Tracker

# Compile
javac *.java

# Run
java Main
```

The `data/` folder and its files are created automatically the first time you register a user or add an expense.

## 🖥️ Sample Usage

```
========================================
     Personal Expense Tracker
========================================

--- Main Menu ---
1. Register
2. Login
3. Exit
Enter choice: 2
```

After logging in, you'll see the dashboard:

```
1.  Add Expense
2.  View Expenses
3.  Edit Expense
4.  Delete Expense
5.  Search Expense
6.  Sort Expenses
7.  Filter by Category
8.  Reports
9.  Set Monthly Budget
10. Check Budget
11. Export Report
12. Logout
```

## ⚠️ Known Limitations

- Passwords are stored in **plain text**, so this project is for learning only and not production use.
- The monthly budget is stored **per session** and resets on each login.
- Commas are not allowed in usernames and passwords because they are used as file delimiters.
- The budget check compares against **total** spending, not just the current month's.

## 🔮 Future Improvements

- Password hashing
- Persistent per-user budgets
- Month-specific budget tracking
- Stricter date validation (e.g., days per month, leap years)
- Unit tests
