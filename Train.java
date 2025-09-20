public class Train extends Transport {
    public Train(String type) {
        super(type);
    }

    @Override
    protected String getTransportType() {
        return "train";
    }
}