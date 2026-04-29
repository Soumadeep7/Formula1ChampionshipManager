package f1management;

import java.util.List;

public interface ChampionshipManager {
    void addDriver(Formula1Driver d);
    void deleteDriver(String name);
    List<Formula1Driver> getDrivers();
}
