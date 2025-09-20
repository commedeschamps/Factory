public class Car extends Transport {
    public Car(String type) {
        super(type);
    }

    @Override
    protected String getTransportType() {
        return "car";
    }
}