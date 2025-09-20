public class TrainFactory implements TransportFactory {
    @Override
    public Transport createTransport(String type) {
        return new Train(type);
    }

    @Override
    public Attribute createAttribute() {
        return new TrainAttribute();
    }
}