/*
* ICS3U7 Final Project
* Zubair Akbar
* Ms. S
* January 18th 2023
* Parent class of spiketrap and poison
*/

import java.awt.*;

public abstract class Obstacle{
  private boolean isActive;
  
  public Obstacle(){
    isActive = false;
  }

  public boolean getIsActive(){
    return isActive;
  }

  public void setActive(boolean isA){
    isActive = isA;
  }

  public abstract Rectangle getRect();
  public abstract int getX();
  public abstract int getY();
  public abstract void animate(Graphics g);
}