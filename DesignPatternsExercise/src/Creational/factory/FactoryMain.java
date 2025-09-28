import java.util.Scanner;
import java.util.logging.Logger;
import java.util.logging.Level;
import java.util.logging.FileHandler;
import java.io.IOException;
public class FactoryMain {
private static final Logger logger = Logger.getLogger(FactoryMain.class.getName());
public static void main(String[] args) {
try {
FileHandler fileHandler = new FileHandler("eco_gadgets.log");
logger.addHandler(fileHandler);
} catch (IOException e) {
logger.log(Level.SEVERE, "Failed to set up logging", e);
}
GadgetFactory factory = new GadgetFactory();
Scanner scanner = new Scanner(System.in);
boolean running = true;
do {
System.out.println("\nEco-Gadgets Menu:");
System.out.println("1. Create Portable Gadget");
System.out.println("2. Create Home Gadget");
System.out.println("3. Quit");
System.out.print("Choose: ");
String choice = scanner.nextLine().trim();
try {
EcoGadget gadget = null;
switch (choice) {
case "1":
gadget = factory.createGadget("portable");
break;
case "2":
gadget = factory.createGadget("home");
break;
case "3":
running = false;
break;
default:
System.out.println("Invalid choice. Try again.");
logger.warning("Invalid menu choice: " + choice);
continue;
}
if (gadget != null) {
gadget.describe();
System.out.println("Carbon Savings: " + gadget.calculateCarbonSavings() + " kg CO2");
}
} catch (Exception e) {
System.out.println("Error: " + e.getMessage());
logger.severe("Unexpected error: " + e.getMessage());
}
} while (running);
scanner.close();
logger.info("App exited.");
}
}