public class PlaneFactory implements TransportFactory {
    @Override
    public Transport createTransport(String type) {
        return new Plane(type);
    }

    @Override
    public Attribute createAttribute() {
        return new PlaneAttribute();
    }
}