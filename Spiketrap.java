/*
* ICS3U7 Final Project
* Zubair Akbar
* Ms. S
* January 18th 2023
* Creates a spiketrap object
*/

import java.awt.*;
import javax.swing.*;

public class Spiketrap extends Obstacle{
  private int x;
  private int y;
  private ImageIcon spike;
  private ImageIcon neutral;
  private int percent;
  
  public Spiketrap(int r, int c){
    super();
    spike = new ImageIcon("C:\\Users\\hasna\\eclipse-workspace\\IA\\src\\spike.png");
    neutral = new ImageIcon("C:\\Users\\hasna\\eclipse-workspace\\IA\\src\\neutral.png");
    LevelTwo.grid[r][c] = 1;
    x = c*115;
    y = r*115;
  }

  public void animate(Graphics g){
    percent = (int)(Math.random()*10);
    
    if(percent<9 && !getIsActive()){
      g.drawImage(neutral.getImage(),x,y,null);
    }
    else if(percent>8 && !getIsActive()){
      g.drawImage(spike.getImage(),x,y,null);
      setActive(true);
    }
    else if(percent<9 && getIsActive()){
      g.drawImage(spike.getImage(),x,y,null);
    }
    else{
      g.drawImage(neutral.getImage(),x,y,null); 
      setActive(false);
    }
  }

  public Rectangle getRect(){
    return new Rectangle(x,y,115,115);
  }

  public int getX(){
    return x;
  }

  public int getY(){
    return y;
  }
}