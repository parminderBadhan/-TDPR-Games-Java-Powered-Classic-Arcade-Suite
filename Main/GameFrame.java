/* Name: Randeep Klar
 * Teacher: Mr.Bains
 * Course: ICS4U0
 * Date: January 25th, 2023
 * Description: Grade 12 Final Project - Snake Game
 */
import javax.swing.*;

public class GameFrame extends JFrame{
 
 
 // the frame is what allows for the user to play the game as it is what it runs on
  GameFrame(){
    JPanel p = new GamePanel();
    this.add(p);
    this.setTitle("Snake");
    this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    this.setResizable(false);
    this.pack();
    this.setVisible(true);
    this.setLocationRelativeTo(null);  // sets the frame in the middle of the screen
    this.toFront();     // allows for the frame to come ot the front when done using the menu
    this.requestFocus();                // lets the user to input the keys inorder to controll the game

 }
 
}