import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class TicketMap {
    private static volatile TicketMap instance;
    private final Map<String, Ticket> ticketMap;
    
    private TicketMap() {
        this.ticketMap = new ConcurrentHashMap<>();
    }
    
    public static TicketMap getInstance() {
        if (instance == null) {
            synchronized (TicketMap.class) {
                if (instance == null) {
                    instance = new TicketMap();
                }
            }
        }
        return instance;
    }
    
    public static void addTicket(String vehicleId, Ticket ticket) {
        getInstance().ticketMap.put(vehicleId, ticket);
    }
    
    public static Ticket getTicketByVehicleID(String vehicleId) {
        return getInstance().ticketMap.get(vehicleId);
    }
    
    public static Ticket removeTicket(String vehicleId) {
        return getInstance().ticketMap.remove(vehicleId);
    }
    
    public static boolean hasActiveTicket(String vehicleId) {
        Ticket ticket = getTicketByVehicleID(vehicleId);
        return ticket != null && ticket.isActive();
    }
    
    public static Map<String, Ticket> getAllActiveTickets() {
        return Map.copyOf(getInstance().ticketMap);
    }
}