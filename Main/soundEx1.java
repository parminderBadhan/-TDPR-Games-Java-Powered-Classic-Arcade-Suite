/* Name: Randeep Klar
 * Teacher: Mr.Bains
 * Course: ICS4U0
 * Date: January 25th, 2023
 * Description: Grade 12 Final Project - Snake Game
 */
import java.io.File;

import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

public class soundEx1
{
 
  public static void PlaySound(File Sound)
  {
    try{
      Clip clip =AudioSystem.getClip();  // gets clip form file
      clip.open(AudioSystem.getAudioInputStream(Sound));   // makes the clip inbto a variable to be used in the main class
      clip.start();   // allows the music to play

    }catch(Exception e)
    {
    }
  } // Closes the PlaySound void
} // Closes class