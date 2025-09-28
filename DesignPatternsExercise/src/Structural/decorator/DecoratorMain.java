import java.util.Scanner;
import java.util.logging.Logger;
import java.util.logging.Level;
import java.util.logging.FileHandler;
import java.io.IOException;
public class DecoratorMain {
private static final Logger logger = Logger.getLogger(DecoratorMain.class.getName());
public static void main(String[] args) {
try {
FileHandler fileHandler = new FileHandler("coffee_customizer.log");
logger.addHandler(fileHandler);
} catch (IOException e) {
logger.log(Level.SEVERE, "Failed to set up logging", e);
}
Scanner scanner = new Scanner(System.in);
boolean running = true;
do {
System.out.println("\nCoffee Customizer Menu:");
System.out.println("1. Start with Basic Coffee");
System.out.println("2. Add Milk");
System.out.println("3. Add Syrup");
System.out.println("4. View Order");
System.out.println("5. Quit");
System.out.print("Choose: ");
String choice = scanner.nextLine().trim();
Coffee coffee = new BasicCoffee(); // Reset each time for simplicity
try {
// Note: In a real app, we'd accumulate decorators in a loop variable
switch (choice) {
case "1":
// Just basic
break;
case "2":
coffee = new MilkDecorator(coffee);
break;
case "3":
coffee = new SyrupDecorator(coffee);
break;
case "4":
System.out.println("Description: " + coffee.getDescription());
System.out.println("Cost: $" + coffee.getCost());
System.out.println("Calories: " + coffee.getCalories());
break;
case "5":
running = false;
break;
default:
System.out.println("Invalid choice. Try again.");
logger.warning("Invalid menu choice: " + choice);
}
if (!choice.equals("4") && !choice.equals("5") && !choice.equals("1")) {
System.out.println("Added decorator. Use 4 to view.");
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