public class Application {
    public Transport create(TransportFactory factory, String type) {
        Transport transport = factory.createTransport(type);
        transport.prepare(factory);
        return transport;
    }
}