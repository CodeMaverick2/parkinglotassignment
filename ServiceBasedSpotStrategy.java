// package parkinglot;

import java.util.List;
import java.util.Set;

public class ServiceBasedSpotStrategy implements AllocStrat {
    
    @Override
    public ParkingSpot findNearestSpot(Vehicle vehicle, List<ParkingSpot> spots) {
        Set<Service> requiredServices = vehicle.getReqServices();
        ParkingSpot bestServiceSpot = null;
        double bestServicePrice = Double.MAX_VALUE;
        
        for (ParkingSpot spot : spots) {
            if (!spot.isOccupied() && spot.canAccommodate(vehicle)) {
                if (spot.canProvideAllServices(requiredServices)) {
                    if (spot.getSpotPrice() < bestServicePrice) {
                        bestServicePrice = spot.getSpotPrice();
                        bestServiceSpot = spot;
                    }
                }
            }
        }
        
        if (bestServiceSpot != null) {
            return bestServiceSpot;
        }
        ParkingSpot cheapestSpot = null;
        double cheapestPrice = Double.MAX_VALUE;
        
        for (ParkingSpot spot : spots) {
            if (!spot.isOccupied() && spot.canAccommodate(vehicle)) {
                if (spot.getSpotPrice() < cheapestPrice) {
                    cheapestPrice = spot.getSpotPrice();
                    cheapestSpot = spot;
                }
            }
        }
        
        return cheapestSpot;
    }
    
    @Override
    public String getStrategyName() {
        return "Service-Based Spot Strategy";
    }
}