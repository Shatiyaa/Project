import java.util.Scanner;
import java.util.logging.Logger;
import java.util.logging.Level;
import java.util.logging.FileHandler;
import java.io.IOException;
public class BuilderMain {
private static final Logger logger = Logger.getLogger(BuilderMain.class.getName());
public static void main(String[] args) {
try {
FileHandler fileHandler = new FileHandler("travel_planner.log");
logger.addHandler(fileHandler);
} catch (IOException e) {
logger.log(Level.SEVERE, "Failed to set up logging", e);
}
Scanner scanner = new Scanner(System.in);
boolean running = true;
do {
System.out.println("\nTravel Planner Menu:");
System.out.println("1. Start Building Vacation");
System.out.println("2. Quit");
System.out.print("Choose: ");
String choice = scanner.nextLine().trim();
try {
switch (choice) {
case "1":
DreamVacationBuilder builder = new DreamVacationBuilder();
System.out.print("Add flight (e.g., To Paris): ");
String flight = scanner.nextLine().trim();
System.out.print("Add hotel (e.g., Luxury Suite): ");
String hotel = scanner.nextLine().trim();
System.out.print("Add activities (e.g., Sightseeing): ");
String activities = scanner.nextLine().trim();
VacationPackage pkg = builder.addFlight(flight).addHotel(hotel).addActivities(activities).build();
pkg.describe();
break;
case "2":
running = false;
break;
default:
System.out.println("Invalid choice. Try again.");
logger.warning("Invalid menu choice: " + choice);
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