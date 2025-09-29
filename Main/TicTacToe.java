/*
Name: Trishul Sharma
Teacher: Mr. Bains
Course: ICS4U0
Date: January 25th, 2023
Description: Create a TicTacToe java program using GUI
*/

import java.awt.*;  //importing java.awt
import java.awt.event.*;  // for listening to buttons
import javax.swing.*;  //importing java.swing

import javax.sound.sampled.AudioSystem;  //for sound effects
import javax.sound.sampled.Clip;  //for sound effects
import java.io.File;  //package that contains file io

public class TicTacToe extends JFrame implements ActionListener  //TicTacToe class, extending JFrame in order to use JFrame, and implements ActionListener to get inputs  
{  //opens class
  
  JFrame frame = new JFrame();  //making frame
  
  JPanel buttonPanel = new JPanel();  //making the button panel
  JButton[] button = new JButton[9];  //making 9 buttons in an array
  
  JPanel titlePanel = new JPanel();  //making the title panel
  JLabel titleText = new JLabel();  //making the title text label
  
  JPanel scorePanel = new JPanel();  //making the score panel 
  JLabel xWins = new JLabel();  //making the x wins label
  JLabel oWins = new JLabel();  //making the o wins label
  JLabel xScore = new JLabel();  //making the x score label
  JLabel oScore = new JLabel();  //making the o score label
  JButton reset = new JButton();  //making the reset button
  JButton exit = new JButton();  //making the exit button
  
  boolean player1Turn = true;  //making it X's turn first 
  
  int xWinCounter = 0;  //setting x win counter to 0
  int oWinCounter = 0;  //setting o win counter to 0
  
  File sound = new File("TicTacToeSound.wav");  //making a path to the sound file 
  
  public TicTacToe()  //TicTacToe public method 
  
