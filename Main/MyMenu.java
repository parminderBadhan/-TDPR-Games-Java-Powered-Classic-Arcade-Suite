/* Name: Randeep Klar
 * Teacher: Mr.Bains
 * Course: ICS4U0
 * Date: January 25th, 2023
 * Description: Grade 12 Final Project - Snake Game
 */
import java.awt.*;
import java.awt.event.*;
import javax.swing.event.*;
import javax.swing.*;


public class MyMenu extends JFrame implements MenuListener {



  // Declares the components outside of the constructor
  JMenuBar menuBar;
  JMenu playMenu;
  JMenu helpMenu;
  JMenu quitMenu;
  ImageIcon playIcon;
  ImageIcon helpIcon;
  ImageIcon exitIcon;
 
 
  // creating the frame to show for the user
  MyMenu(){
 //   this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    this.setSize(1000,1000);
    this.getContentPane().setBackground(Color.black);
    this.setLayout(new FlowLayout());
   
// creates a name to place on a button
    menuBar= new JMenuBar();
    menuBar.setBackground(Color.GRAY);
    playMenu = new JMenu("Play");
    helpMenu = new JMenu("Help");
    quitMenu= new JMenu("Quit");
   
    // Giving the action listener and sets it onto the frame
    playMenu.addMenuListener(this);
    helpMenu.addMenuListener(this);
    quitMenu.addMenuListener(this);
   
   
    // creatting the menu bar for the user to click on and continue
    menuBar.add(playMenu);
    menuBar.add(helpMenu);
    menuBar.add(quitMenu);
    this.setJMenuBar(menuBar);


          // ALlows for image in help icon
Icon imgIcon = new ImageIcon(this.getClass().getResource("welcome.gif"));
JLabel label = new JLabel(imgIcon);
label.setBounds(668, 43, 46, 14); // set the image layout for the picture
this.getContentPane().add(label);
    this.setVisible(true);
   
   

   
   
  }
// method to for menuselected if one of the buttons is clicked
   @Override
   public void menuSelected(MenuEvent e) {
   
     // if play is selected
     if (e.getSource() == playMenu) {
   
    this.setVisible(false);
    GameFrame frame = new GameFrame();   // the game shows up
   
   
   
  } // Closes if
     // exits the game if quit is selected
      if (e.getSource() == quitMenu) {

   
  new gameScreen();
  this.toFront();     // allows for the frame to come ot the front when done using the menu
  this.requestFocus();                // lets the user to input the keys inorder to controll the game


  
   
  } // Closes if
     // Shows a meassage to the user if they press help and type hi into the the textfield
      if (e.getSource() == helpMenu) {
   
         
this.setVisible(false);
   JPanel panel = new JPanel();   // creates a panel for the textfield
final JTextField textField = new JTextField(20);    // sets size of the text field  
final JTextArea textArea = new JTextArea(2,20);   // sets size of the text field
panel.add(textField);  // enables the user to type a small amount of text.
panel.add(textArea);
this.getContentPane().add(panel);    // adds to the panel
textField.addActionListener(new ActionListener() {     // listens to what the user chose to do
    @Override public void actionPerformed(ActionEvent e) {
        String text = textField.getText();   // creates a string variable for text
        if (text.equals("hi")) {
            textArea.setText("Hey! To Use this program, use the arrow keys in which show the direction the snake is going to travel \n in located on the keyboard, when wanting to play, press play on the menu and when wanting to exit press exit. \n If you want to play again just press play on the menu again which will show once you lose the snake");
        }
    }
});

this.setVisible(true);  // allows for the user to see
       
  } // Closes if
     
     
 
     
   }
   
   // this method is not used but is need for the code to run
   @Override
   public void menuDeselected(MenuEvent e) {
 
     

   
  }
   // this method is not used but is need for the code to run
   @Override
   public void menuCanceled(MenuEvent e) {
   
   
   
   }
   
   
}   // Closes Class