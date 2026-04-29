package f1management;

import java.io.Serializable;

public abstract class Driver implements Serializable {
    protected String name;
    protected String location;
    protected String team;

    public Driver(String name, String location, String team) {
        this.name = name;
        this.location = location;
        this.team = team;
    }

    public String getName() { return name; }
    public String getLocation() { return location; }
    public String getTeam() { return team; }
}