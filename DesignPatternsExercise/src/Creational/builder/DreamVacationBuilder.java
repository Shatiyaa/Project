// File: src/builder/DreamVacationBuilder.java
import java.util.logging.Logger;
public class DreamVacationBuilder implements VacationBuilder {
private VacationPackage pkg = new VacationPackage();
private static final Logger logger = Logger.getLogger(DreamVacationBuilder.class.getName());
@Override
public VacationBuilder addFlight(String flight) {
if (flight == null) throw new IllegalArgumentException("Flight cannot be null");
pkg.setFlight(flight);
return this;
}
@Override
public VacationBuilder addHotel(String hotel) {
if (hotel == null) throw new IllegalArgumentException("Hotel cannot be null");
pkg.setHotel(hotel);
return this;
}
@Override
public VacationBuilder addActivities(String activities) {
if (activities == null) throw new IllegalArgumentException("Activities cannot be null");
pkg.setActivities(activities);
return this;
}
@Override
public VacationPackage build() {
// Assume cost calculation with random "weather discount" for spontaneity
double baseCost = 1000;
double discount = Math.random() * 100; // 0-100 discount
pkg.setCost(baseCost - discount);
logger.info("Built vacation with cost: " + pkg.getCost());
return pkg;
}
} 