  {  //opening TicTacToe public
    
    frame.setLayout(new BorderLayout());  //creating a custom layout for the frame
    
    titleText.setFont(new Font("Comic Sans", Font.BOLD, 30));  //setting the titleText font 
    titleText.setHorizontalAlignment(JLabel.CENTER);  //setting the titleText alignment
    titleText.setOpaque(true);  //allowing the background to be a different colour
    titleText.setBackground(new Color(25, 25, 25));  //setting the titleText background colour
    titleText.setForeground(Color.YELLOW);  //making the titleText font yellow
    titleText.setText("Tic-Tac-Toe");  //setting the titleText text 
    
    titlePanel.setLayout(new BorderLayout());  //creating a custom layout for the titlePanel
    
    frame.add(buttonPanel);  //adding the buttonPanel to the frame
    
    for (int i = 0; i < 9; i++) {  //for loop that runs 9 times
      button[i] = new JButton("");  //setting each button to blank 
      buttonPanel.add(button[i]);  //adding each button to panel
      button[i].setBackground(new Color(25, 25, 25));  //setting each buttons background colour
      button[i].setFont(new Font("Comic Sans", Font.BOLD, 45));  //setting each buttons font
      button[i].addActionListener(this);  //creating an action listener for each button
    }  //closing loop
    
    frame.add(titlePanel, BorderLayout.NORTH);  //adding the titlePanel to the north of the frame
    titlePanel.add(titleText);  //adding the titleText to the titlePanel
    
    xWins.setFont(new Font("Comic Sans", Font.BOLD, 20));  //setting the xWins font 
    xWins.setHorizontalAlignment(JLabel.CENTER);  //setting the xWins alignment
    xWins.setOpaque(true);  //allowing the background to be a different colour
    xWins.setBackground(new Color(25, 25, 25));  //setting the xWins background colour
    xWins.setForeground(Color.WHITE);  //making the xWins font white
    xWins.setText("X Wins");  //setting the xWins text
    
    oWins.setFont(new Font("Comic Sans", Font.BOLD, 20));  //setting the oWins font
    oWins.setHorizontalAlignment(JLabel.CENTER);  //setting the oWins alignment
    oWins.setOpaque(true);  //allowing the background to be a different colour
    oWins.setBackground(new Color(25, 25, 25));  //setting the oWins background colour
    oWins.setForeground(Color.WHITE);  //making the oWins font white
    oWins.setText("O Wins");  //setting the oWins text
    
    xScore.setFont(new Font("Comic Sans", Font.BOLD, 20));  //setting the xScore font
    xScore.setHorizontalAlignment(JLabel.CENTER);  //setting the xScore alignment
    xScore.setOpaque(true);  //allowing the background to be a different colour
    xScore.setBackground(new Color(25, 25, 25));  //setting the xScore background colour
    xScore.setForeground(Color.WHITE);  //making the xScore font white
    xScore.setText("0");  //setting the xScore text
    
    oScore.setFont(new Font("Comic Sans", Font.BOLD, 20));  //setting the oScore font
    oScore.setHorizontalAlignment(JLabel.CENTER);  //setting the oScore alignment
    oScore.setOpaque(true);  //allowing the background to be a different colour
    oScore.setBackground(new Color(25, 25, 25));  //setting the oScore background colour
    oScore.setForeground(Color.WHITE);  //making the oScore font white
    oScore.setText("0");  //setting the oScore text
    
    reset = new JButton("Reset");  //making the reset button text
    reset.setFont(new Font("Comic Sans", Font.BOLD, 20));  //making the reset button font
    reset.setBackground(new Color(25, 25, 25));  //making the reset button background colour
    reset.setForeground(Color.YELLOW);  //making the reset button font colour 
    reset.addActionListener(this);  //creating an action listener for the reset button 
    
    exit = new JButton("Exit");  //making the exit button 
    exit.setFont(new Font("Comic Sans", Font.BOLD, 20));  //making the exit button font
    exit.setBackground(new Color(25, 25, 25));  //making the exit button background colour
    exit.setForeground(Color.YELLOW);  //making the exit button font colour
    exit.addActionListener(this);  //creating an action listener for the exit button 
    
    scorePanel.add(xWins);  //adding xWins to the scorePanel
    scorePanel.add(xScore);  //adding xScore to the scorePanel
    scorePanel.add(oWins);  //adding oWins to the scorePanel
    scorePanel.add(oScore);  //adding oScore to the scorePanel
    scorePanel.add(reset);  //adding reset to the scorePanel
    scorePanel.add(exit);  //adding exit to the scorePanel
    
    frame.add(scorePanel, BorderLayout.EAST);  //adding the scorePanel to the east of the frame
    
    buttonPanel.setLayout(new GridLayout(3,3));  //making the buttonPanel layout 3 by 3
    scorePanel.setLayout(new GridLayout(3, 2));  //making the scorePanel layout 3 by 2
    frame.setSize(700, 700);  //setting the frame size
    frame.setLocation(500, 100);  //setting the frame location
    frame.setVisible(true);  //making the frame visible
    
  }  //closing the TicTacToe public 
  
