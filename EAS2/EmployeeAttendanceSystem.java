import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;

public class EmployeeAttendanceSystem extends JFrame implements ActionListener {

    // =====================================================
    // EMPLOYEE CLASS
    // =====================================================

    class Employee {

        String name;
        String department;
        String status;
        String checkIn;
        String checkOut;

        Employee(String name, String department) {

            this.name = name;
            this.department = department;
            this.status = "Absent";
            this.checkIn = "-";
            this.checkOut = "-";
        }
    }

    // =====================================================
    // ARRAYLIST DATA STORAGE
    // =====================================================

    ArrayList<Employee> employees = new ArrayList<>();

    // =====================================================
    // UI COMPONENTS
    // =====================================================

    JLabel titleLabel;

    JLabel totalLabel;
    JLabel presentLabel;
    JLabel absentLabel;

    JComboBox<String> employeeCombo;

    JButton loadCSVButton;
    JButton checkInButton;
    JButton checkOutButton;
    JButton clearButton;

    JTable table;
    DefaultTableModel model;

    int presentEmployees = 0;

    // =====================================================
    // CONSTRUCTOR
    // =====================================================

    EmployeeAttendanceSystem() {

        setTitle("Employee Attendance Dashboard");

        setSize(1000, 650);

        setLayout(null);

        setLocationRelativeTo(null);

        getContentPane().setBackground(
                new Color(240, 245, 249)
        );

        // =================================================
        // TITLE
        // =================================================

        titleLabel = new JLabel(
                "Employee Attendance Dashboard"
        );

        titleLabel.setBounds(250, 20, 500, 40);

        titleLabel.setFont(
                new Font("Arial", Font.BOLD, 30)
        );

        add(titleLabel);

        // =================================================
        // PANEL
        // =================================================

        JPanel panel = new JPanel();

        panel.setLayout(null);

        panel.setBounds(30, 90, 920, 120);

        panel.setBackground(Color.WHITE);

        add(panel);

        JLabel empLabel = new JLabel("Select Employee");

        empLabel.setBounds(20, 20, 200, 30);

        empLabel.setFont(
                new Font("Arial", Font.BOLD, 18)
        );

        panel.add(empLabel);

        employeeCombo = new JComboBox<>();

        employeeCombo.setBounds(20, 60, 300, 35);

        employeeCombo.setFont(
                new Font("Arial", Font.PLAIN, 16)
        );

        panel.add(employeeCombo);

        // =================================================
        // BUTTONS
        // =================================================

        loadCSVButton = new JButton("Load CSV");

        loadCSVButton.setBounds(360, 20, 150, 35);

        loadCSVButton.setBackground(Color.CYAN);

        loadCSVButton.addActionListener(this);

        panel.add(loadCSVButton);

        checkInButton = new JButton("Check In");

        checkInButton.setBounds(540, 20, 150, 35);

        checkInButton.setBackground(Color.GREEN);

        checkInButton.addActionListener(this);

        panel.add(checkInButton);

        checkOutButton = new JButton("Check Out");

        checkOutButton.setBounds(360, 65, 150, 35);

        checkOutButton.setBackground(Color.ORANGE);

        checkOutButton.addActionListener(this);

        panel.add(checkOutButton);

        clearButton = new JButton("Clear Attendance");

        clearButton.setBounds(540, 65, 150, 35);

        clearButton.setBackground(Color.PINK);

        clearButton.addActionListener(this);

        panel.add(clearButton);

        // =================================================
        // STATISTICS
        // =================================================

        JPanel statsPanel = new JPanel();

        statsPanel.setLayout(
                new GridLayout(1, 3, 20, 20)
        );

        statsPanel.setBounds(30, 230, 920, 80);

        statsPanel.setBackground(
                new Color(240, 245, 249)
        );

        add(statsPanel);

        totalLabel = createStatLabel(
                "Total Employees : 0"
        );

        presentLabel = createStatLabel(
                "Present : 0"
        );

        absentLabel = createStatLabel(
                "Absent : 0"
        );

        statsPanel.add(totalLabel);

        statsPanel.add(presentLabel);

        statsPanel.add(absentLabel);

        // =================================================
        // TABLE
        // =================================================

        String columns[] = {
                "Employee",
                "Department",
                "Date",
                "Check In",
                "Check Out",
                "Status"
        };

        model = new DefaultTableModel(columns, 0);

        table = new JTable(model);

        table.setRowHeight(30);

        JScrollPane scrollPane =
                new JScrollPane(table);

        scrollPane.setBounds(30, 340, 920, 220);

        add(scrollPane);

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setVisible(true);
    }

