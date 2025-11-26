/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DrawingShapes;

import java.awt.Color;
import javax.swing.JFrame;

/**
 *
 * @author Bhargav Pokharel
 */
public class LinesRectsOvals {
    
    public static void main(String[] args)
    {
        JFrame frame = new JFrame("Drawing lines, rectqangles and ovals");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        LinesRectsOvalsJPanel linesrectsovalsjpanel = new LinesRectsOvalsJPanel();
        linesrectsovalsjpanel.setBackground(Color.WHITE);
        frame.add(linesrectsovalsjpanel);
        frame.setSize(400,210);
        frame.setVisible(true);

        
        
    }
    
}
