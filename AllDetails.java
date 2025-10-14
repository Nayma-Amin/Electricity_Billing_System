/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package electricitybillingsystem;


import java.awt.Container;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.Scanner;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTable;


/**
 *
 * @author DELL-PC
 */
public class AllDetails {
    JButton bt = new JButton("Show Details");
    JButton bt2 = new JButton("Back");
    JFrame fm = new JFrame("User Login Panel");
    Container c = fm.getContentPane();
    public AllDetails()
    {
        bt.setBounds(650, 510, 110, 40);


        bt2.setBounds(780, 510, 100, 40);
        bt2.addActionListener(new ActionListener()
        {
            @Override
            public void actionPerformed(ActionEvent e)
            {
                new Admin();
                fm.setVisible(false);
            }
        });



        bt.addActionListener(new ActionListener()
        {
            @Override
            public void actionPerformed(ActionEvent e)
            {
                try
                {
                    File FL2 = new File("/Users/naymaaminnishy/NetBeansProjects/ElectricityBillingSystem/User.txt");
                    Scanner input = new Scanner(new FileReader(FL2));
                    int row = 0;
                    int col = 0;
                    while (input.hasNextLine())
                    {
                        String line = input.nextLine();
                        row++;
                        col = line.split(" ").length;
                    }
                    input.close();
                    String[][] d = new String[row][col];
                    input = new Scanner(new FileReader(FL2));

                    for (int i = 0; i < row; i++)
                    {
                        for (int j = 0; j < col; j++)
                        {
                            d[i][j] = input.next();
                           

                        }
                        String column[] = {"USER NAME","PASSWORD", "ADDRESS", "CARD NUMNER", "UNIT"};
                        JTable T = new JTable(d, column);
                        JScrollPane JP = new JScrollPane(T);
                        JP.setBounds(0, 0, 950, 500);
                        fm.add(JP);
                    }
                }
                catch (FileNotFoundException ex)
                {
                    throw new RuntimeException(ex);
                }
            }
        });



        
        fm.add(bt2);
        fm.add(bt);
        fm.setSize(1000, 600);
        fm.setLayout(null);
        fm.setVisible(true);
        fm.setLocationRelativeTo(null);
    }

}


