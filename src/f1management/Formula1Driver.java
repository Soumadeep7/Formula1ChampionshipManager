package f1management;

public class Formula1Driver extends Driver {

    private int first, second, third, points, races;

    public Formula1Driver(String name, String location, String team) {
        super(name, location, team);
    }

    public void addRaceResult(int pos) {
        if (pos < 1 || pos > 10) return;

        races++;
        switch (pos) {
            case 1: first++; points += 25; break;
            case 2: second++; points += 18; break;
            case 3: third++; points += 15; break;
            case 4: points += 12; break;
            case 5: points += 10; break;
            case 6: points += 8; break;
            case 7: points += 6; break;
            case 8: points += 4; break;
            case 9: points += 2; break;
            case 10: points += 1; break;
        }
    }

    public int getPoints() { return points; }
    public int getFirst() { return first; }
    public int getSecond() { return second; }
    public int getThird() { return third; }
    public int getRaces() { return races; }
}