    // =====================================================
    // CREATE STAT LABEL
    // =====================================================

    JLabel createStatLabel(String text) {

        JLabel label = new JLabel(
                text,
                JLabel.CENTER
        );

        label.setOpaque(true);

        label.setBackground(Color.WHITE);

        label.setFont(
                new Font("Arial", Font.BOLD, 20)
        );

        return label;
    }

    // =====================================================
    // LOAD CSV
    // =====================================================

    void loadCSV(File file) {

        try {

            BufferedReader br =
                    new BufferedReader(
                            new FileReader(file)
                    );

            String line;

            br.readLine();

            employees.clear();

            employeeCombo.removeAllItems();

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                if (data.length >= 2) {

                    Employee emp =
                            new Employee(
                                    data[0].trim(),
                                    data[1].trim()
                            );

                    employees.add(emp);

                    employeeCombo.addItem(emp.name);
                }
            }

            br.close();

            updateStatistics();

            refreshTable();

            JOptionPane.showMessageDialog(
                    this,
                    "CSV Loaded Successfully"
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "CSV Error : " + e.getMessage()
            );
        }
    }

    // =====================================================
    // CHECK IN
    // =====================================================

    void checkIn() {

        String selected =
                (String) employeeCombo.getSelectedItem();

        if (selected == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "No Employee Selected"
            );

            return;
        }

        for (Employee emp : employees) {

            if (emp.name.equals(selected)) {

                if (emp.status.equals("Present")) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Already Checked In"
                    );

                    return;
                }

                emp.status = "Present";

                emp.checkIn =
                        LocalTime.now()
                                .withNano(0)
                                .toString();

                emp.checkOut = "-";

                presentEmployees++;

                break;
            }
        }

        updateStatistics();

        refreshTable();

        JOptionPane.showMessageDialog(
                this,
                selected + " Checked In"
        );
    }

    // =====================================================
    // CHECK OUT
    // =====================================================

    void checkOut() {

        String selected =
                (String) employeeCombo.getSelectedItem();

        if (selected == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "No Employee Selected"
            );

            return;
        }

        for (Employee emp : employees) {

            if (emp.name.equals(selected)) {

                if (!emp.status.equals("Present")) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Employee Not Checked In"
                    );

                    return;
                }

                emp.status = "Checked Out";

                emp.checkOut =
                        LocalTime.now()
                                .withNano(0)
                                .toString();

                presentEmployees--;

                break;
            }
        }

        updateStatistics();

        refreshTable();

        JOptionPane.showMessageDialog(
                this,
                selected + " Checked Out"
        );
    }

    // =====================================================
    // REFRESH TABLE
    // =====================================================

    void refreshTable() {

        model.setRowCount(0);

        String date =
                LocalDate.now().toString();

        for (Employee emp : employees) {

            model.addRow(
                    new Object[] {

                            emp.name,

                            emp.department,

                            date,

                            emp.checkIn,

                            emp.checkOut,

                            emp.status
                    }
            );
        }
    }

    // =====================================================
    // UPDATE STATS
    // =====================================================

    void updateStatistics() {

        totalLabel.setText(
                "Total Employees : " +
                        employees.size()
        );

        presentLabel.setText(
                "Present : " +
                        presentEmployees
        );

        absentLabel.setText(
                "Absent : " +
                        (employees.size() - presentEmployees)
        );
    }

    // =====================================================
    // CLEAR ATTENDANCE
    // =====================================================

    void clearAttendance() {

        for (Employee emp : employees) {

            emp.status = "Absent";

            emp.checkIn = "-";

            emp.checkOut = "-";
        }

        presentEmployees = 0;

        updateStatistics();

        refreshTable();

        JOptionPane.showMessageDialog(
                this,
                "Attendance Cleared"
        );
    }

    // =====================================================
    // BUTTON ACTIONS
    // =====================================================

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == loadCSVButton) {

            JFileChooser chooser =
                    new JFileChooser();

            int result =
                    chooser.showOpenDialog(this);

            if (result ==
                    JFileChooser.APPROVE_OPTION) {

                File file =
                        chooser.getSelectedFile();

                loadCSV(file);
            }
        }

        if (e.getSource() == checkInButton) {

            checkIn();
        }

        if (e.getSource() == checkOutButton) {

            checkOut();
        }

        if (e.getSource() == clearButton) {

            clearAttendance();
        }
    }

    // =====================================================
    // MAIN METHOD
    // =====================================================

    public static void main(String[] args) {

        new EmployeeAttendanceSystem();
    }
}