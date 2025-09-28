public class VacationPackage {
private String flight;
private String hotel;
private String activities;
private double cost; // Impressive twist: Budget optimization
public void setFlight(String flight) { this.flight = flight; }
public void setHotel(String hotel) { this.hotel = hotel; }
public void setActivities(String activities) { this.activities = activities; }
public void setCost(double cost) { this.cost = cost; }
 public double getCost() { 
        return cost; 
    }
public void describe() {
System.out.println("Vacation: Flight=" + flight + ", Hotel=" + hotel + ", Activities=" + activities + ", Cost=$" + cost);
}
}
