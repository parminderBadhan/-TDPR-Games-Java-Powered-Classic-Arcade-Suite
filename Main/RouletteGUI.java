/*
Name: Dilshaan Sandhu and Trishul Sharma
Teacher: Mr. Bains
Course: ICS4U0
Date: January 25th, 2023
Description: Create a roulette java program using GUI
*/

//**TRISHUL SECTION**

import java.awt.*;  //importing java.awt
import java.awt.event.*;  // for listening to buttons
import javax.swing.*;  //importing java.swing

import javax.sound.sampled.AudioSystem;  //for sound effects
import javax.sound.sampled.Clip;  //for sound effects
import java.io.File;  //package that contains file io

public class RouletteGUI extends JFrame implements ActionListener  //TicTacToe class, extending JFrame in order to use JFrame, and implements ActionListener to get inputs  
{  //opens class
 
  JFrame frame = new JFrame();  //making frame
 
  JPanel guessPanel = new JPanel();  //making the guess panel
  JLabel choiceLabel = new JLabel();  //making the choice label
  JLabel guessLabel = new JLabel();  //making the guess label
  JLabel betsLabel = new JLabel();  //making the bets label
  JTextField choice = new JTextField();  //making the choice textfield
  JTextField guess = new JTextField();  //making the guess textfield
  JTextField bets = new JTextField();  //making the bets textfield
  
  JPanel rollPanel = new JPanel();  //making the roll panel
  JButton rollButton = new JButton();  //making the roll button
  JButton reset = new JButton();  //making the reset button
  JButton exit = new JButton();  //making the exit button
 
  JPanel betWinningsPanel = new JPanel();  //making the bet winnings panel
  JLabel betWinnings = new JLabel();  //making the bet winnings label
  JLabel betWinningsText = new JLabel();  //making the bet winnings text
 
  JPanel titlePanel = new JPanel();  //making the title panel
  JLabel titleText = new JLabel();  //making the title text label
 
  JPanel boardPanel = new JPanel();  //making the board panel
  JLabel winnerLabel = new JLabel();  //making the winner label
  JLabel gifBoardLabel = new JLabel();  //making the gif board label

  String colour = "colour";  //declaring and initializing colour string 
  String number = "number";  //declaring and initializing number string 
 
  String correctColour = "placehold";  //declaring and initializing correctColour string
 
  File sound = new File("RouletteWheelSpinning.wav");  //making a path to the sound file
 
  public RouletteGUI()  //RouletteGUI public method
 
