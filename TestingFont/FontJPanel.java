/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TestingFont;

import java.awt.Font;
import java.awt.Color;
import java.awt.Graphics;
import javax.swing.JPanel;

/**
 *
 * @author Bhargav Pokharel
 */
public class FontJPanel extends JPanel {
    
    //display Strings in different fonts and colors
    public void paintComponent(Graphics g)
    {
        super.paintComponent(g);
        g.setFont(new Font("Serif", Font.BOLD, 12));
        g.drawString("Serif 12 point bold.",20,30);
        
        
        g.setFont(new Font("Monospaced", Font.ITALIC,24));
        g.drawString("Monospaced 24 point italic",20,50);
        
        g.setColor(Color.BLUE);
        g.setFont(new Font("Nirmala UI", Font.BOLD, 16));
        g.drawString("नेपालीमा परीक्षण", 20, 100);
        
       g.setFont(new Font("SansSerif",Font.PLAIN,14));
       g.drawString("SansSerif 14 point plain.",20,70);
      
       g.setColor(Color.RED);
       g.drawString("point bold italic.",20,90);
    }
}

        
      
