/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package whileloops;
import javax.swing.JOptionPane;
/**
 *
 * @author RC_Student_lab
 */
public class Whileloops {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       int state = 0;
       int counter = 0;
       while(state == 0){//begin loop
          JOptionPane.showMessageDialog(null, "Loop number:"+ counter);
          counter++;
          
          int choice = Integer.parseInt(JOptionPane.showInputDialog("do you want to continue?\n 1 = no, 0 = yes"));
          switch(choice){
              case 0:
                  break;
              case 1:
                  JOptionPane.showMessageDialog(null, "User terminated the program");
              state = choice;
              break;
              default:
                  JOptionPane.showMessageDialog(null, "Wrong input");
          }//end of switch
           
       }//end of while loop
    }//end of main
    
}//end of class
