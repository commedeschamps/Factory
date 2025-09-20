public class CarFactory implements TransportFactory {
    @Override
    public Transport createTransport(String type) {
        return new Car(type);
    }

    @Override
    public Attribute createAttribute() {
        return new CarAttribute();
    }
}