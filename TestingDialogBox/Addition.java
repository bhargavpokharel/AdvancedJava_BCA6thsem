/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package TestingDialogBox;
import javax.swing.JOptionPane;
import javax.swing.JDialog;


/**
 *
 * @author Bhargav Pokharel
 */
public class Addition {

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        String firstNumber= JOptionPane.showInputDialog("Enter first integer");  
        String secondNumber = JOptionPane.showInputDialog("Enter second integer");
        
        //convert string inputs to int values for use in a calculation
        int number1 = Integer.parseInt(firstNumber);
        int number2 = Integer.parseInt(secondNumber);
        int sum = number1 + number2; //add numbers
        
        //dispaly result in a JOptionPane message dialog
        JOptionPane.showMessageDialog(null, "The sum is"+ sum,"Sum of Two Integers", JOptionPane.PLAIN_MESSAGE); // Here the first null parameter makes it appear in the center
        
//        //create a custom JOptionPane
//        JOptionPane optionPane = new JOptionPane("The sum is"+sum,JOptionPane.PLAIN_MESSAGE);
//        
//        //create a dialog from the option pane
//           JDialog dialog  = optionPane.createDialog("Sum of two integers:");
//                   
//         //Set custom location (x,y)
//         dialog.setLocation(1200,0); //change values to where you want it
//         dialog.setVisible(true);
//         
//        
//          dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
//          dialog.setModal(true);
//          System.exit(0);
        
       
        
    }
}

/*
 * This program demonstrates the use of classes, objects, and static methods in Java.
 *
 * It imports the Swing classes JOptionPane and JDialog to create GUI dialogs.
 * The program uses the static method JOptionPane.showInputDialog(...) to get two integer inputs
 * from the user without creating an object.
 *
 * It converts the inputs to integers, calculates their sum, and then creates a custom
 * JOptionPane object to display the result in a JDialog. Using null in showMessageDialog
 * would center the dialog on the screen, but here we use dialog.setLocation(x, y)
 * to place it at a custom position (1200, 0).
 *
 * The dialog is made modal and set to dispose when closed. Finally, System.exit(0) 
 * ensures the program terminates properly after the dialog is dismissed.
 */
