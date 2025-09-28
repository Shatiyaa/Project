// File: src/builder/VacationBuilder.java

public interface VacationBuilder {
VacationBuilder addFlight(String flight);
VacationBuilder addHotel(String hotel);
VacationBuilder addActivities(String activities);
VacationPackage build();
}