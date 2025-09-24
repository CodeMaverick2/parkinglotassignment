import java.util.Set;
public class LargeVhSpot extends ParkingSpot {
    private static final double LARGE_VH_BASE_PRICE = 20.0;
    
    public LargeVhSpot(String id, Set<Service> services) {
        super(id, VehicleType.LARGE_VH, services);
    }
    
    public LargeVhSpot(String id) {
        this(id, Set.of());
    }
    
    @Override
    public double getBasePrice() {
        return LARGE_VH_BASE_PRICE;
    }
}