import java.util.Scanner;
import java.util.logging.Logger;
import java.util.logging.Level;
import java.util.logging.FileHandler;
import java.io.IOException;
public class StrategyMain {
private static final Logger logger = Logger.getLogger(StrategyMain.class.getName());
public static void main(String[] args) {
try {
FileHandler fileHandler = new FileHandler("fitness.log");
logger.addHandler(fileHandler);
} catch (IOException e) {
logger.log(Level.SEVERE, "Failed to set up logging", e);
}
FitnessApp app = new FitnessApp();
Scanner scanner = new Scanner(System.in);
boolean running = true;
do {
System.out.println("\nFitness App Menu:");
System.out.println("1. Set Weight Loss Strategy");
System.out.println("2. Set Muscle Gain Strategy");
System.out.println("3. Track Workout (enter calories)");
System.out.println("4. Quit");
System.out.print("Choose: ");
String choice = scanner.nextLine().trim();
try {
switch (choice) {
case "1":
app.setStrategy(new WeightLossStrategy());
break;
case "2":
app.setStrategy(new MuscleGainStrategy());
break;
case "3":
System.out.print("Enter calories burned: ");
double calories = Double.parseDouble(scanner.nextLine().trim());
app.trackWorkout(calories);
break;
case "4":
running = false;
break;
default:
System.out.println("Invalid choice. Try again.");
logger.warning("Invalid menu choice: " + choice);
}
} catch (NumberFormatException e) {
System.out.println("Invalid input. Retry.");
logger.warning("Invalid number input: " + e.getMessage());
} catch (Exception e) {
System.out.println("Unexpected error. Retry.");
logger.severe("Unexpected error: " + e.getMessage());
}
} while (running);
scanner.close();
logger.info("App exited.");
}
}