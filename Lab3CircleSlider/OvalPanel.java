/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Lab3CircleSlider;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Dimension;
import javax.swing.JPanel;

/**
 *
 * @author Bhargav Pokharel
 */
public class OvalPanel extends JPanel {
    
    private int diameter = 10; //default diamter of 10
    
    //draw an oval of the specified diameter
    public void paintComponent(Graphics g)
    {
        super.paintComponent(g);
        g.setColor(Color.red);
        g.fillOval(10,10,diameter,diameter);
    }
    
    //validate and set diameter, then repaint
    public void setDiameter(int newDiameter)
    {
        //if diameter invalid, default to 10
        diameter = (newDiameter >=0? newDiameter:10);
        repaint();
        
    }
    
    public Dimension getPreferredSize()
    {
        return new Dimension(200,200);
    }
    
    //used by layout manager to determine minium size
    public Dimension getMinimumSize()
    {
        return getPreferredSize();
        
    } //end method get minium size
    
} //end class OvalPanel
