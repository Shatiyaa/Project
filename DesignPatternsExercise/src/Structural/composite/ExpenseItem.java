import java.util.logging.Logger;
public class ExpenseItem implements BudgetComponent {
private String name;
private double amount;
private static final Logger logger = Logger.getLogger(ExpenseItem.class.getName());
public ExpenseItem(String name, double amount) {
if (name == null || amount < 0) throw new IllegalArgumentException("Invalid expense");
this.name = name;
this.amount = amount;
logger.info("Created expense: " + name + " $" + amount);
}
@Override
public void display() {
System.out.println("Expense: " + name + " $" + amount);
}
@Override
public double getTotal() {
return amount;
}
@Override
public double forecastSavings() {
return amount * 0.1; // Assume 10% savable
}
}