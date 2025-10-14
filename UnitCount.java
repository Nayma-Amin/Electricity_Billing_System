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
import javax.swing.JTextField;

public class UnitCount extends JFrame implements ActionListener {

    JLabel lb, lb2;
    JTextField txf;
    JButton bt;


    UnitCount() {
        setTitle("UNIT COUNT");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        lb = new JLabel("HOW MANY UNITS: ");
        lb.setFont(new Font("Raleway", Font.BOLD, 22));


        lb2 = new JLabel("Unit:");
        lb2.setFont(new Font("Raleway", Font.BOLD, 20));

       
        txf = new JTextField();
        txf.setFont(new Font("Raleway", Font.BOLD, 14));

       
        bt = new JButton("Next");
        bt.setFont(new Font("Raleway", Font.BOLD, 14));
        bt.setBackground(Color.BLACK);
        bt.setForeground(Color.WHITE);

       

        setLayout(null);
        
        lb.setBounds(290, 80, 600, 30);
        add(lb);

        
        lb2.setBounds(100, 440, 200, 30);
        add(lb2);

        txf.setBounds(300, 440, 400, 30);
        add(txf);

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

       
        String unit = txf.getText();
        
        try {

            
                BufferedWriter wr = new BufferedWriter(new FileWriter("/Users/naymaaminnishy/NetBeansProjects/ElectricityBillingSystem/User.txt", true));
                wr.write( " " + unit + "\n");
                wr.close();
                new UserPanel();
                setVisible(false);
         

        } catch (IOException e) {
            e.printStackTrace();
        }

    }
    public static void main(String[] args) {
        new UserSignUp();
    }

}
