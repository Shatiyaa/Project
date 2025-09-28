import java.util.logging.Logger;
public class FitnessApp {
private WorkoutStrategy strategy;
private static final Logger logger = Logger.getLogger(FitnessApp.class.getName());
public void setStrategy(WorkoutStrategy strategy) {
if (strategy == null) {
throw new IllegalArgumentException("Strategy cannot be null");
}
this.strategy = strategy;
logger.info("Strategy set to: " + strategy.getClass().getSimpleName());
}
public void trackWorkout(double calories) {
try {
double progress = strategy.calculateProgress(calories);
System.out.println("Progress: " + progress + "%");
System.out.println("Eco Tip: " + strategy.getEcoImpact());
} catch (Exception e) {
logger.severe("Error tracking workout: " + e.getMessage());
System.out.println("Error: " + e.getMessage());
}
}
}