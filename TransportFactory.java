public interface TransportFactory {
    Transport createTransport(String type);
    Attribute createAttribute();
}