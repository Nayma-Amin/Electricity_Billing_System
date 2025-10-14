package electricitybillingsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.util.Scanner;

public class UserPanel implements ActionListener {

    JFrame fm = new JFrame("User Login Panel");
    Color clr = new Color(252, 251, 251);
    Color clr2 = new Color(192, 192, 192);
    JTextField txf = new JTextField();
    JPasswordField pass = new JPasswordField();
    JLabel lb = new JLabel();
    JLabel lb1 = new JLabel();
    JLabel lbl2 = new JLabel();
    JButton bt = new JButton();
    JButton bt2 = new JButton();
    Cursor cr = new Cursor(Cursor.HAND_CURSOR);
    Font ft = new Font("Trebuchet MS", Font.BOLD, 30);
    Font ft2 = new Font("Trebuchet MS", Font.BOLD, 13);
    Container con = fm.getContentPane();

    public UserPanel() {
        fm.setVisible(true);
        fm.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        fm.setBounds(430, 120, 425, 375);
        fm.setTitle(" User Login Panel");
        fm.setResizable(false);
        fm.setLocationRelativeTo(null);
        fm.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        con.setBackground(clr);
        con.setLayout(null);

        txf.setBounds(192, 127, 160, 30);
        txf.setFont(ft2);
        txf.setForeground(Color.BLACK);

        pass.setBounds(192, 188, 160, 30);
        pass.setFont(ft2);
        pass.setEchoChar('*');
        pass.setForeground(Color.BLACK);

        lb.setBounds(30, 32, 350, 50);
        lb.setText("User Login");
        lb.setFont(ft);
        lb.setForeground(Color.BLACK);
        lb.setHorizontalAlignment(SwingConstants.CENTER);

        lb1.setBounds(43, 130, 110, 25);
        lb1.setText("Username:");
        lb1.setForeground(Color.BLACK);
        lb1.setFont(ft2);
        lb1.setHorizontalAlignment(SwingConstants.RIGHT);
        
        lbl2.setBounds(43, 192, 110, 25);
        lbl2.setText("Password:");
        lbl2.setForeground(Color.BLACK);
        lbl2.setFont(ft2);
        lbl2.setHorizontalAlignment(SwingConstants.RIGHT);

        bt.setBounds(230, 270, 100, 28);
        bt.setText("Log In");
        bt.setBackground(clr2);
        bt.setForeground(Color.BLACK);
        bt.setCursor(cr);
        bt.addActionListener(this);

        bt2.setBounds(80, 270, 100, 28);
        bt2.setText("Signup");
        bt2.setBackground(clr2);
        bt2.setForeground(Color.BLACK);
        bt2.setCursor(cr);
        bt2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new UserSignUp();
                fm.setVisible(false);
            }
        });

        con.add(lb);
        con.add(lb1);
        con.add(lbl2);
        con.add(bt);
        con.add(bt2);
        con.add(txf);
        con.add(pass);
    }

    public void actionPerformed(ActionEvent evt) {
        try {
            String user, password;
            user = txf.getText();
            password = pass.getText();

            File FL = new File("/Users/naymaaminnishy/NetBeansProjects/ElectricityBillingSystem/User.txt");
            Scanner input = new Scanner(FL);
            int d = 0;
            while (input.hasNextLine()) {
                String US = input.next();
                String PASS = input.next();
                String ADDRESS = input.next();
                String CARDN = input.next();
                String UNIT = input.next();
                if (user.equals(US) && password.equals(PASS)) {

                    JOptionPane.showMessageDialog(null, "Welcome");
                    new BillCount(user,password);
                    fm.setVisible(false);
                    d++;
                    break;
                }
            }
             if (d == 0) {
                JOptionPane.showMessageDialog(null, "Wrong Input\nTry again", "Wrong Input", JOptionPane.ERROR_MESSAGE);
            }

            input.close();
        } catch (Exception e) {
            
               System.out.println(e.getMessage());
        }
    }
}
