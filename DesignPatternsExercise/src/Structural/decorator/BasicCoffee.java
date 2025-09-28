 //File: src/decorator/BasicCoffee.java
import java.util.logging.Logger;
public class BasicCoffee implements Coffee {
private static final Logger logger = Logger.getLogger(BasicCoffee.class.getName());
@Override
public String getDescription() {
return "Basic Coffee";
}
@Override
public double getCost() {
return 2.0;
}
@Override
public int getCalories() {
logger.info("Basic coffee calories: 5");
return 5;
}
}