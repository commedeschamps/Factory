public class Bike extends Transport {
    public Bike(String type) {
        super(type);
    }

    @Override
    protected String getTransportType() {
        return "bike";
    }
}