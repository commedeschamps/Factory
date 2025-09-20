public abstract class Transport {
   private String type;
   private Attribute attribute;

   public String getType() {
        return type;
    }
    public Attribute getAttribute() {
        return attribute;
    }

    public Transport(String type) {
        this.type = type;
    }

    public void setAttribute(Attribute attribute) {
        this.attribute = attribute;
    }

    public void description() {
        System.out.println("I am a " + getTransportType() + " - " + type);
        System.out.println("My attribute - " + attribute.getName());
    }

    protected abstract String getTransportType();

    public void prepare(TransportFactory factory) {
        setAttribute(factory.createAttribute());
    }
}
