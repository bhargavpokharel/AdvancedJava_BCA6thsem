/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DrawingColors;

import java.awt.Graphics;
import java.awt.Color;
import javax.swing.JPanel;

/**
 *
 * @author Bhargav Pokharel
 */
public class ColorJPanel extends JPanel {
    //draw rectanlges and strings in different colorrs
    public void paintComponent(Graphics g)
    {
        super.paintComponent(g);
        this.setBackground(Color.WHITE);
        
        //set new drawing color using integers
        g.setColor(new Color(255,0,0));
        g.fillRect(15,25,100,20);
        g.drawString("Current RGB:" + g.getColor(), 130, 40 );
        //set new drawing color using floats
        g.setColor(new Color(0.50f,0.75f,0.0f));
        g.fillRect(15,50,100,20);
        g.drawString("Current RGB: "+g.getColor(),130,65);
        //set new drawing color using static color objects
        g.setColor(Color.BLUE);
        g.fillRect(15,75,100,20);
        g.drawString("Current RGB:" + g.getColor(), 130,90);
        
        //display individual RGB values
        g.fillRect(15,100,100,20);
        Color currentColor = g.getColor();
        g.drawString("RGB values:" + currentColor.getRed()+" " + currentColor.getGreen()+"," + currentColor.getBlue(),130,115);
    }
}

        
        
        
        
  
        
        
             
  
