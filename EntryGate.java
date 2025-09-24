import java.util.Date;
import java.util.List;

public class EntryGate {
    private final String id;
    private final AllocStrat strategy;
    private final List<ParkingSpot> spots;
    
    public EntryGate(String id, AllocStrat strategy, List<ParkingSpot> spots) {
        this.id = id;
        this.strategy = strategy;
        this.spots = spots;
    }
    
    public String getId() {
        return id;
    }
    
    public AllocStrat getStrategy() {
        return strategy;
    }
    
    public Ticket generateTicket(Vehicle vehicle) {
        ParkingSpot availableSpot = strategy.findNearestSpot(vehicle, spots);
        
        if (availableSpot == null) {
            System.out.println("No available spots for vehicle " + vehicle.getId() + " of type " + vehicle.getType());
            return null;
        }
        
        availableSpot.parkVehicle(vehicle);
        
        Ticket ticket = new Ticket(availableSpot, new Date());
        
        TicketMap.addTicket(vehicle.getId(), ticket);
        
        System.out.println("Vehicle " + vehicle.getId() + " parked in spot " + availableSpot.getId() + 
                          " using " + strategy.getStrategyName());
        
        return ticket;
    }
    
    public boolean canEnter(Vehicle vehicle) {
        return strategy.findNearestSpot(vehicle, spots) != null;
    }
    
    @Override
    public String toString() {
        return "EntryGate{id='" + id + "', strategy=" + strategy.getStrategyName() + "}";
    }
}