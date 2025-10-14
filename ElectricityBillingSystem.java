/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package electricitybillingsystem;

/**
 *
 * @author naymaaminnishy
 */

import javax.swing.*;
import java.awt.*;
import java.awt.Font;
import java.awt.event.*;


public class ElectricityBillingSystem {
    JFrame fm = new JFrame("Billing System");
    Cursor cr = new Cursor(Cursor.HAND_CURSOR);
    JLabel lb = new JLabel("Welcome To Billing System");
    Font ft = new Font("Trebuchet MS", Font.BOLD, 20);
    JButton b1 = new JButton("USER");
    JButton b2 = new JButton("ADMIN");
    Color clr = new Color(3, 3, 3);
    Color clr1 = new Color(244, 244, 244);

    public ElectricityBillingSystem() {
        ImageIcon img = new ImageIcon("/Users/naymaaminnishy/NetBeansProjects/ElectricityBillingSystem/Back_Welcome.jpg");
        JLabel back = new JLabel("", img, JLabel.CENTER);
        back.setBounds(0, 0, 800, 500);

        lb.setBounds(262, 100, 450, 50);
        lb.setFont(ft);
        lb.setForeground(clr);
        lb.setOpaque(true);
        lb.setBackground(clr1);

        b1.setBounds(430, 300, 100, 50);
        b2.setBounds(250, 300, 100, 50);
        b1.setCursor(cr);
        b2.setCursor(cr);

        back.add(lb);
        back.add(b1);
        back.add(b2);

        fm.add(back);
        fm.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        fm.setSize(800, 500);
        fm.setLayout(null);
        fm.setVisible(true);
        fm.setLocationRelativeTo(null);

        b1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new UserPanel();
                fm.setVisible(false);
            }
        });

        b2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new AdminLogin();
                fm.setVisible(false);
            }
        });
    }

    public static void main(String[] args) {
        new ElectricityBillingSystem();
    }
}