import java.awt.*;
import java.awt.image.*;
import java.awt.event.*;
import javax.swing.*;
import java.io.*;
import javax.imageio.*;
  
public class End extends JPanel implements ActionListener {
  private JButton back;
  private JButton quit;
  private ImageIcon b;
  private ImageIcon q;
  private BufferedImage es;
  private BufferedImage ws;
  private JPanel buttons;
  private JPanel bbutton;
  private JPanel qbutton;
  private JPanel temp;
  private JPanel temp2;
  private JPanel temp3;
  private boolean win;
  
  public End(boolean win){
    this.win = win;
    b = new ImageIcon("C:\\src\\menu.png");
    q = new ImageIcon("C:\\src\\quit.png");
    back = new JButton(b);
    quit = new JButton(q);
    back.setOpaque(false);
    quit.setOpaque(false);
    back.setContentAreaFilled(false);
    quit.setContentAreaFilled(false);
    back.setBorderPainted(false);
    quit.setBorderPainted(false);
    this.setLayout(new BorderLayout());
    buttons = new JPanel();
    bbutton = new JPanel();
    qbutton = new JPanel();
    temp = new JPanel();
    temp2 = new JPanel();
    temp3 = new JPanel();
    this.add(buttons,BorderLayout.CENTER);
    buttons.setLayout(new GridLayout(5,1));
    buttons.setOpaque(false);
    temp.setOpaque(false);
    bbutton.setOpaque(false);
    qbutton.setOpaque(false);
    temp2.setOpaque(false);
    temp3.setOpaque(false);
    back.addActionListener(this);
    quit.addActionListener(this);
    buttons.add(temp2);
    buttons.add(temp3);
    buttons.add(bbutton);
    buttons.add(qbutton);
    buttons.add(temp);
    bbutton.add(back);
    qbutton.add(quit);
    bbutton.setLayout(new FlowLayout());
    qbutton.setLayout(new FlowLayout());
  }

  public void actionPerformed(ActionEvent e){
    if(e.getSource()==back){
      Main.games.get(0).dispose();
      Main.games.remove(0);
      Main.game = new GameFrame();
      Main.games.add(Main.game);
      Main.game.setSize(1024,720);
      Main.game.setVisible(true);
      Main.game.setDefaultCloseOperation(GameFrame.EXIT_ON_CLOSE);
      Main.gameOver = false;
    }
    else{
      System.exit(0);
    }
  }

  public void paintComponent(Graphics g){
    super.paintComponent(g);
    if(win){
      try{
        ws = ImageIO.read(new File("C:\\src\\victory.png"));
      }
      catch(Exception e){
        System.out.println(e);
      }
      g.drawImage(ws,0,0,null);
    }  
    else{
      System.out.println(win);
      try{
        es = ImageIO.read(new File("C:\\src\\gameOver.png"));
      }
      catch(Exception e){
        System.out.println(e);
      }
      g.drawImage(es,0,0,null);
    }
  }
}