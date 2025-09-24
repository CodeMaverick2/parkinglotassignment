import java.util.HashSet;
import java.util.Set;

public class Vehicle {
    private final String id;
    private final VehicleType type;
    private final Set<Service> reqServices;
    
    public Vehicle(String id, VehicleType type, Set<Service> reqServices) {
        this.id = id;
        this.type = type;
        this.reqServices = new HashSet<>(reqServices);
    }
    
    public Vehicle(String id, VehicleType type) {
        this(id, type, new HashSet<>());
    }
    
    public String getId() {
        return id;
    }
    
    public VehicleType getType() {
        return type;
    }
    
    public Set<Service> getReqServices() {
        return new HashSet<>(reqServices);
    }
    
    public void addRequiredService(Service service) {
        reqServices.add(service);
    }
    
    public boolean requiresService(Service service) {
        return reqServices.contains(service);
    }
    
    @Override
    public String toString() {
        return "Vehicle{id='" + id + "', type=" + type + ", services=" + reqServices + "}";
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Vehicle vehicle = (Vehicle) obj;
        return id.equals(vehicle.id);
    }
    
    @Override
    public int hashCode() {
        return id.hashCode();
    }
}