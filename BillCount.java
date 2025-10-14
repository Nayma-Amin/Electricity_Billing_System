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
import java.io.File;
import java.util.Scanner;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class BillCount extends JFrame implements ActionListener {

    JButton bt;
    JLabel lb;
    String pw, un;
    BillCount(String un, String pw) {
        this.pw = pw;
        this.un = un;
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
   

        lb = new JLabel();
        lb.setOpaque(true);
        lb.setBackground(Color.WHITE);
        lb.setForeground(Color.BLACK);
        lb.setFont(new Font("System", Font.BOLD, 16));

        bt = new JButton("EXIT");
        
        setLayout(null);

        lb.setBounds(210, 150, 235, 35);
        add(lb);

        bt.setBounds(210, 233, 150, 35);
        add(bt);
        String user, pass,address,cardn, unit = "", bill1 = "";
        int bill = 0;
        try {
            File FL3 = new File("/Users/naymaaminnishy/NetBeansProjects/ElectricityBillingSystem/User.txt");
            Scanner input = new Scanner(FL3);
            while (input.hasNext()) {
                user = input.next();
                pass = input.next();
                address = input.next();
                cardn = input.next();
                unit = input.next();
                if (un.equals(user) && pw.equals(pass)) {

                   bill = Integer.parseInt(unit)*5;
                   bill1 = String.valueOf(bill);
                
                }
            }
            input.close();

        } catch (Exception e) {
        }

        lb.setText("Your Bill is TK " + bill1);
      
        bt.addActionListener(this);

        setSize(660, 460);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
       System.exit(0);
       
    }
    

}
