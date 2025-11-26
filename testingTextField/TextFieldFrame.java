/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package testingTextField;

import java.awt.FlowLayout;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JFrame;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JOptionPane;



/**
 *
 * @author Bhargav Pokharel
 */
public class TextFieldFrame extends JFrame {
    
    private JTextField textField1; //text field with set size
    private JTextField textField2; //text field constructed with text
    private JTextField textField3; //text field with text and size
    private JPasswordField passwordField;  // password field with text
    
    //TextFieldFrame constructor adds JTextFields to JFrame
    public TextFieldFrame()
    {
        super("Testing JTextField and JPasswordField");
        setLayout(new FlowLayout()); //set frame layout
        
        //construct textfield with 10 characters
        textField1 = new JTextField(10);
        add(textField1); //add textField2 to Jframe
        
        textField2 = new JTextField(10);
        add(textField2); //add textField2 to Jframe
        
        //construct textfield with default text and 21 characters
        textField3 = new JTextField("Uneditable text field",21);
        textField3.setEditable(false); //disable editing
        add(textField3); // add textField3 to JFrame
        
        //construct passwordfield with default text
        passwordField = new JPasswordField("Hidden text");
        add(passwordField); //add passwordField to JfFrame
        
        //register event handlers
        TextFieldHandler handler = new TextFieldHandler();
        textField1.addActionListener(handler);
        textField2.addActionListener(handler);
        textField3.addActionListener(handler);
        passwordField.addActionListener(handler);
        
    } //end TextFieldFrame constructor
    
    //private inner class for event handling
    private class TextFieldHandler implements ActionListener
    {
        //process text field events
        public void actionPerformed(ActionEvent event)
        {
            
            String string = ""; //declare string to display
            
            //user pressed Enter in JTextField textField1
            if(event.getSource()==textField1)
                string=String.format("textField1: %s", event.getActionCommand());
            
            //user pressed Enter in JTextField textField2
            else if(event.getSource()==textField2)
                string = String.format("textField2: %s",event.getActionCommand());
            
            else if(event.getSource()==textField3)
                string = String.format("textField3: %s",event.getActionCommand());
            
            //user pressed enter in JTextField passwordField
            else if(event.getSource()== passwordField)
                string=String.format("passwordField:%s", event.getActionCommand());
            
            //display JTextFieldcontent
            JOptionPane.showMessageDialog(null, string);
            
        } //end method actionPerfomred
    }//end private inner class TextFieldHandler
} // end class TextFieldFrame
            
                  
              
                     
            
           
            
            
            
    