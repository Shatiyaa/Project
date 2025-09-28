import java.util.logging.Logger;
public class MuscleGainStrategy implements WorkoutStrategy {
private static final Logger logger = Logger.getLogger(MuscleGainStrategy.class.getName());
@Override
public double calculateProgress(double caloriesBurned) {
if (caloriesBurned < 0) {
throw new IllegalArgumentException("Calories cannot be negative");
}
double progress = caloriesBurned * 0.05; // Simplified formula
logger.info("Calculated muscle gain progress: " + progress);
return progress;
}
@Override
public String getEcoImpact() {
return "Use home weights to reduce transport emissions!";
}
}