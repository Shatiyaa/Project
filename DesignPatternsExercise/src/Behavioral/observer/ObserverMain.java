import java.util.Scanner;
import java.util.logging.Logger;
import java.util.logging.Level;
import java.util.logging.FileHandler;
import java.io.IOException;
public class ObserverMain {
private static final Logger logger = Logger.getLogger(ObserverMain.class.getName());
public static void main(String[] args) {
try {
FileHandler fileHandler = new FileHandler("trend_tracker.log");
logger.addHandler(fileHandler);
} catch (IOException e) {
logger.log(Level.SEVERE, "Failed to set up logging", e);
}
ViralPost post = new ViralPost();
AnalyticsObserver analytics = new AnalyticsObserver();
post.registerObserver(analytics);
Scanner scanner = new Scanner(System.in);
boolean running = true;
do {
System.out.println("\nTrend Tracker Menu:");
System.out.println("1. Update Post Content");
System.out.println("2. View Current Post");
System.out.println("3. Quit");
System.out.print("Choose: ");
String choice = scanner.nextLine().trim();
try {
switch (choice) {
case "1":
System.out.print("Enter new post content: ");
String content = scanner.nextLine().trim();
post.setContent(content);
break;
case "2":
System.out.println("Current Post: " + post.getContent());
break;
case "3":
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