import java.util.logging.Logger;
public class SmartBulb implements EcoGadget {
private static final Logger logger = Logger.getLogger(SmartBulb.class.getName());
@Override
public void describe() {
System.out.println("Smart Bulb: Energy-efficient LED bulb.");
logger.info("Described SmartBulb");
}
@Override
public double calculateCarbonSavings() {
return 2.0; // Kg CO2 saved per use (assumed)
}
}