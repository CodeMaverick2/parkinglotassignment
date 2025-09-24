import java.util.Date;

public class ExitGate {
    private final String id;
    
    public ExitGate(String id) {
        this.id = id;
    }
    
    public String getId() {
        return id;
    }
    
    public double processPayment(Vehicle vehicle) {
        Ticket ticket = TicketMap.getTicketByVehicleID(vehicle.getId());
        
        ticket.setOutTime(new Date());
        
        double totalCost = ticket.calculateTotalCost();
        
        ParkingSpot spot = ticket.getSpot();
        Vehicle unparkedVehicle = spot.unparkVehicle();
        
        if (!unparkedVehicle.equals(vehicle)) {
            throw new IllegalStateException("Vehicle mismatch during exit");
        }
        
        ticket.deactivate();
        
        TicketMap.removeTicket(vehicle.getId());
        
        System.out.println("Vehicle " + vehicle.getId() + " exited from spot " + spot.getId() + 
                          " after " + ticket.getDurationInHours() + " hours. Total cost: $" + totalCost);
        
        return totalCost;
    }
    
    public boolean canExit(Vehicle vehicle) {
        return TicketMap.hasActiveTicket(vehicle.getId());
    }
    
    public double getCurrentCost(Vehicle vehicle) {
        Ticket ticket = TicketMap.getTicketByVehicleID(vehicle.getId());
        if (ticket == null) {
            return 0.0;
        }
        return ticket.calculateTotalCost();
    }
    
    @Override
    public String toString() {
        return "ExitGate{id='" + id + "'}";
    }
}