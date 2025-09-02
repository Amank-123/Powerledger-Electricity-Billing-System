package electricity.billing.system;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Login extends JFrame implements ActionListener {
    Choice loginChoice;
    JTextField userInput;
    JPasswordField passwordInput;
    JButton loginBtn, cancelBtn;
    JLabel signUpLabel;

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == loginBtn) {
            String susername = userInput.getText();
            String spassword = new String(passwordInput.getPassword()); // ✅ Secure way to get password bescause by string literal method if two person paswords are same than there is only one object remain mean two person uses the same string
            String suser = loginChoice.getSelectedItem();

            try {
                Database c = new Database(); // Ensure your Database class exists
                String query = "SELECT * FROM Signup WHERE username = '" + susername + "' AND password = '" + spassword + "' AND usertype = '" + suser + "'";
                ResultSet resultSet = c.statement.executeQuery(query);

                if (resultSet.next()) {//.next() method checks if the next row exist
                    String meter=resultSet.getString("meter_no");
                    setVisible(false);
                    new Main_class(suser,meter); // Redirect after successful login

                } else {
                    JOptionPane.showMessageDialog(null, "Invalid login");
                }
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error connecting to database");
            }
        } else if (e.getSource() == cancelBtn) {
            setVisible(false);
            dispose();
        }
    }

    Login() {
        setTitle("PowerLedger-Login");
        setLayout(null);
        getContentPane().setBackground(new Color(180, 220, 240));

        ImageIcon icon = new ImageIcon(ClassLoader.getSystemResource("icon/logo10.png"));
        setIconImage(icon.getImage());

        JLabel titleLabel = new JLabel("PowerLedger Login Portal", SwingConstants.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 20));
        titleLabel.setBounds(40, 10, 320, 40);
        add(titleLabel);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBounds(40, 70, 320, 370);
        panel.setBorder(new LineBorder(Color.LIGHT_GRAY, 1, true));
        panel.setBackground(new Color(205, 235, 253, 237));
        add(panel);

        JLabel loginAsLabel = new JLabel("Login As:");
        loginAsLabel.setBounds(40, 30, 100, 25);
        loginAsLabel.setFont(new Font("Arial", Font.BOLD, 12));
        panel.add(loginAsLabel);

        loginChoice = new Choice();
        loginChoice.setBounds(140, 30, 150, 25);
        loginChoice.add("Administrator");
        loginChoice.add("Customer");
        panel.add(loginChoice);

        JLabel userNameLabel = new JLabel("Username:");
        userNameLabel.setBounds(40, 80, 100, 25);
        userNameLabel.setFont(new Font("Arial", Font.BOLD, 12));
        panel.add(userNameLabel);

        userInput = new JTextField();
        userInput.setBorder(new LineBorder(Color.GRAY, 1, true));
        userInput.setBounds(40, 100, 250, 30);
        panel.add(userInput);

        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(40, 150, 100, 25);
        passwordLabel.setFont(new Font("Arial", Font.BOLD, 12));
        panel.add(passwordLabel);

        passwordInput = new JPasswordField();
        passwordInput.setBorder(new LineBorder(Color.GRAY, 1, true));
        passwordInput.setBounds(40, 170, 250, 30);
        panel.add(passwordInput);

        loginBtn = new JButton("Login");
        loginBtn.setBounds(40, 230, 250, 35);
        loginBtn.setBackground(new Color(100, 149, 237));
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setBorder(new LineBorder(Color.BLUE, 1, true));
        loginBtn.setFocusPainted(false);
        panel.add(loginBtn);

        cancelBtn = new JButton("Cancel");
        cancelBtn.setBounds(40, 280, 250, 35);
        cancelBtn.setBorder(new LineBorder(Color.LIGHT_GRAY, 1, true));
        cancelBtn.setBackground(Color.WHITE);
        panel.add(cancelBtn);

        signUpLabel = new JLabel("<html>Don't have an account? <u>Sign Up!</u></html>");
        signUpLabel.setBounds(80, 330, 200, 25);
        signUpLabel.setForeground(Color.BLUE);
        signUpLabel.setFont(new Font("Arial", Font.BOLD, 12));
        signUpLabel.setCursor(new Cursor(Cursor.HAND_CURSOR));
        signUpLabel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                dispose();
                new SignUp();
            }
        });
        panel.add(signUpLabel);

        loginBtn.addActionListener(this);
        cancelBtn.addActionListener(this);

        setSize(420, 520);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setVisible(true);
    }

    public static void main(String[] args) {
        new Login();
    }
}
