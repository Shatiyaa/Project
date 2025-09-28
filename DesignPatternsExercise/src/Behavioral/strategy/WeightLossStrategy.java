import java.util.logging.Logger;
public class WeightLossStrategy implements WorkoutStrategy {
private static final Logger logger = Logger.getLogger(WeightLossStrategy.class.getName());
@Override
public double calculateProgress(double caloriesBurned) {
if (caloriesBurned < 0) {
throw new IllegalArgumentException("Calories cannot be negative");
}
double progress = caloriesBurned * 0.1; // Simplified formula
logger.info("Calculated weight loss progress: " + progress);
return progress;
}
@Override
public String getEcoImpact() {
return "Suggest outdoor run to save gym energy!";
}
}