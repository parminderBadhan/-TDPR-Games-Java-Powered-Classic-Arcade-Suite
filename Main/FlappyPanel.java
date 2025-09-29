/*
Name: Parminder Badhan
Teacher: Mr. Bains
Course: ICS4U0
Date: January 25th, 2023
Description: Create a Flappy Bird java program using GUI
*/
import javax.swing.JPanel;                                                                                  // Import JPanel
import javax.swing.Timer;                                                                                   // Import timer package
import java.awt.Graphics;                                                                                   // Import to draw the bird and walls onto the panel
import java.awt.Color;                                                                                      // Import for colours
import java.awt.event.KeyListener;                                                                          // Import for when a key is pressed and released
import java.awt.event.KeyEvent;                                                                             // Import for when action is preformed
import java.awt.event.ActionEvent;                                                                          // Import for when an action is preformed
import java.awt.event.ActionListener;                                                                       // Import for the listener interface for receiving action events
import java.awt.*;                                                                                          // Import for sound track
import java.awt.image.BufferedImage;                                                                        // Import Image package
import javax.imageio.ImageIO;                                                                               // Import Image package

public class FlappyPanel extends JPanel implements KeyListener, ActionListener{                             // Extending the JFrame and implimenting the keylistener and actionlistener
 
  final int WIDTH = 525, HEIGHT = 500;                                                                      // Screen dimensions                                                                
  final int WALLxVELOCITY = 7;                                                                              // Speed of walls (The walls are moving)
  final int WALLWIDTH = 55;                                                                                 // Width of the walls
  int flappyheight = HEIGHT /2;                                                                             // Starting height of the flappy bird  
  int flappyV = 0, flappyA = 8, flappyI = 2;                                                                // FlappyI is the fall off of the bird, A is the accelration and V is the starting postion
  int score = 0;                                                                                            // Score variable set to 0 at default
  int [] WallX = {WIDTH, WIDTH + WIDTH / 2};                                                                // Wall coordinates (placements of the walls) or in other words the tunnles for the bird to go through
                                                                                                            // Also setting 2D arrays
  int[] GapY = {(int)(Math.random() * (HEIGHT - 150)), (int)(Math.random()*(HEIGHT - 100))};                // Gap between the tunnles using math.random
  boolean GameOver = false;                                                                                 // Game over
  Timer time = new Timer(40, this);                                                                         // Time delay at beginning of game variable

  public FlappyPanel(){                                                                                     // Panel method  
    setSize(WIDTH, HEIGHT);                                                                                 // Setting size of panel
    setFocusable(true);                                                                                     // Make the panel in focus
    addKeyListener(this);                                                                                   // To register key click to play the game  
    setBackground(Color.BLACK);                                                                              // Setting background colour                                    
  }                                                                                                         // Closing method
 
  @Override                                                                                                 // Overriding default paint component
  public void paintComponent(Graphics g) {                                                                  // Paint component to draw objects      
    super.paintComponent(g);                                                                                // Super paint component set to g
   
    if(!GameOver) {  
    g.setColor(Color.WHITE);                                                                                         // Colour of score text
    g.drawString("SCORE: " + score, WIDTH / 2, 10);                                                                  // Score placement on panel
    restrictions();                                                                                                  // Calling method of boundries etc.
    drawwall(g);                                                                                                     // Calling method to drawing the wall (Under the bird)  
   
    try {
    drawFlappy(g);                                                                                                   // Calling method to drawing the bird (The bird is above the wall)
    }catch(java.io.IOException e){                                                                                   // Flappy bird image
      System.out.println("image file error");                                                                        // Flappy bird image
    }
       } else{                                                                                                       // Else statement
               g.setColor(Color.WHITE);                                                                              // Colour of the score text
               g.drawString("SCORE: " + score, WIDTH / 2, 10);                                                       // Printing out the score and setting the placement for it                                                
   
               g.setColor(Color.WHITE);                                                                              // Setting the colour of game over text
               g.setFont(new Font("Ink Free",Font.BOLD,75));                                                         // The font for the game over text
               FontMetrics metrics = getFontMetrics(g.getFont());                                                    // The font for the game over text
               g.drawString("Game Over", (WIDTH - metrics.stringWidth("Game Over"))/2, HEIGHT/5);                    // Drawing the Game Over string (text) and setting the placement for it
               g.drawString("Press 'R'", (WIDTH - metrics.stringWidth("Press 'R'"))/2, HEIGHT/3);                    // Drawing the Press R string (text) and setting the placement for it
               g.drawString("to restart", (WIDTH - metrics.stringWidth("to restart"))/2, HEIGHT - 270);              // Drawing the to restart string (text) and setting the placement for it
       
    }
  }
   
 
 
