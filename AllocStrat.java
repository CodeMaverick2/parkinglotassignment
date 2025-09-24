import java.util.List;

public interface AllocStrat {
    ParkingSpot findNearestSpot(Vehicle vehicle, List<ParkingSpot> spots);
    String getStrategyName();
}