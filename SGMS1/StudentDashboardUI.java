import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;
import java.util.*;

// ✅ Chart Libraries (TOP ONLY)
import org.jfree.chart.*;
import org.jfree.chart.plot.PiePlot;
import org.jfree.data.general.DefaultPieDataset;
import org.jfree.data.category.DefaultCategoryDataset;

public class StudentDashboardUI extends JFrame {

    DefaultTableModel model;
    JTable table;
    JLabel avgLabel;
    ArrayList<String> subjects = new ArrayList<>();

    public StudentDashboardUI() {

        setTitle("Student Analytics Dashboard");
        setSize(1200,700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(Color.WHITE);

        // HEADER
        JLabel title = new JLabel("Student Analytics Dashboard", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 30));
        title.setForeground(new Color(20,40,90));
        title.setBorder(BorderFactory.createEmptyBorder(20,10,20,10));
        add(title, BorderLayout.NORTH);

        // TABLE
        model = new DefaultTableModel();
        table = new JTable(model);
        model.addColumn("ID");
        model.addColumn("Name");
        styleTable();

        JPanel tableCard = new JPanel(new BorderLayout());
        tableCard.setBackground(Color.WHITE);
        tableCard.setBorder(BorderFactory.createEmptyBorder(15,15,15,15));
        tableCard.add(new JScrollPane(table));
        add(tableCard, BorderLayout.CENTER);

        // SIDEBAR
        JPanel side = createGradientPanel();
        side.setLayout(new BoxLayout(side, BoxLayout.Y_AXIS));
        side.setPreferredSize(new Dimension(280, getHeight()));
        side.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        JTextField id = input();
        JTextField name = input();
        JTextField subject = input();
        JTextField marks = input();

        JButton addSub = btn("Add Subject");
        JButton addMarks = btn("Add Marks");
        JButton avgBtn = btn("Average");
        JButton topperBtn = btn("Topper");
        JButton pieBtn = btn("Pie Chart");
        JButton barBtn = btn("Bar Chart");
        JButton loadBtn = btn("Load CSV");

        avgLabel = new JLabel("Class Average: ");
        avgLabel.setForeground(Color.WHITE);

        side.add(label("ID")); side.add(id);
        side.add(label("Name")); side.add(name);
        side.add(label("Subject")); side.add(subject);
        side.add(label("Marks")); side.add(marks);

        side.add(Box.createVerticalStrut(10));
        side.add(addSub);
        side.add(addMarks);

        side.add(Box.createVerticalStrut(10));
        side.add(loadBtn);
        side.add(avgBtn);
        side.add(topperBtn);
        side.add(pieBtn);
        side.add(barBtn);
        side.add(avgLabel);

        add(side, BorderLayout.WEST);

        // ACTIONS

        addSub.addActionListener(e -> {
            String sub = subject.getText();
            if(!subjects.contains(sub)){
                subjects.add(sub);
                model.addColumn(sub);

                if(model.getColumnCount() == 2 + subjects.size()){
                    model.addColumn("Total");
                    model.addColumn("Average");
                }
            }
        });

        addMarks.addActionListener(e -> {
            try{
                double m = Double.parseDouble(marks.getText());

                Object[] row = new Object[model.getColumnCount()];
                row[0] = id.getText();
                row[1] = name.getText();

                double total = 0;

                for(int i=0;i<subjects.size();i++){
                    row[i+2] = m;
                    total += m;
                }

                double avg = total / subjects.size();

                row[2+subjects.size()] = total;
                row[3+subjects.size()] = avg;

                model.addRow(row);

            }catch(Exception ex){
                JOptionPane.showMessageDialog(this,"Invalid Input");
            }
        });

        avgBtn.addActionListener(e -> calculateAverage());
        topperBtn.addActionListener(e -> showTopper());
        pieBtn.addActionListener(e -> showPieChart());
        barBtn.addActionListener(e -> showBarChart());
        loadBtn.addActionListener(e -> loadCSV());

        setVisible(true);
    }

    // ================= LOGIC =================

    void calculateAverage(){
        if(table.getRowCount() == 0){
            avgLabel.setText("Class Average: No Data");
            return;
        }

        double sum=0;
        for(int i=0;i<table.getRowCount();i++){
            sum += Double.parseDouble(table.getValueAt(i,3+subjects.size()).toString());
        }

        avgLabel.setText("Class Average: " + String.format("%.2f", sum/table.getRowCount()));
    }

