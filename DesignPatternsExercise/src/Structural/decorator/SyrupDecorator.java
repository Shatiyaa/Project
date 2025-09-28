import java.util.logging.Logger;
public class SyrupDecorator implements Coffee {
private Coffee coffee;
private static final Logger logger = Logger.getLogger(SyrupDecorator.class.getName());
public SyrupDecorator(Coffee coffee) {
if (coffee == null) throw new IllegalArgumentException("Coffee cannot be null");
this.coffee = coffee;
}
@Override
public String getDescription() {
return coffee.getDescription() + ", Syrup";
}
@Override
public double getCost() {
return coffee.getCost() + 0.7;
}
@Override
public int getCalories() {
int calories = coffee.getCalories() + 100;
logger.info("Added syrup calories: 100");
return calories;
}
}