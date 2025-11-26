/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TestingFont;
import javax.swing.JFrame;
/**
 *
 * @author Bhargav Pokharel
 */
public class FontTest {
    
    public static void main(String[] args){
    JFrame frame = new JFrame("Using fonts");
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    FontJPanel fontJPanel = new FontJPanel();
    frame.add(fontJPanel);
    frame.setSize(420,150);
    frame.setVisible(true);
    
    
}
}