  private void drawFlappy(Graphics g) throws java.io.IOException{                                                   // Drawing flappybird method
   
    BufferedImage image = ImageIO.read((this.getClass().getResource("sikh-turban-vector.png")));                    // Setting the Flappy bird as external image
     g.drawImage(image, 75, flappyheight + flappyV, null);                                                          // Drawing the image onto the panel with its attributes
   
   
  }                                                                                                                 // Closing method
 
  private void drawwall(Graphics g) {                                                                               // Draw wall method
    for(int i = 0; i < 2; i++) {                                                                                    // For loop regarding wall and wall gaps
   g.setColor(Color.GREEN);                                                                                         // Colour of the wall
   g.fillRect(WallX[i], 0, WALLWIDTH, HEIGHT);                                                                      // Fill in the wall and set cordinates
   
   g.setColor(Color.BLACK);                                                                                          // Gap between walls is black
   g.fillRect(WallX[i], GapY[i], WALLWIDTH, 100);                                                                   // dimensions of wall gap and how big it is
     }
  }
 
  private void restrictions() {
    for (int i = 0; i < 2; i++) {                                                                                  // For loop regarding wall and wall gaps
 
      if (WallX[i] <= 100 && WallX[i] + WALLWIDTH >= 100 || WallX[i] <= 75 && WallX[i] + WALLWIDTH >= 75) {        // Setting the basic game dimentions for the next flappy bird statements
      if ((flappyheight + flappyV) >= 0 && (flappyheight + flappyV) <= GapY[i]                                     // Setting the game over boundries for the game
            || (flappyheight + flappyV + 25) >= GapY[i] + 100 && (flappyheight + flappyV + 25) <= HEIGHT){         // Setting the game over boundries for the walls
            GameOver = true;                                                                                       // Setting true statement if the above statements apply
        }
      }
     
      if(flappyheight + flappyV <= 0 || flappyheight + flappyV + 25 >= HEIGHT){                                    // Vertical restrictions and boundries
       GameOver = true;                                                                                            // Game over true if the statement above is true
      }  

      if(75 > WallX[i] + WALLWIDTH){                                                                               // 75 is where flappy bird is
       score++;                                                                                                    // Add to score if the statement above is true
      }

      if(WallX[i] + WALLWIDTH <= 0) {                                                                              // If the wall plus wall width is less than 0
        WallX[i] = WIDTH;                                                                                          // Than the wall is equal to the width
        GapY[i] = (int)(Math.random() * (HEIGHT - 150));                                                           // Setting gaps as random from before                          
      }
    }    
  }
 
 
  public void actionPerformed(ActionEvent e) {                                                                     // Action preformed by the user
 
    flappyA += flappyI;                                                                                            // The accelration adding onto the impaulse
    flappyV += flappyA;                                                                                            // Flappy V is always going to add to Flappy A
    WallX[0] -= WALLxVELOCITY;                                                                                     // WallX subtracted the velocity of the Walls (0)
    WallX[1] -= WALLxVELOCITY;                                                                                     // WallX subtracted the velocity of the Walls (1)
  repaint();                                                                                                       // Repaint the program
  }
 
 
  public void keyPressed(KeyEvent e) {                                                                             // Key pressed method
   
    int code = e.getKeyCode();                                                                                     // Setting variable for e.getKeyCode
   
    if(code == e.VK_SPACE) {                                                                                       // If statement for the bird to jump
      flappyA = -12;                                                                                               // Control jump height (negative is up and postive is down)
     
    }
    if(code == e.VK_S) {                                                                                           // If statement to start the game  
      time.start();                                                                                                // Start time when S is pressed
    }

    if (code == e.VK_R) {                                                                                          // If statement to restart game (Press R to restart)
       time.stop();                                                                                                // Stop timer
       flappyheight = HEIGHT /2;                                                                                   // Restarting method
       flappyV = 0;                                                                                                // ^
       flappyA = 8;                                                                                                // ^
       score = 0;                                                                                                  // Reset score if dead
       WallX[0] = WIDTH;                                                                                           // Wall X width getting called back if dead
       WallX[1] = WIDTH + WIDTH / 2;                                                                               // Wall coordinates or in other words the tunnles for the bird to go through    
       GapY[0] = (int)(Math.random() * (HEIGHT - 150));                                                            // Gap between walls
       GapY[1] = (int)(Math.random() * (HEIGHT - 150));                                                            //Gap between the tunnles              
       GameOver = false;                                                                                           // Game over is not true if retarted                                        
     

       repaint();                                                                                                  // After dying in the game when you want to restart you press "R" and this repaints the game

    }
   
  }
 
  public void keyReleased(KeyEvent e) {}                                                                           // Key released empty method
  public void keyTyped(KeyEvent e) {}                                                                              // Key typed empty method
}