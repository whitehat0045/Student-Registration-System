
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class StudentRegistrationSystem extends JFrame {

    private final JTextField nameField = new JTextField(20);
    private final JTextField rollField = new JTextField(20);
    private final JTextField emailField = new JTextField(20);
    private final JTextField phoneField = new JTextField(20);

    private final JComboBox<String> genderBox =
            new JComboBox<>(new String[]{"Select gender", "Male", "Female", "Other"});

    private final JComboBox<String> courseBox =
            new JComboBox<>(new String[]{
                    "Select course",
                    "Information Technology",
                    "Computer Engineering",
                    "Electronics",
                    "Mechanical",
                    "Civil"
            });

    private final DefaultTableModel tableModel = new DefaultTableModel(
            new String[]{"Roll No.", "Student Name", "Gender", "Course", "Email", "Phone"}, 0) {

        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    private final JTable studentTable = new JTable(tableModel);
    private final List<String> registeredRollNumbers = new ArrayList<>();

    public StudentRegistrationSystem() {

        setTitle("Student Registration System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1050, 690);
        setMinimumSize(new Dimension(900, 620));
        setLocationRelativeTo(null);

        getContentPane().setBackground(new Color(245, 247, 251));
        setLayout(new BorderLayout(18, 18));

        add(createHeader(), BorderLayout.NORTH);
        add(createMainContent(), BorderLayout.CENTER);
        add(createFooter(), BorderLayout.SOUTH);

        styleTable();
    }

    private JPanel createHeader() {

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(32, 75, 135));
        header.setBorder(new EmptyBorder(22, 28, 22, 28));

        JLabel title = new JLabel("Student Registration System");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("SansSerif", Font.BOLD, 25));

        JLabel subtitle = new JLabel("Register and manage student details");
        subtitle.setForeground(new Color(220, 232, 248));
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 13));

        JPanel text = new JPanel(new GridLayout(2, 1, 0, 5));
        text.setOpaque(false);

        text.add(title);
        text.add(subtitle);

        header.add(text, BorderLayout.WEST);

        return header;
    }

    private JPanel createMainContent() {

        JPanel main = new JPanel(new BorderLayout(18, 0));
        main.setOpaque(false);
        main.setBorder(new EmptyBorder(0, 24, 0, 24));

        main.add(createFormPanel(), BorderLayout.WEST);
        main.add(createTablePanel(), BorderLayout.CENTER);

        return main;
    }

    private JPanel createFormPanel() {

        JPanel panel = cardPanel();
        panel.setPreferredSize(new Dimension(350, 0));
        panel.setLayout(new BorderLayout(0, 15));

        panel.add(sectionTitle("Student Details"), BorderLayout.NORTH);

        // Separate rows prevent labels from being covered.
        JPanel fields = new JPanel(new GridLayout(6, 1, 0, 9));
        fields.setOpaque(false);

        addField(fields, "Full Name", nameField);
        addField(fields, "Roll Number", rollField);
        addField(fields, "Gender", genderBox);
        addField(fields, "Course", courseBox);
        addField(fields, "Email Address", emailField);
        addField(fields, "Phone Number", phoneField);

        panel.add(fields, BorderLayout.CENTER);

        JPanel buttons = new JPanel(new GridLayout(1, 2, 10, 0));
        buttons.setOpaque(false);

        JButton registerButton = new JButton("Register Student");
        registerButton.setBackground(new Color(35, 105, 190));
        registerButton.setForeground(Color.WHITE);
        registerButton.setFocusPainted(false);
        registerButton.addActionListener(e -> registerStudent());

        JButton clearButton = new JButton("Clear Form");
        clearButton.setFocusPainted(false);
        clearButton.addActionListener(e -> clearForm());

        buttons.add(registerButton);
        buttons.add(clearButton);

        panel.add(buttons, BorderLayout.SOUTH);

        return panel;
    }

    private void addField(JPanel panel, String label, JComponent field) {

        JPanel row = new JPanel(new BorderLayout(0, 5));
        row.setOpaque(false);

        JLabel l = new JLabel(label);
        l.setFont(new Font("SansSerif", Font.BOLD, 12));
        l.setForeground(new Color(65, 75, 90));

        row.add(l, BorderLayout.NORTH);

        field.setFont(new Font("SansSerif", Font.PLAIN, 13));
        field.setPreferredSize(new Dimension(200, 36));

        if (field instanceof JTextField) {
            ((JTextField) field).setBorder(
                    BorderFactory.createCompoundBorder(
                            BorderFactory.createLineBorder(new Color(205, 213, 224)),
                            new EmptyBorder(5, 9, 5, 9)
                    )
            );
        }

        row.add(field, BorderLayout.CENTER);
        panel.add(row);
    }

    private JPanel createTablePanel() {

        JPanel panel = cardPanel();
        panel.setLayout(new BorderLayout(0, 14));

        JPanel top = new JPanel(new BorderLayout());
        top.setOpaque(false);

        top.add(sectionTitle("Registered Students"), BorderLayout.WEST);

        JLabel count = new JLabel("Student records");
        count.setForeground(new Color(115, 125, 140));
        count.setFont(new Font("SansSerif", Font.PLAIN, 12));

        top.add(count, BorderLayout.EAST);
        panel.add(top, BorderLayout.NORTH);

        JScrollPane scroll = new JScrollPane(studentTable);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(225, 230, 237)));

        panel.add(scroll, BorderLayout.CENTER);

        JButton deleteButton = new JButton("Delete Selected Student");
        deleteButton.setFocusPainted(false);
        deleteButton.addActionListener(e -> deleteSelectedStudent());

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        bottom.setOpaque(false);
        bottom.add(deleteButton);

        panel.add(bottom, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel cardPanel() {

        JPanel p = new JPanel();
        p.setBackground(Color.WHITE);

        p.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(230, 234, 240)),
                        new EmptyBorder(20, 20, 20, 20)
                )
        );

        return p;
    }

    private JLabel sectionTitle(String value) {

        JLabel l = new JLabel(value);
        l.setFont(new Font("SansSerif", Font.BOLD, 17));
        l.setForeground(new Color(35, 48, 66));

        return l;
    }

    private JPanel createFooter() {

        JPanel p = new JPanel(new FlowLayout(FlowLayout.CENTER));
        p.setOpaque(false);

        JLabel l = new JLabel(
                "Java Swing GUI Activity  |  Student Registration System"
        );

        l.setForeground(new Color(125, 135, 150));
        l.setFont(new Font("SansSerif", Font.PLAIN, 11));

        p.add(l);

        return p;
    }

    private void styleTable() {

        studentTable.setRowHeight(30);
        studentTable.setFont(new Font("SansSerif", Font.PLAIN, 12));

        studentTable.getTableHeader().setFont(
                new Font("SansSerif", Font.BOLD, 12)
        );

        studentTable.getTableHeader().setBackground(
                new Color(239, 243, 248)
        );

        studentTable.setSelectionBackground(
                new Color(216, 232, 250)
        );

        studentTable.setGridColor(new Color(235, 238, 243));
        studentTable.setFillsViewportHeight(true);
    }

    private void registerStudent() {

        String name = nameField.getText().trim();
        String roll = rollField.getText().trim();
        String gender = (String) genderBox.getSelectedItem();
        String course = (String) courseBox.getSelectedItem();
        String email = emailField.getText().trim();
        String phone = phoneField.getText().trim();

        if (name.isEmpty() || roll.isEmpty() ||
                email.isEmpty() || phone.isEmpty() ||
                genderBox.getSelectedIndex() == 0 ||
                courseBox.getSelectedIndex() == 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please fill in all fields.",
                    "Missing Details",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid email address.",
                    "Invalid Email",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        if (!phone.matches("[0-9]{10}")) {

            JOptionPane.showMessageDialog(
                    this,
                    "Phone number must contain exactly 10 digits.",
                    "Invalid Phone Number",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        if (registeredRollNumbers.contains(roll)) {

            JOptionPane.showMessageDialog(
                    this,
                    "This roll number is already registered.",
                    "Duplicate Roll Number",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        tableModel.addRow(
                new Object[]{roll, name, gender, course, email, phone}
        );

        registeredRollNumbers.add(roll);

        clearForm();

        JOptionPane.showMessageDialog(
                this,
                "Student registered successfully!",
                "Success",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void clearForm() {

        nameField.setText("");
        rollField.setText("");
        emailField.setText("");
        phoneField.setText("");

        genderBox.setSelectedIndex(0);
        courseBox.setSelectedIndex(0);

        nameField.requestFocus();
    }

    private void deleteSelectedStudent() {

        int selected = studentTable.getSelectedRow();

        if (selected < 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a student to delete.",
                    "No Selection",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        registeredRollNumbers.remove(
                tableModel.getValueAt(selected, 0).toString()
        );

        tableModel.removeRow(selected);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new StudentRegistrationSystem().setVisible(true);
        });
    }
}