  {  //opening RouletteGUI public
   
    frame.setLayout(new BorderLayout());  //creating a custom layout for the frame
   
    titleText.setFont(new Font("Comic Sans", Font.BOLD, 30));  //setting the titleText font
    titleText.setHorizontalAlignment(JLabel.CENTER);  //setting the titleText alignment
    titleText.setOpaque(true);  //allowing the background to be a different colour
    titleText.setBackground(new Color(25, 25, 25));  //setting the titleText background colour
    titleText.setForeground(Color.YELLOW);  //making the titleText font yellow
    titleText.setText("Roulette");  //setting the titleText text
   
    titlePanel.setLayout(new BorderLayout());  //creating a custom layout for the titlePanel
   
    frame.add(guessPanel);  //adding the guessPanel to the frame
   
    frame.add(titlePanel, BorderLayout.NORTH);  //adding the titlePanel to the north of the frame
    titlePanel.add(titleText);  //adding the titleText to the titlePanel

    
   
    choiceLabel.setFont(new Font("Comic Sans", Font.BOLD, 30));  //setting the choiceLabel font
    choiceLabel.setHorizontalAlignment(JLabel.CENTER);  //setting the choiceLabel alignment
    choiceLabel.setOpaque(true);  //allowing the background to be a different colour
    choiceLabel.setBackground(new Color(25, 25, 25));  //setting the choiceLabel background colour
    choiceLabel.setForeground(Color.WHITE);  //making the choiceLabel font white
    choiceLabel.setText("Type of bet");  //setting the choiceLabel text
   
    choice.setFont(new Font("Comic Sans", Font.BOLD, 46));  //setting the font for choice
   
    guessLabel.setFont(new Font("Comic Sans", Font.BOLD, 30));  //setting the guessLabel font
    guessLabel.setHorizontalAlignment(JLabel.CENTER);  //setting the guessLabel alignment
    guessLabel.setOpaque(true);  //allowing the background to be a different colour
    guessLabel.setBackground(new Color(25, 25, 25));  //setting the guessLabel background colour
    guessLabel.setForeground(Color.WHITE);  //making the guessLabel font white
    guessLabel.setText("Enter guess");  //setting the guessLabel text
   
    guess.setFont(new Font("Comic Sans", Font.BOLD, 46));  //setting the font for guess
   
    betsLabel.setFont(new Font("Comic Sans", Font.BOLD, 30));  //setting the betsLabel font
    betsLabel.setHorizontalAlignment(JLabel.CENTER);  //setting the betsLabel alignment
    betsLabel.setOpaque(true);  //allowing the background to be a different colour
    betsLabel.setBackground(new Color(25, 25, 25));  //setting the betsLabel background colour
    betsLabel.setForeground(Color.WHITE);  //making the betsLabel font white
    betsLabel.setText("Enter bet");  //setting the betsLabel text
   
    bets.setFont(new Font("Comic Sans", Font.BOLD, 46));  //setting the font for bets
   
    guessPanel.add(choiceLabel);  //adding the choiceLabel to the guessPanel
    guessPanel.add(choice);  //adding the choice to the guessPanel
   
    guessPanel.add(guessLabel);  //adding the guessLabel to the guessPanel
    guessPanel.add(guess);  //adding the guess to the guessPanel
   
    guessPanel.add(betsLabel);  //adding the betsLabel to the guessPanel
    guessPanel.add(bets);  //adding the bets to the guessPanel
   
    
   
    rollButton = new JButton("Roll");  //making the rollButton text
    rollButton.setFont(new Font("Comic Sans", Font.BOLD, 30));  //making the rollButton font
    rollButton.setBackground(new Color(25, 25, 25));  //making the rollButton background colour
    rollButton.setForeground(Color.YELLOW);  //making the rollButton font colour
    rollButton.addActionListener(this);  //creating an action listener for the rollButton
   
    reset = new JButton("Reset");  //making the reset button text
    reset.setFont(new Font("Comic Sans", Font.BOLD, 30));  //making the reset button font
    reset.setBackground(new Color(25, 25, 25));  //making the reset button background colour
    reset.setForeground(Color.YELLOW);  //making the reset button font colour
    reset.addActionListener(this);  //creating an action listener for the reset button
    
    exit = new JButton("Exit");  //making the exit button text
    exit.setFont(new Font("Comic Sans", Font.BOLD, 30));  //making the exit button font
    exit.setBackground(new Color(25, 25, 25));  //making the exit button background colour
    exit.setForeground(Color.YELLOW);  //making the exit button font colour
    exit.addActionListener(this);  //creating an action listener for the exit button
   
    frame.add(rollPanel, BorderLayout.WEST);  //adding the rollPanel to the west of the frame
    rollPanel.add(rollButton);  //adding the rollButton to the rollPanel
    rollPanel.add(reset);  //adding the reset button to the rollPanel
    rollPanel.add(exit);  //adding the exit button to the rollPanel
   
    
    
    betWinningsText.setFont(new Font("Comic Sans", Font.BOLD, 30));  //setting the betWinningsText font
    betWinningsText.setHorizontalAlignment(JLabel.CENTER);  //setting the betWinningsText alignment
    betWinningsText.setOpaque(true);  //allowing the background to be a different colour
    betWinningsText.setBackground(new Color(25, 25, 25));  //setting the betWinningsText background colour
    betWinningsText.setForeground(Color.WHITE);  //making the betWinningsText font colour
    betWinningsText.setText("You have won:");  //setting the betWinningsText text
   
    betWinnings.setFont(new Font("Comic Sans", Font.BOLD, 30));  //setting the betWinnings font
    betWinnings.setHorizontalAlignment(JLabel.CENTER);  //setting the betWinnings alignment
    betWinnings.setOpaque(true);  //allowing the background to be a different colour
    betWinnings.setBackground(new Color(25, 25, 25));  //setting the betWinnings background colour
    betWinnings.setForeground(Color.WHITE);  //making the betWinnings font white
    betWinnings.setText("0");  //setting the betWinnings text
   
    frame.add(betWinningsPanel, BorderLayout.SOUTH);  //adding the betWinningsPanel to the south of the frame
    betWinningsPanel.add(betWinningsText);  //adding the betWinningsText to the betWinningsPanel
    betWinningsPanel.add(betWinnings);  //adding the betWinnings to the betWinningsPanel
    
    
   
    winnerLabel.setFont(new Font("Comic Sans", Font.BOLD, 20));  //setting the winnerLabel font
    winnerLabel.setHorizontalAlignment(JLabel.CENTER);  //setting the winnerLabel alignment
    winnerLabel.setOpaque(true);  //allowing the background to be a different colour
    winnerLabel.setBackground(new Color(0, 153, 0));  //setting the winnerLabel background colour
    winnerLabel.setForeground(Color.WHITE);  //making the winnerLabel font white
    winnerLabel.setText("0");  //setting the winnerLabel text
   
    Icon imgIcon = new ImageIcon(this.getClass().getResource("RouletteWheelSpinningGif.gif"));  //creating the gif 
    JLabel gifBoardLabel = new JLabel(imgIcon);  //making the gifBoardLabel show the gif
    gifBoardLabel.setOpaque(true);  //allowing the background to be a different colour
    gifBoardLabel.setBackground(new Color(25, 25, 25));  //setting the gifBoardLabel background colour
    
    frame.add(boardPanel, BorderLayout.EAST);  //adding the boardPanel to the east of the frame
    boardPanel.add(gifBoardLabel);  //adding the gifBoardLabel to the boardPanel
    boardPanel.add(winnerLabel);  //adding the winnerLabel to the boardPanel
   
    

    guessPanel.setLayout(new GridLayout(3,2));  //making the guessPanel layout 3 by 3
    boardPanel.setLayout(new GridLayout(2, 1));  //making the boardPanel layout 2 by 1
    rollPanel.setLayout(new GridLayout(3, 1));  //making the rollPanel layout 3 by 1 
    betWinningsPanel.setLayout(new GridLayout(1, 2));  //making the betWinningsPanel 1 by 2 
    frame.setSize(1000, 700);  //setting the frame size
    frame.setLocation(350, 100);  //setting the frame location
    frame.setVisible(true);  //making the frame visible
   
  }  //closing the RouletteGUI public
  