  public void actionPerformed (ActionEvent e)  //when a button gets pressed 
  {  //opens actionPerformed 
    
    for (int i = 0; i < 9; i++) {  //for loop that runs 9 times
      
      if (e.getSource() == button[i]) {  //checks to see which button was clicked 
        
        if (player1Turn == true) {  //if it is player 1's turn run this 
          
          if (button[i].getText() == "") {  //checks to see if the button is open
            button[i].setForeground(Color.RED);  //sets the button font to red
            button[i].setText("X");  //sets the button to X
            PlaySound(sound);  //plays sound method
            player1Turn = false;  //sets player1Turn to false
            titleText.setForeground(Color.BLUE);  //sets the titleText to blue
            titleText.setText("O Turn");  //changes the titleText
            winCondition();  //checks winCondition 
          }  //closes if statement
          
        }  //closes if statement 
        
        else if (player1Turn == false) {  //if it is player 2's turn run this 
          
          if (button[i].getText() == "") {  //checks to see if the button is open
            button[i].setForeground(Color.BLUE);  //sets the button font to blue
            button[i].setText("O");  //sets the button to O
            PlaySound(sound);  //plays sound method
            player1Turn = true;  //sets player1Turn to true
            titleText.setForeground(Color.RED);  //sets the titleText to red
            titleText.setText("X Turn");  //changes the titleText
            winCondition();  //checks winCondition 
          }  //closes if statement 
          
        }  //closes if statement 
            
      }  //closes if statement 
      
      
      if (e.getSource() == reset) {  //if reset button is pressed 
    
        button[i].setEnabled(true);  //enable all the buttons 
        button[i].setText("");  //set all the buttons to blank 
        button[i].setBackground(new Color(25, 25, 25));  //setting each buttons background colour
        
        if (player1Turn == true) {  //if it is X's turn
          titleText.setText("X Turn");  //change the titleText to X turn
          titleText.setForeground(Color.RED);  //set titleText font to red
        }  //closes if statement
        
        else if (player1Turn == false) {  //if it is O's turn
          titleText.setText("O Turn");  //change the titleText to O turn
          titleText.setForeground(Color.BLUE);  //set titleText font to red
        }  //closes else if
         
      }  //closes if statement
      
    }  //closes loop
    
    if (e.getSource() == exit) {  //if exit is pressed
      
      new gameScreen();
      this.toFront();     // allows for the frame to come ot the front when done using the menu
      this.requestFocus();                // lets the user to input the keys inorder to controll the game
      
    }  //closes the if statement
    
    
    //Draw
    if (button[0].getText() != "" && button[1].getText() != "" && button[2].getText() != "" && button[3].getText() != "" && button[4].getText() != "" && button[5].getText() != "" && button[6].getText() != "" && button[7].getText() != "" && button[8].getText() != "") {  //if all buttons are pressed
      
      if (titleText.getText() != "X Winner!" && titleText.getText() != "O Winner!") {  //if the title text is not X winner and O winner
        
        for (int p = 0; p < 9; p++) {  //for loop that runs 9 times
          button[p].setBackground(Color.GRAY);  //setting each button background colour to gray 
          button[p].setEnabled(false);  //disabling all the buttons 
        }  //closing for loop
        
        titleText.setForeground(Color.YELLOW);  //setting the titleText font to yellow
        titleText.setText("Draw");  //setting the titleText to Draw
        
      }  //closes if statement
    }  //closes if statement
       
  }  //closes actionPerformed
  
  public void PlaySound(File Sound) {  //sound method 
    try {  //open try 
              Clip clip = AudioSystem.getClip();  //creating clip object  
              clip.open(AudioSystem.getAudioInputStream(sound));  //running the sound through the audio system package
              clip.start();  //playing the sound
            }  //closes try
    catch(Exception e) {}  //catches the possible error 
  }  //closes the sound method 
     
