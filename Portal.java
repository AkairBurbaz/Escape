/*
* ICS3U7 Final Project
* Zubair Akbar
* Ms. S
* January 18th 2023
* Creates portal which allows level switching
*/

import java.awt.*;
import javax.swing.*;

public class Portal extends Rectangle {
  ImageIcon portal;
  
	public Portal(int x, int y) {
		super(x,y,120,233);
    portal = new ImageIcon("C:\\Users\\hasna\\eclipse-workspace\\IA\\src\\portal.png");
	}
  
	public void animate(Graphics g) {
    g.drawImage(portal.getImage(),x,y,width,width,null);
  }
}
