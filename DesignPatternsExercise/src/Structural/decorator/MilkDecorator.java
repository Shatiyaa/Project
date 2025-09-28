import java.util.logging.Logger;
public class MilkDecorator implements Coffee {
private Coffee coffee;
private static final Logger logger = Logger.getLogger(MilkDecorator.class.getName());
public MilkDecorator(Coffee coffee) {
if (coffee == null) throw new IllegalArgumentException("Coffee cannot be null");
this.coffee = coffee;
}
@Override
public String getDescription() {
return coffee.getDescription() + ", Milk";
}
@Override
public double getCost() {
return coffee.getCost() + 0.5;
}
@Override
public int getCalories() {
int calories = coffee.getCalories() + 50;
logger.info("Added milk calories: 50");
return calories;
}
}