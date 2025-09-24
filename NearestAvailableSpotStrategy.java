// package parkinglot;

import java.util.List;

public class NearestAvailableSpotStrategy implements AllocStrat {
    
    @Override
    public ParkingSpot findNearestSpot(Vehicle vehicle, List<ParkingSpot> spots) {
        for (ParkingSpot spot : spots) {
            if (!spot.isOccupied() && spot.canAccommodate(vehicle)) {
                return spot;
            }
        }
        return null;
    }
    
    @Override
    public String getStrategyName() {
        return "Nearest Available Spot Strategy";
    }
}