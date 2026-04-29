package f1management;

import java.io.*;
import java.util.*;

public class Formula1ChampionshipManager implements ChampionshipManager {

    private List<Formula1Driver> drivers = new ArrayList<>();

    @Override
    public void addDriver(Formula1Driver d) {
        for (Formula1Driver driver : drivers) {
            if (driver.getTeam() != null && d.getTeam() != null &&
                    driver.getTeam().equalsIgnoreCase(d.getTeam())) {
                throw new IllegalArgumentException("Team already exists!");
            }
        }
        drivers.add(d);
    }

    @Override
    public void deleteDriver(String name) {
        drivers.removeIf(d -> d.getName().equalsIgnoreCase(name));
    }

    @Override
    public List<Formula1Driver> getDrivers() {
        return drivers;
    }

    public void sortDrivers() {
        drivers.sort((a, b) -> {
            if (b.getPoints() != a.getPoints())
                return b.getPoints() - a.getPoints();
            return b.getFirst() - a.getFirst();
        });
    }

    public void saveToFile() throws IOException {
        ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("data.ser"));
        out.writeObject(drivers);
        out.close();
    }

    public void loadFromFile() throws IOException, ClassNotFoundException {
        ObjectInputStream in = new ObjectInputStream(new FileInputStream("data.ser"));
        drivers = (ArrayList<Formula1Driver>) in.readObject();
        in.close();
    }
}
