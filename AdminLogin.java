/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package electricitybillingsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.util.Scanner;

public class AdminLogin implements ActionListener {

    JFrame fm = new JFrame("Admin Login Panel");
    Color clr = new Color(252, 251, 251);
    Color clr1 = new Color(192, 192, 192);
    JTextField txt = new JTextField();
    JPasswordField pass = new JPasswordField();
    JLabel lb = new JLabel();
    JLabel lb1 = new JLabel();
    JLabel lb2 = new JLabel();
    JButton bt = new JButton();
    Cursor cr = new Cursor(Cursor.HAND_CURSOR);
    Font ft = new Font("Trebuchet MS", Font.BOLD, 30);
    Font ft1 = new Font("Trebuchet MS", Font.BOLD, 15);
    Container ct = fm.getContentPane();

    public AdminLogin() {

        fm.setVisible(true);
        fm.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        fm.setBounds(441, 130, 430, 363);
        fm.setTitle("Admin Login Panel");
        fm.setResizable(false);
        fm.setLocationRelativeTo(null);

        ct.setBackground(clr1);
        ct.setLayout(null);

        txt.setBounds(190, 122, 150, 40);
        txt.setFont(ft1);
        txt.setForeground(Color.BLACK);

        pass.setBounds(190, 178, 160, 40);
        pass.setFont(ft1);
        pass.setEchoChar('*');
        pass.setForeground(Color.BLACK);

        lb.setBounds(30, 35, 350, 50);
        lb.setText("Admin Login ");
        lb.setFont(ft);
        lb.setForeground(Color.BLACK);
        lb.setHorizontalAlignment(SwingConstants.CENTER);

        lb1.setBounds(44, 140, 122, 24);
        lb1.setText("Admin Username:");
        lb1.setForeground(Color.BLACK);
        lb1.setFont(ft1);
        lb1.setHorizontalAlignment(SwingConstants.RIGHT);

        lb2.setBounds(44, 192, 122, 24);
        lb2.setText("Password:");
        lb2.setForeground(Color.BLACK);
        lb2.setFont(ft1);
        lb2.setHorizontalAlignment(SwingConstants.RIGHT);

        bt.setBounds(166, 260, 100, 28);
        bt.setText("Log In");
        bt.setBackground(clr1);
        bt.setForeground(Color.BLACK);
        bt.setCursor(cr);
        bt.addActionListener(this);

        ct.add(lb);
        ct.add(lb1);
        ct.add(lb2);
        ct.add(bt);
        ct.add(txt);
        ct.add(pass);
    }

    public void actionPerformed(ActionEvent evt) {
        try {
            String user, password;
            user = txt.getText();
            password = pass.getText();
            File FI = new File("/Users/naymaaminnishy/NetBeansProjects/ElectricityBillingSystem/Admin.txt");
            Scanner input = new Scanner(FI);
            String USER = input.next();
            String PASS = input.next();
            if (user.equals(USER) && password.equals(PASS)) {
                JOptionPane.showMessageDialog(null, "Welcome");
                new Admin();
                fm.setVisible(false);
            } else {
                JOptionPane.showMessageDialog(null, "Wrong Input\nTry again", "Wrong Input", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
