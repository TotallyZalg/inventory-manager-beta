package minithesis;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.io.*;

public class OpenWindow {

    String companyName = "STI";

    JFrame window = new JFrame("Inventory Manager");
    JLabel welcome = new JLabel("<html>You're trying to access: <br>" 
        + companyName + "'s Inventory Manager"
        + "<br><br> Enter login credentials:</html>");

    JTextField inputCredentialsU = new JTextField();
    JPasswordField inputCredentialsPASS = new JPasswordField();
    JButton loginBtn = new JButton("Login");

    ImageIcon rawBG = new ImageIcon(getClass().getResource("/minithesis/stibg.png"));
    Image scaledImg = rawBG.getImage().getScaledInstance(520, 520, Image.SCALE_SMOOTH);
    ImageIcon wWinBG = new ImageIcon(scaledImg);
    JLabel bgView = new JLabel(wWinBG);

    String fileUsername;
    String filePassword;

    public OpenWindow() {

        loadCredentials();

        welcome.setBounds(150, 0, 500, 150);
        welcome.setFont(new Font(null, Font.PLAIN, 20));

        inputCredentialsU.setBounds(110, 150, 300, 40);
        inputCredentialsPASS.setBounds(110, 200, 300, 40);

        loginBtn.setBounds(110, 260, 300, 40);

        bgView.setBounds(0, 0, 520, 520);
        window.setContentPane(bgView);
        bgView.setLayout(null);

        window.add(welcome);
        window.add(inputCredentialsU);
        window.add(inputCredentialsPASS);
        window.add(loginBtn);

        loginBtn.addActionListener(e -> checkCredentials());

        window.setSize(520, 520);
        window.setLayout(null);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setLocationRelativeTo(null);
        window.setVisible(true);
    }

    private void loadCredentials() {
        try {
            InputStream is = getClass().getResourceAsStream("/minithesis/credentials.txt");
            BufferedReader reader = new BufferedReader(new InputStreamReader(is));

            fileUsername = reader.readLine().trim();
            filePassword = reader.readLine().trim();

            reader.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Cannot load credentials.txt");
            e.printStackTrace();
        }
    }

    private void checkCredentials() {
        String user = inputCredentialsU.getText().trim();
        String pass = new String(inputCredentialsPASS.getPassword()).trim();

        if (user.equals(fileUsername) && pass.equals(filePassword)) {

            window.dispose(); // close login window
            new InventoryPage(); // open next page

        } else {
            JOptionPane.showMessageDialog(null, "Incorrect login credentials.");
        }
    }

}
