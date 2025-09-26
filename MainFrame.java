package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import Repo.StudentRepository;
import Classes.Student;

public class MainFrame extends JFrame {
    private JTextField idField = new JTextField(8);
    private JTextField nameField = new JTextField(16);
    private JTextField programField = new JTextField(14);
    private JTextField cgpaField = new JTextField(8);

    private JButton insertBtn = new JButton("Insert");
    private JButton updateBtn = new JButton("Update");
    private JButton deleteBtn = new JButton("Delete");
    private JButton searchBtn = new JButton("Search");
    private JButton showAllBtn = new JButton("Show All");
    private JTextArea output = new JTextArea(12, 60);

    private StudentRepository repo = new StudentRepository();

    public MainFrame() {
        super("Student Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 520);
        setLocationRelativeTo(null);

        JPanel bg = new JPanel(new BorderLayout(0, 10));
        bg.setBackground(new Color(228, 239, 252));

        JPanel form = new JPanel(new GridLayout(2, 4, 8, 8));
        form.setBorder(BorderFactory.createTitledBorder("Please Enter the following Info"));
        form.add(new JLabel("ID:"));
        form.add(idField);
        form.add(new JLabel("Name:"));
        form.add(nameField);
        form.add(new JLabel("Program:"));
        form.add(programField);
        form.add(new JLabel("CGPA:"));
        form.add(cgpaField);

        JPanel btns = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 8));
        btns.add(insertBtn);
        btns.add(updateBtn);
        btns.add(deleteBtn);
        btns.add(searchBtn);
        btns.add(showAllBtn);

        output.setEditable(false);
        output.setBorder(BorderFactory.createTitledBorder("INFORMATION"));

        JPanel center = new JPanel();
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        center.setOpaque(false);
        form.setAlignmentX(Component.CENTER_ALIGNMENT);
        btns.setAlignmentX(Component.CENTER_ALIGNMENT);
        output.setAlignmentX(Component.CENTER_ALIGNMENT);
        center.add(form);
        center.add(btns);
        center.add(Box.createVerticalStrut(6));
        center.add(output);

        JPanel wrapper = new JPanel(new GridBagLayout());
        wrapper.setOpaque(false);
        wrapper.add(center);

        bg.add(wrapper, BorderLayout.CENTER);
        setContentPane(bg);

        insertBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) { insert(); }
        });
        updateBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) { update(); }
        });
        deleteBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) { delete(); }
        });
        searchBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) { search(); }
        });
        showAllBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) { showAll(); }
        });
    }

    private Integer readId() {
        try { return Integer.parseInt(idField.getText().trim()); }
        catch (Exception e) { return null; }
    }
    private Double readCgpa() {
        try { return Double.parseDouble(cgpaField.getText().trim()); }
        catch (Exception e) { return null; }
    }

    private void insert() {
        Integer id = readId();
        if (id == null) { msg("Enter valid ID."); return; }
        String name = nameField.getText().trim();
        String prog = programField.getText().trim();
        Double cg = readCgpa();
        if (name.isEmpty() || prog.isEmpty() || cg == null) { msg("Fill all fields (ID, Name, Program, CGPA)."); return; }
        boolean ok = repo.insert(new Student(id, name, prog, cg));
        msg(ok ? "Inserted." : "Insert failed.");
    }

    private void update() {
        Integer id = readId();
        if (id == null) { msg("Enter valid ID"); return; }
        Student old = repo.getById(id);
        if (old == null) { msg("Not found."); return; }
        String name = nameField.getText().trim().isEmpty() ? old.getName() : nameField.getText().trim();
        String prog = programField.getText().trim().isEmpty() ? old.getProgram() : programField.getText().trim();
        Double cg = cgpaField.getText().trim().isEmpty() ? old.getCgpa() : readCgpa();
        if (cg == null) { msg("Enter valid CGPA."); return; }
        boolean ok = repo.update(new Student(id, name, prog, cg));
        msg(ok ? "Updated." : "Update failed.");
    }

    private void delete() {
        Integer id = readId();
        if (id == null) { msg("Enter valid ID"); return; }
        boolean ok = repo.delete(id);
        msg(ok ? "Deleted." : "Not found.");
    }

    private void search() {
        Integer id = readId();
        if (id == null) { msg("Enter valid"); return; }
        Student s = repo.getById(id);
        if (s == null) msg("Not found.");
        else output.append(s.getId() + " | " + s.getName() + " | " + s.getProgram() + " | CGPA: " + s.getCgpa() + "\n");
    }

    private void showAll() {
        Student[] arr = repo.getAll();
        output.append(" All Students \n");
        if (arr.length == 0) { output.append("No students.\n"); return; }
        for (Student s : arr) {
            output.append(s.getId() + " | " + s.getName() + " | " + s.getProgram() + " | CGPA: " + s.getCgpa() + "\n");
        }
    }

    private void msg(String m) { JOptionPane.showMessageDialog(this, m); }
}
