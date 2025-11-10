/*
* ICS3U7 Final Project
* Zubair Akbar
* Ms. S
* January 18th 2023
* Bullet class creates blue orb
*/

import java.awt.*;
import javax.swing.*;

public class Bullet extends Rectangle {
  int v;
  ImageIcon b;
  
	public Bullet(int x, int y) {
		super(x,y,10,10);
		b = new ImageIcon("C:\\Users\\hasna\\eclipse-workspace\\IA\\src\\ball.png");
		v = 10;
	}
  
	public void move(boolean right, boolean left, boolean up, boolean down, boolean stay) {
		if(right){
      x+=v;
    }
    if(left){
      x-=v;
    }
    if(up){
      y-=v;
    }
    if(down||stay){
      y+=v;
    }
	}
  
	public void animate(Graphics g) {
    g.drawImage(b.getImage(),x,y,width,width,null);
  }
  
	public boolean isExited() {
	   return x>1000 || x<0 || y>635 || y<0;
	}
}
