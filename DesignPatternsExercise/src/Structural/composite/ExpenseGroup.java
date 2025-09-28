import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;
public class ExpenseGroup implements BudgetComponent {
private String name;
private List<BudgetComponent> components = new ArrayList<>();
private static final Logger logger = Logger.getLogger(ExpenseGroup.class.getName());
public ExpenseGroup(String name) {
if (name == null) throw new IllegalArgumentException("Name cannot be null");
this.name = name;
}
public void add(BudgetComponent component) {
if (component == null) throw new IllegalArgumentException("Component cannot be null");
components.add(component);
}
public void remove(BudgetComponent component) {
components.remove(component);
}
@Override
public void display() {
System.out.println("Group: " + name);
for (BudgetComponent c : components) {
c.display();
}
}
@Override
public double getTotal() {
double total = 0;
for (BudgetComponent c : components) {
total += c.getTotal();
}
logger.info("Total for group " + name + ": $" + total);
return total;
}
@Override
public double forecastSavings() {
double savings = 0;
for (BudgetComponent c : components) {
savings += c.forecastSavings();
}
return savings;
}
}