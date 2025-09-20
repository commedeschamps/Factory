public class Plane extends Transport {
    public Plane(String type) {
        super(type);
    }

  @Override
protected String getTransportType() {
    return "plane";
    }
}