/*
* ICS3U7 Final Project
* Zubair Akbar
* Ms. S
* January 18th 2023
* Creates GameFrame
*/

import java.awt.*;
import javax.swing.*;

public class GameFrame extends JFrame{
  static CardLayout cl;
  static Container c;
  private MainMenu mm;
  private LevelOne lo;
  
  public GameFrame(){
    c = getContentPane();
    cl = new CardLayout();
    c.setLayout(cl);
    mm = new MainMenu();
    lo = new LevelOne();
    c.add(mm,"ESCAPE");
    c.add(lo,"ESCAPE");
  }
}