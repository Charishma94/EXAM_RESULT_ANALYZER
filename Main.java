import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class Main extends JFrame {
    private final ExamResultAnalyzer analyzer = new ExamResultAnalyzer();
    private final JTextField rollInput = new JTextField();
    private final JTextField nameInput = new JTextField();
    private final JTextField marksInput = new JTextField();
    private final JTextField searchInput = new JTextField(9);
    private final JLabel countValue = new JLabel("0");
    private final JLabel highValue = new JLabel("—");
    private final JLabel lowValue = new JLabel("—");
    private final JLabel averageValue = new JLabel("—");
    private final JLabel status = new JLabel("Ready — add student records to begin.");
    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"Rank", "Roll Number", "Student Name", "Marks"}, 0) {
        public boolean isCellEditable(int row, int column) { return false; }
    };
    private final JTable table = new JTable(model);

    public Main() {
        setTitle("Exam Result Analyzer");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1050, 700);
        setMinimumSize(new Dimension(900, 620));
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(245, 247, 251));

        JPanel root = new JPanel(new BorderLayout(18, 18));
        root.setBackground(new Color(245, 247, 251));
        root.setBorder(new EmptyBorder(24, 26, 18, 26));
        setContentPane(root);
        root.add(header(), BorderLayout.NORTH);
        root.add(mainContent(), BorderLayout.CENTER);
        root.add(footer(), BorderLayout.SOUTH);
        refreshTable(false);
    }

    private JPanel header() {
        JPanel p = transparent(new BorderLayout());
        JPanel text = transparent(new GridLayout(2, 1, 0, 4));
        JLabel title = new JLabel("Exam Result Analyzer");
        title.setFont(new Font("SansSerif", Font.BOLD, 28));
        title.setForeground(new Color(30, 41, 59));
        JLabel sub = new JLabel("Student performance dashboard  |  Statistics  |  Rank list");
        sub.setFont(new Font("SansSerif", Font.PLAIN, 14));
        sub.setForeground(new Color(100, 116, 139));
        text.add(title); text.add(sub); p.add(text, BorderLayout.WEST);
        return p;
    }

    private JPanel mainContent() {
        JPanel p = transparent(new BorderLayout(15, 15));
        JPanel top = transparent(new BorderLayout(15, 0));
        top.add(addStudentCard(), BorderLayout.WEST);
        top.add(statisticsCards(), BorderLayout.CENTER);
        p.add(top, BorderLayout.NORTH);
        p.add(tableCard(), BorderLayout.CENTER);
        return p;
    }

    private JPanel addStudentCard() {
        JPanel card = card();
        card.setPreferredSize(new Dimension(350, 220));
        card.setLayout(new BorderLayout(10, 12));
        card.add(sectionTitle("Add Student"), BorderLayout.NORTH);
        JPanel fields = transparent(new GridLayout(3, 2, 10, 12));
        fields.add(label("Roll number")); fields.add(rollInput);
        fields.add(label("Student name")); fields.add(nameInput);
        fields.add(label("Marks (0–100)")); fields.add(marksInput);
        styleField(rollInput); styleField(nameInput); styleField(marksInput);
        JButton add = button("Add Student", new Color(37, 99, 235), Color.WHITE);
        add.addActionListener(e -> addStudent());
        JPanel body = transparent(new BorderLayout(0, 13));
        body.add(fields, BorderLayout.CENTER); body.add(add, BorderLayout.SOUTH);
        card.add(body, BorderLayout.CENTER);
        return card;
    }

    private JPanel statisticsCards() {
        JPanel p = transparent(new GridLayout(2, 2, 12, 12));
        p.add(statCard("TOTAL STUDENTS", countValue, new Color(37, 99, 235)));
        p.add(statCard("HIGHEST MARK", highValue, new Color(5, 150, 105)));
        p.add(statCard("LOWEST MARK", lowValue, new Color(217, 119, 6)));
        p.add(statCard("CLASS AVERAGE", averageValue, new Color(124, 58, 237)));
        return p;
    }

    private JPanel statCard(String caption, JLabel value, Color accent) {
        JPanel p = card(); p.setLayout(new BorderLayout(5, 8));
        JLabel c = label(caption); c.setFont(new Font("SansSerif", Font.BOLD, 11));
        value.setFont(new Font("SansSerif", Font.BOLD, 26)); value.setForeground(accent);
        p.add(c, BorderLayout.NORTH); p.add(value, BorderLayout.CENTER);
        return p;
    }

    private JPanel tableCard() {
        JPanel p = card(); p.setLayout(new BorderLayout(10, 12));
        JPanel heading = transparent(new BorderLayout());
        heading.add(sectionTitle("Student Records & Rank List"), BorderLayout.WEST);
        JPanel search = transparent(new FlowLayout(FlowLayout.RIGHT, 6, 0));
        styleField(searchInput);
        JButton find = button("Search", new Color(226, 232, 240), new Color(51, 65, 85));
        find.addActionListener(e -> searchStudent());
        JButton show = button("Show All", new Color(226, 232, 240), new Color(51, 65, 85));
        show.addActionListener(e -> refreshTable(false));
        search.add(searchInput); search.add(find); search.add(show);
        heading.add(search, BorderLayout.EAST); p.add(heading, BorderLayout.NORTH);

        table.setRowHeight(30);
        table.setFont(new Font("SansSerif", Font.PLAIN, 13));
        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 12));
        table.getTableHeader().setBackground(new Color(239, 243, 249));
        table.setSelectionBackground(new Color(219, 234, 254));
        table.setGridColor(new Color(226, 232, 240));
        p.add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel actions = transparent(new FlowLayout(FlowLayout.LEFT, 8, 0));
        JButton rank = button("Generate Rank List", new Color(37, 99, 235), Color.WHITE);
        rank.addActionListener(e -> refreshTable(true));
        JButton delete = button("Delete Selected", new Color(220, 38, 38), Color.WHITE);
        delete.addActionListener(e -> deleteSelected());
        JButton stats = button("Refresh Statistics", new Color(226, 232, 240), new Color(51, 65, 85));
        stats.addActionListener(e -> refreshTable(false));
        actions.add(rank); actions.add(delete); actions.add(stats);
        p.add(actions, BorderLayout.SOUTH);
        return p;
    }

    private JPanel footer() {
        JPanel p = transparent(new BorderLayout());
        status.setFont(new Font("SansSerif", Font.PLAIN, 12));
        status.setForeground(new Color(100, 116, 139));
        JLabel tech = new JLabel("Java Swing  •  ArrayList  •  Linear Search  •  Bubble Sort");
        tech.setForeground(new Color(148, 163, 184));
        p.add(status, BorderLayout.WEST); p.add(tech, BorderLayout.EAST);
        return p;
    }

    private void addStudent() {
        try {
            int roll = Integer.parseInt(rollInput.getText().trim());
            String name = nameInput.getText().trim();
            double marks = Double.parseDouble(marksInput.getText().trim());
            if (roll <= 0) throw new IllegalArgumentException("Roll number must be positive.");
            if (name.isEmpty()) throw new IllegalArgumentException("Please enter the student's name.");
            if (marks < 0 || marks > 100) throw new IllegalArgumentException("Marks must be between 0 and 100.");
            if (!analyzer.addStudent(new Student(roll, name, marks))) {
                JOptionPane.showMessageDialog(this, "This roll number already exists.", "Duplicate Record", JOptionPane.WARNING_MESSAGE);
                return;
            }
            rollInput.setText(""); nameInput.setText(""); marksInput.setText("");
            refreshTable(false); status.setText("Successfully added " + name + ".");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter a valid roll number and numeric marks.", "Invalid Input", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Invalid Input", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void refreshTable(boolean ranked) {
        List<Student> records = ranked ? analyzer.getRankList() : analyzer.getStudents();
        model.setRowCount(0);
        for (int i = 0; i < records.size(); i++) {
            Student s = records.get(i);
            model.addRow(new Object[]{ranked ? i + 1 : "—", s.getRollNumber(), s.getName(), String.format("%.2f", s.getMarks())});
        }
        countValue.setText(String.valueOf(analyzer.count()));
        Student high = analyzer.highest(), low = analyzer.lowest();
        highValue.setText(high == null ? "—" : String.format("%.2f", high.getMarks()));
        lowValue.setText(low == null ? "—" : String.format("%.2f", low.getMarks()));
        averageValue.setText(analyzer.count() == 0 ? "—" : String.format("%.2f", analyzer.average()));
        if (ranked) status.setText("Rank list generated — highest marks first.");
    }

    private void searchStudent() {
        try {
            int roll = Integer.parseInt(searchInput.getText().trim());
            Student s = analyzer.findByRollNumber(roll);
            if (s == null) JOptionPane.showMessageDialog(this, "No student found with roll number " + roll);
            else JOptionPane.showMessageDialog(this, "Name: " + s.getName() + "\nRoll number: " + s.getRollNumber() + "\nMarks: " + s.getMarks(), "Student Found", JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter a valid roll number to search.", "Invalid Search", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void deleteSelected() {
        int row = table.getSelectedRow();
        if (row < 0) { JOptionPane.showMessageDialog(this, "Select a student row first."); return; }
        int roll = Integer.parseInt(model.getValueAt(row, 1).toString());
        analyzer.deleteStudent(roll); refreshTable(false);
        status.setText("Deleted record with roll number " + roll + ".");
    }

    private JPanel card() {
        JPanel p = new JPanel(); p.setBackground(Color.WHITE);
        p.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(226, 232, 240)), new EmptyBorder(15, 16, 15, 16)));
        return p;
    }
    private JPanel transparent(LayoutManager layout) { JPanel p = new JPanel(layout); p.setOpaque(false); return p; }
    private JLabel sectionTitle(String text) { JLabel l = new JLabel(text); l.setFont(new Font("SansSerif", Font.BOLD, 16)); l.setForeground(new Color(30, 41, 59)); return l; }
    private JLabel label(String text) { JLabel l = new JLabel(text); l.setFont(new Font("SansSerif", Font.PLAIN, 12)); l.setForeground(new Color(71, 85, 105)); return l; }
    private void styleField(JTextField f) { f.setFont(new Font("SansSerif", Font.PLAIN, 13)); f.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(203, 213, 225)), new EmptyBorder(6, 8, 6, 8))); }
    private JButton button(String text, Color bg, Color fg) {
        JButton b = new JButton(text); b.setFocusPainted(false); b.setBackground(bg); b.setForeground(fg);
        b.setFont(new Font("SansSerif", Font.BOLD, 12)); b.setBorder(new EmptyBorder(9, 13, 9, 13));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)); return b;
    }
    public static void main(String[] args) { SwingUtilities.invokeLater(() -> new Main().setVisible(true)); }
}
