public class ParkingLotDemo {
    
    public static void main(String[] args) {
        ParkingLot parkingLot = new ParkingLot("PTown Plaza");
        
        parkingLot.addParkingSpot(new CarSpot("C1"));
        parkingLot.addParkingSpot(new CarSpot("C2"));
        parkingLot.addParkingSpot(new BikeSpot("B1"));
        parkingLot.addParkingSpot(new BikeSpot("B2"));
        parkingLot.addParkingSpot(new LargeVhSpot("L1"));
        
        EntryGate entryGate1 = new EntryGate("Entry-1", new NearestAvailableSpotStrategy(), parkingLot.getSpots());
        EntryGate entryGate2 = new EntryGate("Entry-2", new NearestAvailableSpotStrategy(), parkingLot.getSpots());
        ExitGate exitGate = new ExitGate("Exit-1");
        
        parkingLot.addEntryGate(entryGate1);
        parkingLot.addEntryGate(entryGate2);
        parkingLot.addExitGate(exitGate);
        
        Vehicle car = new Vehicle("CAR-001", VehicleType.CAR);
        Vehicle bike = new Vehicle("BIKE-001", VehicleType.BIKE);
        Vehicle truck = new Vehicle("TRUCK-001", VehicleType.LARGE_VH);
        
        Ticket carTicket = entryGate1.generateTicket(car);
        Ticket bikeTicket = entryGate2.generateTicket(bike);
        Ticket truckTicket = entryGate1.generateTicket(truck);
        
        exitGate.processPayment(car);
        exitGate.processPayment(bike);
        exitGate.processPayment(truck);
    }
}