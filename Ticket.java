import java.util.Date;
public class Ticket {
    private final ParkingSpot spot;
    private final Date inTime;
    private Date outTime;
    private boolean isActive;
    
    public Ticket(ParkingSpot spot, Date inTime) {
        this.spot = spot;
        this.inTime = inTime;
        this.outTime = null;
        this.isActive = true;
    }
    
    public ParkingSpot getSpot() {
        return spot;
    }
    
    public Date getInTime() {
        return inTime;
    }
    
    public Date getOutTime() {
        return outTime;
    }
    
    public void setOutTime(Date outTime) {
        this.outTime = outTime;
    }
    
    public boolean isActive() {
        return isActive;
    }
    
    public void deactivate() {
        this.isActive = false;
    }
    
    public long getDurationInHours() {
        if (outTime == null) {
            return (System.currentTimeMillis() - inTime.getTime()) / (1000*60*60);
        }
        return (outTime.getTime() - inTime.getTime()) / (1000*60*60);
    }
    
    public double calculateTotalCost() {
        long hours = getDurationInHours();
        double spotPrice = spot.getSpotPrice();
        return spotPrice * Math.max(1, hours);
    }
    
    @Override
    public String toString() {
        return "Ticket{spot=" + spot.getId() + ", inTime=" + inTime + 
               ", outTime=" + outTime + ", active=" + isActive + 
               ", duration=" + getDurationInHours() + "h, cost=$" + calculateTotalCost() + "}";
    }
}