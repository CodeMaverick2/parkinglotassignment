public class Charging implements Service {
    private static final double CHARGING_RATE = 5.0;
    private static final String SERVICE_NAME = "Charging";
    
    @Override
    public double getPriceRate() {
        return CHARGING_RATE;
    }
    
    @Override
    public String getServiceName() {
        return SERVICE_NAME;
    }
    
    @Override
    public String toString() {
        return SERVICE_NAME + " ($" + CHARGING_RATE + "/hour)";
    }
}