    //win condition
    public void winCondition() {  //opens winCondition 
      
    //X win conditions   
    if (button[0].getText() == "X" && button[1].getText() == "X" && button[2].getText() == "X")
    {
      xWinner(0, 1, 2);  //passing parameters for winning spots 
    }
    
    if (button[3].getText() == "X" && button[4].getText() == "X" && button[5].getText() == "X")
    {
      xWinner(3, 4, 5);  //passing parameters for winning spots
    }
    
    if (button[6].getText() == "X" && button[7].getText() == "X" && button[8].getText() == "X")
    {
      xWinner(6, 7, 8);  //passing parameters for winning spots
    }
    
    if (button[0].getText() == "X" && button[3].getText() == "X" && button[6].getText() == "X")
    {
      xWinner(0, 3, 6);  //passing parameters for winning spots
    }
    
    if (button[1].getText() == "X" && button[4].getText() == "X" && button[7].getText() == "X")
    {
      xWinner(1, 4, 7);  //passing parameters for winning spots
    }
    
    if (button[2].getText() == "X" && button[5].getText() == "X" && button[8].getText() == "X")
    {
      xWinner(2, 5, 8);  //passing parameters for winning spots
    }
    
    if (button[0].getText() == "X" && button[4].getText() == "X" && button[8].getText() == "X")
    {
      xWinner(0, 4, 8);  //passing parameters for winning spots
    }
    
    if (button[2].getText() == "X" && button[4].getText() == "X" && button[6].getText() == "X")
    {
      xWinner(2, 4, 6);  //passing parameters for winning spots
    }
    
          
    //O win condition 
    if (button[0].getText() == "O" && button[1].getText() == "O" && button[2].getText() == "O")
    {
      oWinner(0, 1, 2);  //passing parameters for winning spots
    }
    
    if (button[3].getText() == "O" && button[4].getText() == "O" && button[5].getText() == "O")
    {
      oWinner(3, 4, 5);  //passing parameters for winning spots
    }
    
    if (button[6].getText() == "O" && button[7].getText() == "O" && button[8].getText() == "O")
    {
      oWinner(6, 7, 8);  //passing parameters for winning spots
    }
    
    if (button[0].getText() == "O" && button[3].getText() == "O" && button[6].getText() == "O")
    {
      oWinner(0, 3, 6);  //passing parameters for winning spots
    }
    
    if (button[1].getText() == "O" && button[4].getText() == "O" && button[7].getText() == "O")
    {
      oWinner(1, 4, 7);  //passing parameters for winning spots
    }
    
    if (button[2].getText() == "O" && button[5].getText() == "O" && button[8].getText() == "O")
    {
      oWinner(2, 5, 8);  //passing parameters for winning spots
    }
    
    if (button[0].getText() == "O" && button[4].getText() == "O" && button[8].getText() == "O")
    {
      oWinner(0, 4, 8);  //passing parameters for winning spots
    }
    
    if (button[2].getText() == "O" && button[4].getText() == "O" && button[6].getText() == "O")
    {
      oWinner(2, 4, 6);  //passing parameters for winning spots
    }

    }  //closes winCondition 
    
    public void xWinner (int a, int b, int c) {  //opens xWinner method and passes parameters 
      
      button[a].setBackground(Color.GREEN);  //changes first winning spot background colour to green
      button[b].setBackground(Color.GREEN);  //changes second winning spot background colour to green
      button[c].setBackground(Color.GREEN);  //changes three winning spot background colour to green
      
      for (int i = 0; i < 9; i++) {  //for loop that runs 9 times
        button[i].setEnabled(false);  //disables all the buttons 
      }  //closes the for loop 
      
      titleText.setForeground(Color.RED);  //changes the titleText font colour to red
      titleText.setText("X Winner!");  //changes the titleText to X Winner!
      
      xWinCounter++;  //adds 1 to the xWinCounter
      xScore.setText(Integer.toString(xWinCounter));  //changes the xScore text to the xWinCounter
    }  //closes xWinner method 
    
    public void oWinner (int a, int b, int c) {  //opens oWinner method and passes parameters 
      
      button[a].setBackground(Color.GREEN);  //changes first winning spot background colour to green
      button[b].setBackground(Color.GREEN);  //changes second winning spot background colour to green
      button[c].setBackground(Color.GREEN);  //changes three winning spot background colour to green
      
      for (int i = 0; i < 9; i++) {  //for loop that runs 9 times
        button[i].setEnabled(false);  //disables all the buttons 
      }  //closes the for loop
      
      titleText.setForeground(Color.BLUE);  //changes the titleText font colour to blue
      titleText.setText("O Winner!");  //changes the titleText to O Winner!
      
      oWinCounter++;  //adds 1 to the oWinCounter
      oScore.setText(Integer.toString(oWinCounter));  //changes the oScore text to the oWinCounter
    }  //closes oWinner method 
    
}  //closes TicTacToe class
