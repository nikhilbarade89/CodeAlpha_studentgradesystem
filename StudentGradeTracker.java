import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.IntSummaryStatistics;

// Model: Encapsulates student data and statistical logic
class Student {
    private String name;
    private int Maths; 
    private int Science;
    private int English;

    public Student(String name,int Maths,int Science,int English) {
        this.name = name;
        this.Maths=Maths;
        this.Science=Science;
        this.English=English;
    }

    public int[] getmarks(){
        return new int[]{Maths,Science,English};
    }

    public String getName() { return name; }

    // Uses Stream API for efficient statistical calculations [1, 2]
    public IntSummaryStatistics getStats() {
        return java.util.Arrays.stream(getmarks()).summaryStatistics();
    }
}

// View & Controller: Handles the GUI and user interactions
public class StudentGradeTracker extends JFrame {
    private ArrayList<Student> students = new ArrayList<>();
    private DefaultTableModel tableModel;
    private JTextField nameField, MathsField, ScienceField, EnglishField;
    private JTable table;

    @SuppressWarnings("unused")
    public StudentGradeTracker() {
        setTitle("Student Grade Tracker");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Input Panel (North)
        JPanel inputPanel = new JPanel(new GridLayout(5,2,5,5));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Enter Marks Obtained:"));
        
        inputPanel.add(new JLabel("Student Name:"));
        nameField = new JTextField();
        inputPanel.add(nameField);
        
        inputPanel.add(new JLabel("MATHS SCORE:"));
        MathsField=new JTextField();
        inputPanel.add(MathsField);

        inputPanel.add(new JLabel("SCIENCE SCORE:"));
        ScienceField=new JTextField();
        inputPanel.add(ScienceField);

        inputPanel.add(new JLabel("ENGLISH SCORE:"));
        EnglishField=new JTextField();
        inputPanel.add(EnglishField);
        
        JButton addButton = new JButton("Add Student");
        addButton.addActionListener(e -> handleAddStudent());
        inputPanel.add(addButton);

        JButton removebutton=new JButton("Delete Data");
        removebutton.addActionListener(e -> removestudent());
        inputPanel.add(removebutton);
        
        add(inputPanel, BorderLayout.NORTH);

        // Summary Report Table (Center) [3, 4]
        String[] columns = {"Name","Maths","Science","English","Avg Score", "Highest", "Lowest", "Result"};
        tableModel = new DefaultTableModel(columns, 0);
        table=new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        setVisible(true);
    }

    // Logic to manage input and validate data integrity [5, 6]
    private void handleAddStudent() {
        try{
            String name=nameField.getText().trim();
            int Maths=Integer.parseInt(MathsField.getText().trim());
            int Science = Integer.parseInt(ScienceField.getText().trim());
            int English=Integer.parseInt(EnglishField.getText().trim());
            if (name.isEmpty() || Maths<0 || Maths>100 || Science<0 || Science>100 || English<0 || English>100){
                JOptionPane.showMessageDialog(this,"Enter Valid Data");
                return;
            }
            students.add(new Student(name,Maths,Science,English));
            refreshTable();
            nameField.setText("");
            MathsField.setText("");
            ScienceField.setText("");
            EnglishField.setText("");
        }
        catch(NumberFormatException e){
            JOptionPane.showMessageDialog(this,"Please Enter numeric value.");

        }
    }
    private void removestudent(){
        int selectedrow=table.getSelectedRow();
        if(selectedrow ==-1){
            JOptionPane.showMessageDialog(this,"Select a Student to remove");
            return;
        }
        students.remove(selectedrow);
        tableModel.removeRow(selectedrow);
    }
        

    // Updates the JTable summary report [4, 8]
    private void refreshTable() {
        tableModel.setRowCount(0);
        for (Student s : students) {
            
            IntSummaryStatistics stats = s.getStats();
            double avg = stats.getAverage();
            int[] m=s.getmarks();
            String Result;
            if(m[0]<35 || m[1]<35 || m[2]<35){
                Result="Fail";
            }else{
                Result="Pass";
            }
            
            
            tableModel.addRow(new Object [] {
                s.getName(),
                m[0],
                m[1],
                m[2],
                String.format("%.2f",avg),
                stats.getMax(),
                stats.getMin(),
                Result
            });
        }
    }

    public static void main(String [] args) {
        SwingUtilities.invokeLater(StudentGradeTracker::new);
    }
}
