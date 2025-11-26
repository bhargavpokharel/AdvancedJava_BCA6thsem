/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DrawingColors;
import javax.swing.JFrame;

/**
 *
 * @author Bhargav Pokharel
 */
public class ShowColors {
    
    public static void main(String[] args)
    {
        JFrame frame = new JFrame("Using colors");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ColorJPanel colorjpanel = new ColorJPanel();
        frame.setSize(400,180);
        frame.add(colorjpanel); 
        frame.setVisible(true);
        
        
                
    }
    
    
    
}