    void showTopper(){
        if(table.getRowCount()==0){
            JOptionPane.showMessageDialog(this,"No Data");
            return;
        }

        double max = -1;
        int index = -1;

        for(int i=0;i<table.getRowCount();i++){
            double val = Double.parseDouble(table.getValueAt(i,3+subjects.size()).toString());
            if(val > max){
                max = val;
                index = i;
            }
        }

        JOptionPane.showMessageDialog(this,
                "Topper\nID: "+table.getValueAt(index,0)+
                "\nName: "+table.getValueAt(index,1)+
                "\nTotal: "+table.getValueAt(index,2+subjects.size()));
    }

    void loadCSV(){
        JFileChooser fc = new JFileChooser();

        if(fc.showOpenDialog(this)==JFileChooser.APPROVE_OPTION){
            try{
                BufferedReader br = new BufferedReader(new FileReader(fc.getSelectedFile()));

                model.setRowCount(0);
                model.setColumnCount(0);
                subjects.clear();

                String line = br.readLine();
                String[] header = line.split(",");

                model.addColumn("ID");
                model.addColumn("Name");

                for(int i=2;i<header.length;i++){
                    subjects.add(header[i]);
                    model.addColumn(header[i]);
                }

                model.addColumn("Total");
                model.addColumn("Average");

                while((line = br.readLine())!=null){
                    String[] data = line.split(",");
                    Object[] row = new Object[model.getColumnCount()];

                    row[0]=data[0];
                    row[1]=data[1];

                    double total=0;

                    for(int i=0;i<subjects.size();i++){
                        double marks = Double.parseDouble(data[i+2]);
                        row[i+2]=marks;
                        total+=marks;
                    }

                    row[2+subjects.size()] = total;
                    row[3+subjects.size()] = total/subjects.size();

                    model.addRow(row);
                }

                br.close();

            }catch(Exception ex){
                JOptionPane.showMessageDialog(this,"CSV Error");
            }
        }
    }

    // ================= CHARTS =================

    void showPieChart(){
        DefaultPieDataset dataset = new DefaultPieDataset();

        for(int i=0;i<table.getRowCount();i++){
            dataset.setValue(
                    table.getValueAt(i,1).toString(),
                    Double.parseDouble(table.getValueAt(i,2+subjects.size()).toString())
            );
        }

        JFreeChart chart = ChartFactory.createPieChart("Performance", dataset,true,true,false);

        PiePlot plot = (PiePlot) chart.getPlot();
        plot.setBackgroundPaint(Color.WHITE);

        new ChartFrame("Pie Chart", chart).setVisible(true);
    }

    void showBarChart(){
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();

        for(int i=0;i<table.getRowCount();i++){
            dataset.addValue(
                    Double.parseDouble(table.getValueAt(i,2+subjects.size()).toString()),
                    "Marks",
                    table.getValueAt(i,1).toString()
            );
        }

        JFreeChart chart = ChartFactory.createBarChart(
                "Student Comparison","Students","Marks",dataset
        );

        new ChartFrame("Bar Chart", chart).setVisible(true);
    }

    // ================= UI HELPERS =================

    JPanel createGradientPanel(){
        return new JPanel(){
            protected void paintComponent(Graphics g){
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setPaint(new GradientPaint(0,0,new Color(10,25,70),0,getHeight(),new Color(30,60,120)));
                g2.fillRect(0,0,getWidth(),getHeight());
            }
        };
    }

    void styleTable(){
        table.setRowHeight(32);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
    }

    JTextField input(){
        JTextField f = new JTextField();
        f.setMaximumSize(new Dimension(Integer.MAX_VALUE,35));
        return f;
    }

    JButton btn(String t){
        JButton b = new JButton(t);
        b.setMaximumSize(new Dimension(Integer.MAX_VALUE,40));
        b.setFocusPainted(false);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return b;
    }

    JLabel label(String t){
        JLabel l = new JLabel(t);
        l.setForeground(Color.WHITE);
        return l;
    }

    public static void main(String[] args) {
        new StudentDashboardUI();
    }
}