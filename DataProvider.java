import java.util.List;

public class DataProvider {
    public static List<Transport> getTransports(Application application) {
        return List.of(
                application.create(new CarFactory(), "Sedan"),
                application.create(new BikeFactory(), "Mountain Bike"),
                application.create(new TrainFactory(), "Passenger Train"),
                application.create(new PlaneFactory(),("Airbus A320 Commercial Plane"))
        );
    }
}