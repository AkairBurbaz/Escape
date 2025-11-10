/*
* ICS3U7 Final Project
* Zubair Akbar
* Ms. S
* January 18th 2023
* Creates poison object
*/

import java.awt.*;
import javax.swing.*;

public class Poison extends Obstacle{
  private int x;
  private int y;
  private ImageIcon poison;
  private ImageIcon neutral;
  
  public Poison(int r, int c){
    super();
    poison = new ImageIcon("C:\\Users\\hasna\\eclipse-workspace\\IA\\src\\poison.png");
    neutral = new ImageIcon("C:\\Users\\hasna\\eclipse-workspace\\IA\\src\\pneutral.png");
    x = c*120/4;
    y = r*120/2;
    LevelTwo.grid[r][c] = 2;
  }

  public void animate(Graphics g){
    if(getIsActive()){
      g.drawImage(poison.getImage(),x,y,null);
    }
    else{
      g.drawImage(neutral.getImage(),x,y,null);
    }
  }

  public Rectangle getRect(){
    return new Rectangle(x,y,30,50);
  }

  public int getX(){
    return x;
  }

  public int getY(){
    return y;
  }
}