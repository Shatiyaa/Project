import java.util.Scanner;
import java.util.logging.Logger;
import java.util.logging.Level;
import java.util.logging.FileHandler;
import java.io.IOException;
public class CompositeMain {
private static final Logger logger = Logger.getLogger(CompositeMain.class.getName());
public static void main(String[] args) {
try {
FileHandler fileHandler = new FileHandler("budget_manager.log");
logger.addHandler(fileHandler);
} catch (IOException e) {
logger.log(Level.SEVERE, "Failed to set up logging", e);
}
ExpenseGroup monthlyBudget = new ExpenseGroup("Monthly Budget");
Scanner scanner = new Scanner(System.in);
boolean running = true;
do {
System.out.println("\nBudget Manager Menu:");
System.out.println("1. Add Expense Item");
System.out.println("2. Add Expense Group");
System.out.println("3. Display Budget");
System.out.println("4. View Total and Savings Forecast");
System.out.println("5. Quit");
System.out.print("Choose: ");
String choice = scanner.nextLine().trim();
try {
switch (choice) {
case "1":
System.out.print("Expense name: ");
String name = scanner.nextLine().trim();
System.out.print("Amount: ");
double amount = Double.parseDouble(scanner.nextLine().trim());
monthlyBudget.add(new ExpenseItem(name, amount));
break;
case "2":
System.out.print("Group name: ");
String groupName = scanner.nextLine().trim();
ExpenseGroup subGroup = new ExpenseGroup(groupName);
// Add items to sub-group for demo
subGroup.add(new ExpenseItem("Sub-Expense", 50));
monthlyBudget.add(subGroup);
break;
case "3":
monthlyBudget.display();
break;
case "4":
System.out.println("Total: $" + monthlyBudget.getTotal());
System.out.println("Forecasted Savings: $" + monthlyBudget.forecastSavings());
break;
case "5":
running = false;
break;
default:
System.out.println("Invalid choice. Try again.");
logger.warning("Invalid menu choice: " + choice);
}
} catch (NumberFormatException e) {
System.out.println("Invalid amount. Retry.");
logger.warning("Invalid number input: " + e.getMessage());
} catch (Exception e) {
System.out.println("Error: " + e.getMessage());
logger.severe("Unexpected error: " + e.getMessage());
}
} while (running);
scanner.close();
logger.info("App exited.");
}
}