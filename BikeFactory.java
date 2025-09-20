public class BikeFactory implements TransportFactory {
    @Override
    public Transport createTransport(String type) {
        return new Bike(type);
    }

    @Override
    public Attribute createAttribute() {
        return new BikeAttribute();
    }
}