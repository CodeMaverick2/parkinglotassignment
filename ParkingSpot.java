 

import java.util.HashSet;
import java.util.Set;

public abstract class ParkingSpot {
    protected final String id;
    protected final VehicleType supportedType;
    protected final Set<Service> services;
    protected boolean isOccupied;
    protected Vehicle parkedVehicle;
    
    public ParkingSpot(String id, VehicleType supportedType, Set<Service> services) {
        this.id = id;
        this.supportedType = supportedType;
        this.services = new HashSet<>(services);
        this.isOccupied = false;
        this.parkedVehicle = null;
    }
    
    public String getId() {
        return id;
    }
    
    public VehicleType getSupportedType() {
        return supportedType;
    }
    
    public Set<Service> getServices() {
        return new HashSet<>(services);
    }
    
    public boolean isOccupied() {
        return isOccupied;
    }
    
    public Vehicle getParkedVehicle() {
        return parkedVehicle;
    }
    
    public void parkVehicle(Vehicle vehicle) {
        if (isOccupied) {
            throw new IllegalStateException("Spot is already occupied");
        }
        if (!canAccommodate(vehicle)) {
            throw new IllegalArgumentException("Vehicle type not supported by this spot");
        }
        this.parkedVehicle = vehicle;
        this.isOccupied = true;
    }
    
    public Vehicle unparkVehicle() {
        if (!isOccupied) {
            throw new IllegalStateException("No vehicle parked in this spot");
        }
        Vehicle vehicle = this.parkedVehicle;
        this.parkedVehicle = null;
        this.isOccupied = false;
        return vehicle;
    }
    
    public boolean canAccommodate(Vehicle vehicle) {
        return vehicle.getType() == supportedType;
    }
    
    public boolean hasService(Service service) {
        return services.contains(service);
    }
    
    public boolean canProvideAllServices(Set<Service> requiredServices) {
        return services.containsAll(requiredServices);
    }
    
    public abstract double getBasePrice();
    
    public double getSpotPrice() {
        double totalPrice = getBasePrice();
        for (Service service : services) {
            totalPrice += service.getPriceRate();
        }
        return totalPrice;
    }
    
    @Override
    public String toString() {
        return getClass().getSimpleName() + "{id='" + id + "', type=" + supportedType + 
               ", services=" + services + ", occupied=" + isOccupied + "}";
    }
}