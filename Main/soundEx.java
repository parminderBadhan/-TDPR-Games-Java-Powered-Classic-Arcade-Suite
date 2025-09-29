/*
Name: Parminder Badhan
Teacher: Mr. Bains
Course: ICS4U0
Date: January 25th, 2023
Description: Create a Flappy Bird java program using GUI
*/
import java.io.File;                                                          // Import sound io package
import javax.sound.sampled.AudioSystem;                                       // Import sound audio system package
import javax.sound.sampled.Clip;                                              // Import sound clip package

public class soundEx                                                          // Class name
{
 
  public static void PlaySound(File Sound)                                    // Sound file method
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