  //**END OF TRISHUL SECTION**
  
  //**DILSHAAN SECTION**
 
  public void actionPerformed (ActionEvent e)  //when a button gets pressed
  {  //opens actionPerformed
    
    
    if (e.getSource() == rollButton) {  //if the rollButton is pressed  
      
      PlaySound(sound);  //plays sound method
     
      int randomNum = (int) (Math.random()*30)+1;  //math class random for random number between 1 and 30, and stored in randomNum variable
      int randomColour = (int) (Math.random()*2)+1;  //math class random for random number between 1 and 2, and stored in randomColour variable
     
      String randomNumString = Integer.toString(randomNum);  //creating a string of the randomNum
   
      if (randomColour == 1) {  //if randomColour == 1 and opens if statement
        correctColour = "black";  //assigns correctColour string to black
        winnerLabel.setBackground(new Color(25, 25, 25));  //setting the winnerLabel background
      }  //closes if statement
   
      if (randomColour == 2) {  //if randomColour == 2 and opens if statement
        correctColour = "red";  //assigns correctColour string to red
        winnerLabel.setBackground(Color.RED);  //setting the winnerLabel background
      }  //closes if statement
     
      winnerLabel.setText(Integer.toString(randomNum));  //setting the winnerLabel to display the random number
     
      if (choice.getText().equalsIgnoreCase(colour)) {  //if the user chose colour
       
        if (guess.getText().equalsIgnoreCase(correctColour)) {  //if the user's guess matches the random colour
         
          titleText.setText("Congratulations, You Won!");  //setting the titleText to display a winning message
          titleText.setForeground(Color.GREEN);  //making the titleText font to green

          int betConverter = (Integer.parseInt(bets.getText())*2);  //calculating the bet winnings
         
          betWinnings.setText(Integer.toString(betConverter));  //changes the betWinnings text to display the winnings
         
       
      }  //closes if statement
        
           
        else if (!guess.getText().equalsIgnoreCase(correctColour)) {  //else if the user's guess does not match the random colour
             
          titleText.setText("Bet Lost, Dealer Wins");  //setting the titleText to display a losing message
          titleText.setForeground(Color.RED);  //setting the titleText font to red
         
          int betConverter = (Integer.parseInt(bets.getText())*0);  //calculating the bet winnings
         
          betWinnings.setText(Integer.toString(betConverter));  //changes the betWinnings text to display the winnings 
             
        }  //closes else if statement 
    
      }  //closes if statement
     
      if (choice.getText().equalsIgnoreCase(number)) {  //if the user chose number 
       
        if (guess.getText().equalsIgnoreCase(randomNumString)) {  //if the uesr's number matches the random number 
         
          titleText.setText("Congratulations, You Won!");  //setting the titleText to display a winning message
          titleText.setForeground(Color.GREEN);  //making the titleText font green

          int betConverter = (Integer.parseInt(bets.getText())*2);  //calculating the bet winnings
         
          betWinnings.setText(Integer.toString(betConverter));  //changes the betWinnings to display the winnings
         
        }  //closes if statement 
       
        else if (guess.getText() != randomNumString) {  //if the user's guess does not match the random number 
         
          titleText.setText("Bet Lost, Dealer Wins");  //setting the titleText to display a losing message
          titleText.setForeground(Color.RED);  //making the titleText font red

          int betConverter = (Integer.parseInt(bets.getText())*0);  //calculating the bet winnings 
         
          betWinnings.setText(Integer.toString(betConverter));  //changes the betWinnings to display the winnings
             
        }  //closes else if statement
       
      }  //closes if statement

     
    }  //closes if statement
    
    //**END OF DILSHAAN SECTION**
    
    //**TRISHUL SECTION**
    
   
    if (e.getSource() == reset) {  //if the reset button is pressed
      
      titleText.setText("Roulette");  //setting the titleText 
      titleText.setForeground(Color.YELLOW);  //making the titleText font yellow
      
      choice.setText("");  //resetting choice
      guess.setText("");  //resetting guess
      bets.setText("");  //resetting bets
      
      winnerLabel.setBackground(new Color(0, 153, 0));  //setting the winnerLabel background colour
      winnerLabel.setForeground(Color.WHITE);  //making the winnerLabel font white
      winnerLabel.setText("0");  //setting the winnerLabel text
    
    }  //closes if statement
    
    
    if (e.getSource() == exit) {  //if exit is pressed
      
      new gameScreen();
      this.toFront();     // allows for the frame to come ot the front when done using the menu
      this.requestFocus();                // lets the user to input the keys inorder to controll the game
      
    }  //closes the if statement
         

  }  //closes actionPerformed
  
  public void PlaySound(File Sound) {  //sound method 
    try {  //open try 
              Clip clip = AudioSystem.getClip();  //creating clip object  
              clip.open(AudioSystem.getAudioInputStream(sound));  //running the sound through the audio system package
              clip.start();  //playing the sound
            }  //closes try
    catch(Exception e) {}  //catches the possible error 
  }  //closes the sound method 

   
}  //closes RouletteGUI class