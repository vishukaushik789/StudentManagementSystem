import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class StudentUI {
    private StudentService service = new StudentService();
    private DefaultTableModel tableModel;
    private JTable table;
    private JTextField txtId, txtName, txtEmail;
    private JComboBox<String> cbCourse;

    public void init() {
        // Match the window look to your OS
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch (Exception e) {}

        JFrame frame = new JFrame("Student Management System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(900, 500);

        // --- LEFT PANEL: Input Form ---
        JPanel inputPanel = new JPanel(new GridLayout(8, 1, 5, 5));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Student Details"));
        inputPanel.setPreferredSize(new Dimension(250, 500));

        txtId = new JTextField();
        txtName = new JTextField();
        txtEmail = new JTextField();
        cbCourse = new JComboBox<>(new String[]{"MCA", "BCA", "B.Tech", "M.Tech"});

        JButton btnAdd = new JButton("Add Student");
        JButton btnUpdate = new JButton("Update Selected");
        JButton btnDelete = new JButton("Delete Selected");
        btnDelete.setBackground(new Color(255, 150, 150)); // Red tint for delete

        inputPanel.add(new JLabel("ID:")); inputPanel.add(txtId);
        inputPanel.add(new JLabel("Name:")); inputPanel.add(txtName);
        inputPanel.add(new JLabel("Email:")); inputPanel.add(txtEmail);
        inputPanel.add(new JLabel("Course:")); inputPanel.add(cbCourse);
        
        // --- BUTTON PANEL ---
        JPanel btnPanel = new JPanel(new GridLayout(3, 1, 5, 5));
        btnPanel.add(btnAdd);
        btnPanel.add(btnUpdate);
        btnPanel.add(btnDelete);

        // --- RIGHT PANEL: Table View ---
        String[] columns = {"ID", "Name", "Email", "Course"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);

        // --- BUTTON ACTIONS ---

        btnAdd.addActionListener(e -> {
            try {
                service.addStudent(new Student(Integer.parseInt(txtId.getText()), txtName.getText(), txtEmail.getText(), (String)cbCourse.getSelectedItem()));
                refreshTable();
                clearFields();
            } catch (Exception ex) { JOptionPane.showMessageDialog(frame, "Error: Check ID is a number"); }
        });

        btnUpdate.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                int id = Integer.parseInt(txtId.getText());
                service.updateStudent(id, new Student(id, txtName.getText(), txtEmail.getText(), (String)cbCourse.getSelectedItem()));
                refreshTable();
                clearFields();
            } else {
                JOptionPane.showMessageDialog(frame, "Select a row to update");
            }
        });

        btnDelete.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                int id = (int) tableModel.getValueAt(selectedRow, 0);
                service.deleteStudent(id);
                refreshTable();
                clearFields();
            }
        });

        // Click row to fill form
        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                txtId.setText(tableModel.getValueAt(row, 0).toString());
                txtName.setText(tableModel.getValueAt(row, 1).toString());
                txtEmail.setText(tableModel.getValueAt(row, 2).toString());
                cbCourse.setSelectedItem(tableModel.getValueAt(row, 3).toString());
                txtId.setEditable(false); // Don't allow ID change during update
            }
        });

        frame.setLayout(new BorderLayout(10, 10));
        frame.add(inputPanel, BorderLayout.WEST);
        frame.add(btnPanel, BorderLayout.SOUTH);
        frame.add(scrollPane, BorderLayout.CENTER);
        
        frame.setLocationRelativeTo(null); // Center window
        frame.setVisible(true);
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        for (Student s : service.getAllStudents()) {
            tableModel.addRow(new Object[]{s.getId(), s.getName(), s.getEmail(), s.getCourse()});
        }
    }

    private void clearFields() {
        txtId.setText(""); txtName.setText(""); txtEmail.setText("");
        txtId.setEditable(true);
    }

    public static void main(String[] args) {
        new StudentUI().init();
    }
}