/* Name: Randeep Klar
 * Teacher: Mr.Bains
 * Course: ICS4U0
 * Date: January 25th, 2023
 * Description: Grade 12 Final Project - Snake Game
 */
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.util.Random;


public class GamePanel extends JPanel implements ActionListener{
 
static final int FRAME_WIDTH = 600;    // width of the frame
static final int FRAME_HEIGHT = 600;   // height of the frame
static final int UNIT_SIZE = 25;       // Controls the amount of squares on the graph, lower the number more the squares
static final int GAME_UNITS = (FRAME_WIDTH*FRAME_HEIGHT)/UNIT_SIZE ;  // the amount of objcts that can fit onto the screen/boxes
static final int DELAY = 70;     // Controls the speed of the snake higher the number faster the snake
final int x[] = new int [GAME_UNITS];    //holds the x-cooridinate for the body parts of the snake
final int y[] = new int [GAME_UNITS];    // holds the y=cooridinates for the body parts of the snake
int snakeParts = 6;   // Length of the snake before it begins
int applesEaten;    // Amount of apples eaten inorder to track the score
char direction = 'R';  // moves the snake to the right when the game begins
boolean running = false;    // defult variable for Collisin part
Timer timer;     //timer for the game
Random random = new Random();  // for the apples
int appleX = 0;     // For spawning in apples on x-cordinate
int appleY = 0;     // For spawning in apples on y-cordinate


//snake game panel which will be on the frame
GamePanel(){
  this.setPreferredSize(new Dimension(FRAME_WIDTH,FRAME_HEIGHT));
  this.setBackground(Color.black);
  this.setFocusable(true);  
  this.addKeyListener(new MyKeyAdapter());  // listens to the user input
  startGame();    // start method when the list above is complete
 
}

// Allows for the game to be ran
public void startGame(){
  newApple();      // new apple on the screen
  running = true;  // runs the game
  timer = new Timer(DELAY,this);   // how fast the game is running
  timer.start();  // starts the time
 
}
public void paintComponent(Graphics g){
 super.paintComponent(g);   // draws the deminsions for the game
 draw(g);
}
public void draw(Graphics g) {
  if(running) {
   // creates a grid that draws lines on the game panel
    for (int i =0;i<FRAME_HEIGHT/UNIT_SIZE;i++){    
      g.drawLine(i*UNIT_SIZE, 0, i*UNIT_SIZE, FRAME_WIDTH);   // draws lines on x-axis going down
      g.drawLine(0,i*UNIT_SIZE, FRAME_WIDTH, i*UNIT_SIZE);    // draws line on y-axis going horizontal
    }
    g.setColor(Color.red);           // sets apple colour  
    g.fillOval(appleX,appleY,UNIT_SIZE,UNIT_SIZE);   // makes the apple appear as a cicle in the x and y grid cordinates and the apple appears in different spots each time

    // Draws the head of the snake
    for(int i =0;i< snakeParts;i++){    //increases the snakes head each time the snake eats an apple
      if(i==0){
        g.setColor(Color.orange);      // snake head
        g.fillRect(x[i],y[i],UNIT_SIZE,UNIT_SIZE);  // makes the head of the snake a rectangle
      }
      else{
        g.setColor(new Color(50,180,0));   //Pick out an RGB value for the colour of the snakes body for this case it is green  
        g.fillRect(x[i],y[i],UNIT_SIZE,UNIT_SIZE);  // fills the squares in the grid for the body
      }
    }
    // Shows the amount of apples eaten while the game is running
  g.setColor(Color.red);  
  g.setFont(new Font("DialogInput",Font.BOLD,25));    //        FontSansSerif Monospaced
  FontMetrics metrics = getFontMetrics(g.getFont());   // allows for the font to be used
  g.drawString("Score: "+applesEaten, (FRAME_WIDTH - metrics.stringWidth("Score: "+applesEaten))/2, g.getFont().getSize());  // sets onto the top middle screen
  }

else {
  gameOver(g);
   
   }
}



public void newApple(){
appleX = random.nextInt((FRAME_WIDTH/UNIT_SIZE))*UNIT_SIZE; // makes the apples appear on the x-axis
appleY = random.nextInt((FRAME_HEIGHT/UNIT_SIZE))*UNIT_SIZE;  // makes the apples appear on the y-axis

}
public void move() {                          
  for (int i = snakeParts;i>0;i--){     // goes through the body parts
    x[i] = x[i-1];   // shifting the body parts over one cordinate for x-axis
    y[i] = y[i-1];   //   shifting the body parts over one cordinate for y-axis
  }
  // Allows the user to change the direction of the snake
  switch(direction){    // uses the direction variable we created at the top
    case 'U':       // creates a case for each direction
      y[0] = y[0] - UNIT_SIZE;  // goes to the next position    
      break;  // breaks to the next case or the direction
    case 'D':
      y[0] = y[0] + UNIT_SIZE;
      break;
    case 'L':
      x[0] = x[0] - UNIT_SIZE;
      break;
    case 'R':
      x[0] = x[0] + UNIT_SIZE;
      break;
   
  }

     
}
// checkApple method allows for the snake to grow when the snakes head goes over the apple
public void checkApple(){
  if((x[0] == appleX) && (y[0] == appleY)) {     // for the apples on the x and y-axis
    snakeParts++;    // increases the body by one
    applesEaten++;    //score increases
    newApple();      // new apple generates onto the grid
   
  }
}

public void checkCollisions(){
 //Checks if head coolides with body
  for(int i = snakeParts;i>0;i--){  
    if((x[0] == x[i])&& (y[0] == y[i])){
      running = false;
    }
  }
  // Check if head touches left bodrder
  if(x[0] < 0) {
    running = false;
  }
  // check if head touches right boarder
   if(x[0] >= FRAME_WIDTH) {
    running = false;
  }
   //check if head touches top boarder
    if(y[0] < 0) {
    running = false;
  }
    // check if head touches bottom boarder
     if(y[0] >= FRAME_HEIGHT) {
    running = false;
  }
     if(!running){
       timer.stop();
     }
}

public void gameOver(Graphics g) {
 
// States the Score of the game
   g.setColor(Color.red);
  g.setFont(new Font("FontSansSerif",Font.BOLD,45));
  FontMetrics metrics1 = getFontMetrics(g.getFont());
  g.drawString("Score: "+applesEaten, (FRAME_WIDTH - metrics1.stringWidth("Score: "+applesEaten))/2, g.getFont().getSize());

// Game over text
  g.setColor(Color.red);
  g.setFont(new Font("Ink Free",Font.BOLD,75));
  FontMetrics metrics = getFontMetrics(g.getFont());
  g.drawString("Game Over", (FRAME_WIDTH - metrics.stringWidth("Game Over"))/2, FRAME_HEIGHT/2);
 
// Restart text
  g.setColor(Color.orange);
  g.setFont(new Font("Ink Free",Font.BOLD,30));
  g.drawString("Press SPACE BAR TO RESTART", (FRAME_WIDTH / metrics.stringWidth("Press SPACE BAR TO RESTART"))/1, FRAME_HEIGHT/1);  
 
 
}
// actionperfomed method allows the snake to move
public void actionPerformed(ActionEvent e) {
  if(running){
    move();     // moves snake
    checkApple();    // checks the apples
    checkCollisions();  
  }
  repaint();   // if the game is no longer running it calls the repaint method that resets it
}

// restart method that shows the menu each time the method is used
 public void restart(){
 
   MyMenu menu = new MyMenu();

 }



public class MyKeyAdapter extends KeyAdapter {
public void keyPressed(KeyEvent e){
 
 // allows for the menu to popo up again after clicking the space button
  if(e.getKeyCode() == KeyEvent.VK_SPACE){
   
 restart();
 
     }
 
  // Allows for the movement of the snake from the user
   switch(e.getKeyCode()){
     case KeyEvent.VK_LEFT:
       if(direction != 'R'){
          direction = 'L';
     }
       break;
       case KeyEvent.VK_RIGHT:
       if(direction != 'L'){
          direction = 'R';
     }
       break;
     case KeyEvent.VK_UP:
       if(direction != 'D'){
          direction = 'U';
     }
       break;
       
     case KeyEvent.VK_DOWN:
       if(direction != 'U'){
          direction = 'D';
     }
       break;
 

   
       
   
   } // Closes switch
 }  // Closes keypressed method
 
   } // closes public class MyKeyAdapter
} // Closes public class GamePanel