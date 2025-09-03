import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

import java.awt.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class StudentList extends JFrame {
    private JTable table;
    private DefaultTableModel model;

    public StudentList() {
        setTitle("Student Information List");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE); // Close only this window

        model = new DefaultTableModel(new String[]{"ID", "First Name", "Middle Name", "Last Name", "Course", "Status"}, 0) {
        };
        table = new JTable(model);
        table.setFillsViewportHeight(true);

        // Add sorting system
        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(model);
        table.setRowSorter(sorter);

        JPanel sortPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel sortLabel = new JLabel("Sort by:");
        String[] sortOptions = {"Last Name", "Course", "ID", "Status"};
        JComboBox<String> sortCombo = new JComboBox<>(sortOptions);

        sortCombo.addActionListener(e -> {
            int col = 3; // Default: Last Name
            switch (sortCombo.getSelectedIndex()) {
                case 0: col = 3; break; // Last Name
                case 1: col = 4; break; // Course
                case 2: col = 0; break; // ID
                case 3: col = 5; break; // Status
            }
            List<RowSorter.SortKey> keys = new ArrayList<>();
            keys.add(new RowSorter.SortKey(col, SortOrder.ASCENDING));
            sorter.setSortKeys(keys);
            sorter.sort();
        });

        sortPanel.add(sortLabel);
        sortPanel.add(sortCombo);
        add(sortPanel, BorderLayout.NORTH);

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        loadStudentsFromFile();
    }
    private void loadStudentsFromFile() {
        String dbFile = System.getProperty("user.home") + File.separator + "student_db.txt";
        File file = new File(dbFile);

        if (!file.exists()) {
            JOptionPane.showMessageDialog(this, "No student database found!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",", -1); // -1 keeps empty values
                if (data.length >= 6) { // Ensure correct columns
                    // Add the row to the table
                    model.addRow(new Object[]{data[0], data[1], data[2], data[3], data[4], data[5]});
                }
            }

        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error reading student database: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StudentList().setVisible(true));
    }
}
