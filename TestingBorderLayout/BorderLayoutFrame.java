/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TestingBorderLayout;

import java.awt.BorderLayout;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JFrame;
import javax.swing.JButton;



/**
 *
 * @author Bhargav Pokharel
 */
public class BorderLayoutFrame extends JFrame implements ActionListener {
    
    private JButton[] buttons; //array of buttons
    private static final String[] names = {"Hide North", "Hide South", "Hide East", "Hide West", "Hide Center"};
    private BorderLayout layout; //borderlayout object
    //set up GUI and event handling
    public BorderLayoutFrame()
    {
        super("BorderLayout Demo");
    layout = new BorderLayout(5,5); // 5 pixel gaps
    setLayout(layout); //set frame layout
    buttons = new JButton[names.length]; //set size of array
    
    //create JButtons and register listeners for them
    for(int count=0; count<names.length; count++)
    {
        buttons[count]= new JButton(names[count]);
        buttons[count].addActionListener(this);
    }
    
    add(buttons[0], BorderLayout.NORTH);
    add(buttons[1], BorderLayout.SOUTH);
    add(buttons[2], BorderLayout.EAST);
    add(buttons[3], BorderLayout.WEST);
    add(buttons[4], BorderLayout.CENTER);

    } //end BorderLayoutFrame constructor
    
    //handle button events
    public void actionPerformed(ActionEvent event)
    {
        //check event source and layout content pane correspondingly
        for(JButton button: buttons)
        {
            if(event.getSource()==button)
                button.setVisible(false); //hide button cliced
            else
                button.setVisible(true);//show other buttons
        }
        //end for
        layout.layoutContainer(getContentPane()); //layout content pane
    }
                
    }


    
    
          
