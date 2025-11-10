/*
* ICS3U7 Final Project
* Zubair Akbar
* Ms. S
* January 18th 2023
* Main menu
*/

import java.awt.*;
import java.awt.image.*;
import java.awt.event.*;
import javax.swing.*;
import java.io.*;
import javax.imageio.*;
  
public class MainMenu extends JPanel implements ActionListener {
  private JButton play;
  private JButton quit;
  private ImageIcon p;
  private ImageIcon q;
  private BufferedImage ts;
  private JPanel buttons;
  private JPanel pbutton;
  private JPanel qbutton;
  private JPanel temp;
  private JPanel temp2;
  private JPanel temp3;
  
  public MainMenu(){
    p = new ImageIcon("C:\\Users\\hasna\\eclipse-workspace\\IA\\src\\play.png");
    q = new ImageIcon("C:\\Users\\hasna\\eclipse-workspace\\IA\\src\\quit.png");
    play = new JButton(p);
    quit = new JButton(q);
    play.setOpaque(false);
    quit.setOpaque(false);
    play.setContentAreaFilled(false);
    quit.setContentAreaFilled(false);
    play.setBorderPainted(false);
    quit.setBorderPainted(false);
    this.setLayout(new BorderLayout());
    buttons = new JPanel();
    pbutton = new JPanel();
    qbutton = new JPanel();
    temp = new JPanel();
    temp2 = new JPanel();
    temp3 = new JPanel();
    this.add(buttons,BorderLayout.CENTER);
    buttons.setLayout(new GridLayout(5,1));
    buttons.setOpaque(false);
    temp.setOpaque(false);
    pbutton.setOpaque(false);
    qbutton.setOpaque(false);
    temp2.setOpaque(false);
    temp3.setOpaque(false);
    play.addActionListener(this);
    quit.addActionListener(this);
    buttons.add(temp2);
    buttons.add(temp3);
    buttons.add(pbutton);
    buttons.add(qbutton);
    buttons.add(temp);
    pbutton.add(play);
    qbutton.add(quit);
    pbutton.setLayout(new FlowLayout());
    qbutton.setLayout(new FlowLayout());
  }

  public void actionPerformed(ActionEvent e){
    if(e.getSource()==play){
      if(Main.games.size()>0){
        Main.games.get(0).cl.next(Main.games.get(0).c);
      }
    }
    else{
      System.exit(0);
    }
  }

  public void paintComponent(Graphics g){
    super.paintComponent(g);
    try{
      ts = ImageIO.read(new File("C:\\Users\\hasna\\eclipse-workspace\\IA\\src\\ts.png"));
    }
    catch(Exception e){
      System.out.println(e);
    }
    g.drawImage(ts,0,0,null);
  }
}