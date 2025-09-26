package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import Auth.UserAuth;

public class LoginFrame extends JFrame {
    private final JTextField userField = new JTextField(18);
    private final JPasswordField passField = new JPasswordField(18);
    private final JButton loginBtn = new JButton("LOGIN");
    private final JButton exitBtn = new JButton("CANCEL");
    private final UserAuth auth;

    public LoginFrame() {
        this(new UserAuth());
    }

    public LoginFrame(UserAuth auth) {
        super("Login");
        this.auth = auth;
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 200);
        setLocationRelativeTo(null);

        JPanel bg = new JPanel(new BorderLayout(0, 10));
        bg.setBackground(new Color(225, 235, 255));

        JPanel card = new JPanel();
        card.setBackground(new Color(240, 245, 255));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(180, 200, 225), 2),
                BorderFactory.createEmptyBorder(16, 20, 16, 20)
        ));
        card.setLayout(new BorderLayout(0, 12));

        JLabel title = new JLabel("Please sign in");
        title.setFont(title.getFont().deriveFont(Font.BOLD, 18f));
        JPanel north = new JPanel(new FlowLayout(FlowLayout.LEFT));
        north.setOpaque(false);
        north.add(title);
        card.add(north, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridLayout(2, 2, 10, 10));
        form.setOpaque(false);
        form.add(new JLabel("Username:"));
        form.add(userField);
        form.add(new JLabel("Password:"));
        form.add(passField);
        card.add(form, BorderLayout.CENTER);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.CENTER, 16, 0));
        actions.setOpaque(false);
        actions.add(loginBtn);
        actions.add(exitBtn);
        card.add(actions, BorderLayout.SOUTH);

        bg.add(card, BorderLayout.CENTER);
        setContentPane(bg);

        loginBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                tryLogin();
            }
        });
        exitBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
        passField.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                tryLogin();
            }
        });
    }

    private void tryLogin() {
        String u = userField.getText().trim();
        String p = new String(passField.getPassword()).trim();
        if (u.length() == 0 || p.length() == 0) {
            JOptionPane.showMessageDialog(this, "Enter username and password.");
            return;
        }
        if (auth.login(u, p)) {
            JOptionPane.showMessageDialog(this, "Welcome, " + u + "!");
            new MainFrame().setVisible(true);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Login failed. Try again.");
            passField.setText("");
            passField.requestFocus();
        }
    }
}
