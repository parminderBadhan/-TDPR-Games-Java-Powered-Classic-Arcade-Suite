/*
Name: Parminder Badhan
Teacher: Mr. Bains
Course: ICS4U0
Date: January 25th, 2023
Description: Create a Flappy Bird java program using GUI
*/
import javax.swing.JFrame;                                          // Import JFrame package
import java.io.File;                                                // Importing for                
import javax.sound.sampled.AudioSystem;                             // Importing for audio
import javax.sound.sampled.Clip;                                    // Importing for audio

public class FlappyFrame extends JFrame {                           // Extends JFrame from other class

  public FlappyFrame(){                                             // FlappyFrame method
   
    add(new FlappyPanel());                                         // Adding the flappy panel to the frame
    
    File Clap = new File("flappyy.wav");                            // file name
    PlaySound(Clap);                                                // calling methord
   
    setSize(500, 500);                                              // The size of the frame
    setTitle("FLAPPY SINGH    | Press 'S' to start");            // Title of frame
    setLocationRelativeTo(null);                                    // Center frame in the middle of the screen
    setVisible(true);                                               // Set the frame visible
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);                 // Close program when exit
  }
   
public static void PlaySound(File Sound)                            // Sound method
  {
    try{
      Clip clip =AudioSystem.getClip();
      clip.open(AudioSystem.getAudioInputStream(Sound));
      clip.start();
     
    }catch(Exception e)
    {
    }
  }

}