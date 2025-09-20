public class Main {
    public static void main(String[] args) {
        Application application = new Application();

        for (Transport transport : DataProvider.getTransports(application)) {
            transport.description();
        }
    }
}
