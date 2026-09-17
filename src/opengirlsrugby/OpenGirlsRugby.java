/* 2020/09/02 Open girls rugby
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.

age > 16
genstr.equalalsIgnorecase ("f")
joining word and &&
(age > 16) && (genstr.equalalsIgnorecase ("f"))






 */
package opengirlsrugby;
import javax.swing.*;
/**
 *
 * @author Contributor
 */
public class OpenGirlsRugby {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       String agestr = ""; 
       String genstr = "";
       int age = 0;
       agestr = JOptionPane.showInputDialog("please enter the age");
       age = Integer.parseInt(agestr);
       genstr = JOptionPane.showInputDialog("enter gender F/M");
        
        if((age > 16) && (genstr.equalsIgnoreCase("f")))
        {
            System.out.println("Yes you are allowed to play.");
        }else{
         System.out.println("No you are not allowed to play.");
        }
        
        
        
        
        
        
    }
    
}
