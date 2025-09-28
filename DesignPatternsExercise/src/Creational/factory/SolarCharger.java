import java.util.logging.Logger;
public class SolarCharger implements EcoGadget {
private static final Logger logger = Logger.getLogger(SolarCharger.class.getName());
@Override
public void describe() {
System.out.println("Solar Charger: Portable eco-friendly charger.");
logger.info("Described SolarCharger");
}
@Override
public double calculateCarbonSavings() {
return 5.0; // Kg CO2 saved per use (assumed)
}
}