package f1management;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class Formula1GUI extends JFrame {

    private Formula1ChampionshipManager manager = new Formula1ChampionshipManager();
    private DefaultTableModel model;

    public Formula1GUI() {
        setTitle("F1 Manager");
        setSize(900, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        model = new DefaultTableModel(
                new String[]{"Name","Team","Points","1st","2nd","3rd","Races"}, 0);

        JTable table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel panel = new JPanel();

        JButton add = new JButton("Add Driver");
        JButton del = new JButton("Delete");
        JButton race = new JButton("Add Race");
        JButton sort = new JButton("Sort");
        JButton save = new JButton("Save");
        JButton load = new JButton("Load");

        panel.add(add); panel.add(del); panel.add(race);
        panel.add(sort); panel.add(save); panel.add(load);

        add(panel, BorderLayout.SOUTH);

        add.addActionListener(e -> addDriver());
        del.addActionListener(e -> deleteDriver());
        race.addActionListener(e -> addRace());
        sort.addActionListener(e -> { manager.sortDrivers(); refresh(); });
        save.addActionListener(e -> saveData());
        load.addActionListener(e -> loadData());

        try {
            manager.loadFromFile();
            refresh();
        } catch (Exception e) {
            // first time run → file may not exist, ignore
        }
    }

    private void addDriver() {
        try {
            String n = JOptionPane.showInputDialog("Enter Name:");
            if (n == null || n.trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Name is required!");
                return;
            }

            String l = JOptionPane.showInputDialog("Enter Location:");
            if (l == null || l.trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Location is required!");
                return;
            }

            String t = JOptionPane.showInputDialog("Enter Team:");
            if (t == null || t.trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Team is required!");
                return;
            }

            manager.addDriver(new Formula1Driver(
                    n.trim(), l.trim(), t.trim()
            ));

            refresh();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }
    private void deleteDriver() {
        String n = JOptionPane.showInputDialog("Enter name");
        manager.deleteDriver(n);
        refresh();
    }

    private void addRace() {
        for (Formula1Driver d : manager.getDrivers()) {
            String input = JOptionPane.showInputDialog("Position for " + d.getName());
            try {
                int pos = Integer.parseInt(input);
                d.addRaceResult(pos);
            } catch (Exception ignored) {}
        }
        refresh();
    }

    private void saveData() {
        try {
            manager.saveToFile();
            JOptionPane.showMessageDialog(this, "Data saved successfully!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Save error");
        }
    }

    private void loadData() {
        try {
            manager.loadFromFile();
            refresh();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Load error");
        }
    }

    private void refresh() {
        model.setRowCount(0);
        for (Formula1Driver d : manager.getDrivers()) {
            model.addRow(new Object[]{
                    d.getName(), d.getTeam(), d.getPoints(),
                    d.getFirst(), d.getSecond(), d.getThird(), d.getRaces()
            });
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Formula1GUI().setVisible(true));
    }
}
