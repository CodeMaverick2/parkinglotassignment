import java.util.Set;

public class CarSpot extends ParkingSpot {
    private static final double CAR_BASE_PRICE = 10.0;
    
    public CarSpot(String id, Set<Service> services) {
        super(id, VehicleType.CAR, services);
    }
    
    public CarSpot(String id) {
        this(id, Set.of());
    }
    
    @Override
    public double getBasePrice() {
        return CAR_BASE_PRICE;
    }
}