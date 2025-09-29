/* Name: Randeep Klar
 * Teacher: Mr.Bains
 * Course: ICS4U0
 * Date: January 25th, 2023
 * Description: Grade 12 Final Project - Snake Game
 */
import java.io.File;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;


public class Snake {
  public Snake() {
 
// allows for the music to play
 File Clap=new File("retrocity.wav");
    PlaySound(Clap);
    
    
   
MyMenu menu = new MyMenu();   // runs the snake game


  } // Closes the main
 
  public static void PlaySound(File Sound)
  {
    try{
      Clip clip =AudioSystem.getClip();
      clip.open(AudioSystem.getAudioInputStream(Sound));
      clip.start();
     
      //Thread.sleep(clip.getMicrosecondLength()/1000);    this allows for you to make the song shorters in lengh
     
    }catch(Exception e)
    {
    }
  }
  
  
    
  }