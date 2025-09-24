import java.util.Set;

public class BikeSpot extends ParkingSpot {
    private static final double BIKE_BASE_PRICE = 5.0;
    
    public BikeSpot(String id, Set<Service> services) {
        super(id, VehicleType.BIKE, services);
    }
    
    public BikeSpot(String id) {
        this(id, Set.of());
    }
    
    @Override
    public double getBasePrice() {
        return BIKE_BASE_PRICE;
    }
}