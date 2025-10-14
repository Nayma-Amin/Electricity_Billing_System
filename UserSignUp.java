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
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JRadioButton;

import javax.swing.JTextField;

public class UserSignUp extends JFrame implements ActionListener {

    JLabel lb, lb1, lb2, lb3, lb4, lb5;
    JTextField tf, tf1, tf2, tf3;
    JRadioButton rb1, rb2, rb3, rb4, rb5;
    JButton bt;

    UserSignUp() {
        setTitle("SIGN UP");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        lb1 = new JLabel("Personal Details");
        lb1.setFont(new Font("Raleway", Font.BOLD, 22));

        lb2 = new JLabel("Name:");
        lb2.setFont(new Font("Raleway", Font.BOLD, 20));

        lb3 = new JLabel("Address:");
        lb3.setFont(new Font("Raleway", Font.BOLD, 20));

        lb4 = new JLabel("Card Number:");
        lb4.setFont(new Font("Raleway", Font.BOLD, 20));

        lb5 = new JLabel("Password:");
        lb5.setFont(new Font("Raleway", Font.BOLD, 20));

        tf = new JTextField();
        tf.setFont(new Font("Raleway", Font.BOLD, 14));

        tf1 = new JTextField();
        tf1.setFont(new Font("Raleway", Font.BOLD, 14));

        tf2 = new JTextField();
        tf2.setFont(new Font("Raleway", Font.BOLD, 14));

        tf3 = new JTextField();
        tf3.setFont(new Font("Raleway", Font.BOLD, 14));

        bt = new JButton("Next");
        bt.setFont(new Font("Raleway", Font.BOLD, 14));
        bt.setBackground(Color.BLACK);
        bt.setForeground(Color.WHITE);

        setLayout(null);

        lb1.setBounds(290, 80, 600, 30);
        add(lb1);

        lb2.setBounds(100, 140, 100, 30);
        add(lb2);

        tf.setBounds(300, 140, 400, 30);
        add(tf);

        lb3.setBounds(100, 240, 200, 30);
        add(lb3);

        tf1.setBounds(300, 240, 400, 30);
        add(tf1);

        lb4.setBounds(100, 340, 200, 30);
        add(lb4);

        tf2.setBounds(300, 340, 400, 30);
        add(tf2);

        lb5.setBounds(100, 490, 200, 30);
        add(lb5);

        tf3.setBounds(300, 490, 400, 30);
        add(tf3);

        bt.setBounds(620, 660, 80, 30);
        add(bt);

        bt.addActionListener(this);

        getContentPane().setBackground(Color.WHITE);

        setSize(850, 800);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {

        String name = tf.getText();
        String address = tf1.getText();
        String cardn = tf2.getText();
        String pass = tf3.getText();

        try {

            BufferedWriter wr = new BufferedWriter(new FileWriter("/Users/naymaaminnishy/NetBeansProjects/ElectricityBillingSystem/User.txt", true));
            wr.write(name + " " + pass + " " + address + " " + cardn);
            wr.close();
            new UnitCount();
            setVisible(false);

        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    public static void main(String[] args) {
        new UserSignUp();
    }

}
