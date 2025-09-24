import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ParkingLot {
    private final List<EntryGate> entryGates;
    private final List<ParkingSpot> spots;
    private final Set<Service> services;
    private final List<ExitGate> exitGates;
    private final String name;
    
    public ParkingLot(String name) {
        this.name = name;
        this.entryGates = new ArrayList<>();
        this.spots = new ArrayList<>();
        this.services = new HashSet<>();
        this.exitGates = new ArrayList<>();
    }
    
    public String getName() {
        return name;
    }
    
    public List<EntryGate> getEntryGates() {
        return new ArrayList<>(entryGates);
    }
    
    public List<ParkingSpot> getSpots() {
        return new ArrayList<>(spots);
    }
    
    public Set<Service> getServices() {
        return new HashSet<>(services);
    }
    
    public List<ExitGate> getExitGates() {
        return new ArrayList<>(exitGates);
    }
    
    public void addEntryGate(EntryGate entryGate) {
        entryGates.add(entryGate);
    }
    
    public void addExitGate(ExitGate exitGate) {
        exitGates.add(exitGate);
    }
    
    public void addParkingSpot(ParkingSpot spot) {
        spots.add(spot);
    }
    
    public void addService(Service service) {
        services.add(service);
    }
    
    public List<ParkingSpot> getAvailableSpots(VehicleType vehicleType) {
        List<ParkingSpot> availableSpots = new ArrayList<>();
        for (ParkingSpot spot : spots) {
            if (!spot.isOccupied() && spot.getSupportedType() == vehicleType) {
                availableSpots.add(spot);
            }
        }
        return availableSpots;
    }
    
    public List<ParkingSpot> getOccupiedSpots() {
        List<ParkingSpot> occupiedSpots = new ArrayList<>();
        for (ParkingSpot spot : spots) {
            if (spot.isOccupied()) {
                occupiedSpots.add(spot);
            }
        }
        return occupiedSpots;
    }
    
    
    @Override
    public String toString() {
        return "ParkingLot{name='" + name + "', spots=" + spots.size() + 
               ", entryGates=" + entryGates.size() + ", exitGates=" + exitGates.size() + "}";
    }
}