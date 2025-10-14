/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package electricitybillingsystem;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class Admin extends JFrame implements ActionListener {

    JLabel lb = new JLabel("WELCOME TO ADMIN PANEL");
    JButton bt = new JButton("Show Details");
    JButton bt1 = new JButton("EXIT");

    Admin() {

        setTitle("Admin Interface");

        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        lb.setFont(new Font("Osward", Font.BOLD, 20));
        lb.setBounds(204, 40, 440, 40);
        add(lb);

        bt.setBackground(Color.WHITE);
        bt.setForeground(Color.BLACK);

        bt1.setBackground(Color.WHITE);
        bt1.setForeground(Color.BLACK);

        bt.setFont(new Font("Arial", Font.BOLD, 20));
        bt.setBounds(140, 204, 204, 40);
        add(bt);

        bt1.setFont(new Font("Arial", Font.BOLD, 20));
        bt1.setBounds(420, 204, 104, 40);
        add(bt1);

        bt.addActionListener(this);
        bt1.addActionListener(this);

        getContentPane().setBackground(Color.WHITE);

        setSize(823, 467);
        setLocationRelativeTo(null);
        setVisible(true);

    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == bt) {
            setVisible(false);
            new AllDetails();
        } else if (ae.getSource() == bt1) {
            setVisible(false);
            new ElectricityBillingSystem();
        }

    }
}
