/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TestingGridLayout;

/**
 *
 * @author Bhargav Pokharel
 */

import java.awt.GridLayout;
import java.awt.Container;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JFrame;
import javax.swing.JButton;

public class GridLayoutFrame extends JFrame implements ActionListener {
    
     
    private JButton[] buttons; //array of buttons
    private static final String names[] = {"one","two","three","four","five","six"};
    private boolean toggle = true; //toggle between two layouts
    private Container container; //frame conttainer
    private GridLayout gridLayout1; //first gridlayout
    private GridLayout gridLayout2; //second gridlayout
    
    //no-argument constructor
    public GridLayoutFrame()
    {
        super("GridLayout Demo");
        gridLayout1 = new GridLayout(2,3,5,5);
        gridLayout2 = new GridLayout(3,2);
        container = getContentPane();
        setLayout(gridLayout1);
        buttons = new JButton[names.length]; //create array of JButtons
        
        for(int count=0; count<names.length; count++)
        {
            buttons[count] = new JButton(names[count]);
            buttons[count].addActionListener(this); //register listener
            add(buttons[count]);
            
        }
    
}
    
    //handle button evvents by toggling between layouts
    public void actionPerformed(ActionEvent event)
    {
        if(toggle)
        container.setLayout(gridLayout2); //set layout to second
        else 
        container.setLayout(gridLayout1); //set layout to first
        toggle = !toggle;
        container.validate();
        
    }
    
}
