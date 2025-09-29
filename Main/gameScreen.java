/*
Name: Trishul Sharma
Teacher: Mr. Bains
Course: ICS4U0
Date: January 25th, 2023
Description: Create a game screen that can be used to access other game programs in java 
*/

import java.awt.*;  //importing java.awt
import java.awt.event.*;  // for listening to buttons
import javax.swing.*;  //importing java.swing

public class gameScreen extends JFrame implements ActionListener { //TicTacToe class, extending JFrame in order to use JFrame, and implements ActionListener to get inputs 
  
  JFrame frame = new JFrame();  //making frame
  
  JPanel buttonPanel = new JPanel();  //making the button panel
  JButton buttonTicTacToe = new JButton(); //making the TicTacToe button
  JButton buttonSnake = new JButton();  //making the Snake button
  JButton buttonRoulette = new JButton();  //making the Roulette button
  JButton buttonFlappy = new JButton();  //making the Flappy Bird button
  
  JPanel titlePanel = new JPanel();  //making the title panel
  JLabel titleText = new JLabel();  //making the title text
  
  public gameScreen() {  //opening public gameScreen 
    
    frame.setLayout(new BorderLayout());  //creating a custom layout for frame
    
    titleText.setFont(new Font("Comic Sans", Font.BOLD, 30));  //setting the titleText font 
    titleText.setHorizontalAlignment(JLabel.CENTER);  //setting the titleText alignment
    titleText.setOpaque(true);  //allowing the background to be a different colour
    titleText.setBackground(new Color(25, 25, 25));  //setting the titleText background colour
    titleText.setForeground(Color.YELLOW);  //making the titleText font yellow
    titleText.setText("TDPR Games");  //setting the titleText text 
    
    titlePanel.setLayout(new BorderLayout());  //creating a custom layout for titlePanel
    titlePanel.add(titleText);  //adding the titleText to the titlePanel
    
    frame.add(titlePanel, BorderLayout.NORTH);  //adding the titlePanel to the north of the frame
    
    frame.add(buttonPanel);  //adding the buttonPanel to the frame
    
    buttonTicTacToe = new JButton("Tic-Tac-Toe");  //creating the Tic-Tac-Toe button
    buttonPanel.add(buttonTicTacToe);  //adding the button to panel
    buttonTicTacToe.setBackground(new Color(25, 25, 25));  //setting the buttons background colour
    buttonTicTacToe.setForeground(Color.WHITE);  //setting the colour of the text to white 
    buttonTicTacToe.setFont(new Font("Comic Sans", Font.BOLD, 30));  //setting the buttons font
    buttonTicTacToe.addActionListener(this);  //creating an action listener for the button
    
    buttonSnake = new JButton("Snake Game");  //creating the Snake Game Button
    buttonPanel.add(buttonSnake);  //adding the button to panel
    buttonSnake.setBackground(new Color(25, 25, 25));  //setting the buttons background colour
    buttonSnake.setForeground(Color.WHITE);  //setting the colour of the text to white 
    buttonSnake.setFont(new Font("Comic Sans", Font.BOLD, 30));  //setting the buttons font
    buttonSnake.addActionListener(this);  //creating an action listener for the button
    
    buttonRoulette = new JButton("Roulette");  //Creating the Roulette button
    buttonPanel.add(buttonRoulette);  //adding the button to panel
    buttonRoulette.setBackground(new Color(25, 25, 25));  //setting the buttons background colour
    buttonRoulette.setForeground(Color.WHITE);  //setting the colour of the text to white 
    buttonRoulette.setFont(new Font("Comic Sans", Font.BOLD, 30));  //setting the buttons font
    buttonRoulette.addActionListener(this);  //creating an action listener for the button
    
    buttonFlappy = new JButton("Flappy Bird");  //creating the Flappy Bird button 
    buttonPanel.add(buttonFlappy);  //adding the button to panel
    buttonFlappy.setBackground(new Color(25, 25, 25));  //setting the buttons background colour
    buttonFlappy.setForeground(Color.WHITE);  //setting the colour of the text to white 
    buttonFlappy.setFont(new Font("Comic Sans", Font.BOLD, 30));  //setting the buttons font
    buttonFlappy.addActionListener(this);  //creating an action listener for the button
    
    buttonPanel.setLayout(new GridLayout(2,2));  //making the buttonPanel layout 3 by 3
    frame.setSize(700, 700);  //setting the frame size
    frame.setLocation(500, 100);  //setting the frame location
    frame.setVisible(true);  //making the frame visible
    
  }  //closing public gameScreen
  
  public void actionPerformed (ActionEvent e)  //when a button gets pressed 
  {  //opens actionPerformed
    
    if (e.getSource() == buttonTicTacToe) {  //if buttonTicTacToe gets pressed
      new TicTacToe();  //run the TicTacToe program
    }  //closes if statement
    
    if (e.getSource() == buttonSnake) {  //if buttonSnake gets pressed
      new Snake();
    }  //closes if statement
    
    if (e.getSource() == buttonRoulette) {  //if buttonRoulette gets pressed
      new RouletteGUI();  //run the Roulette program
    }  //closes if statement
    
    if (e.getSource() == buttonFlappy) {  //if buttonFlappy gets pressed
      new FlappyFrame();  //run the flappy bird program
    }  //closes if statement
    
  }  //closes actionPerformed


  public static void main (String[]args) {  //opens main
    
    new gameScreen();  //runs TicTacToe game
    
  }  //closes main
}  //closes class
