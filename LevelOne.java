import java.awt.*;
import java.awt.image.*;
import java.awt.event.*;
import javax.swing.*;
import java.io.*;
import javax.imageio.*;
import java.util.ArrayList;

public class LevelOne extends JPanel implements ActionListener, KeyListener{  
  private Timer t;
  private Timer enemy;
  private Timer player;
  private BufferedImage f;
  private ArrayList<Bullet> bullets = new ArrayList<Bullet>();
  private boolean direction;
  private boolean right;
  private boolean stay;
  private boolean up;
  private boolean down;
  private boolean left;
  private boolean isSpace;
  static int[][] grid = new int[5][8];
  private Obstacle[] obstacles;
  private Person[] people;
  private int s;
  private int r;
  private int c;
  private int z;
  private int po;
  private Portal portal;
  private int counter;
  int x;
  int y;
  private boolean eHit;
  private boolean gameOver;
  private boolean win;
  private int winC;
  private boolean exited;
  
  public LevelOne(){
    t = new Timer(120,this);
    enemy = new Timer(10000,this);
    player = new Timer(3000,this);
    counter = 0;
    winC = 0;
    addKeyListener(this);
    try{
      f = ImageIO.read(new File("C:\\Users\\hasna\\eclipse-workspace\\IA\\src\\floor.png"));
    }
    catch(Exception e){
      System.out.println(e);
    }
    
    z = (int)(Math.random()*10)+1;
    people = new Person[z+1];
    people[0] = new Player(0,0);
    
    po = (int)(Math.random()*10)+1;
    s = (int)(Math.random()*10)+1;
    obstacles = new Obstacle[po+s];
    
    for(int i = 0; i<po; i++){
      r = (int)(Math.random()*4)+1;
      c = (int)(Math.random()*7)+1;
      obstacles[i] = new Poison(r,c);
    }
    
    for(int i = po; i<s+po; i++){
      r = (int)(Math.random()*4)+1;
      c = (int)(Math.random()*7)+1;
      while(grid[r][c]==2){
        r = (int)(Math.random()*4)+1;
        c = (int)(Math.random()*7)+1;
      }
      obstacles[i] = new Spiketrap(r,c);
    }
    
    direction = true;
    isSpace = false;
    eHit = false;
    gameOver = true;
    win = true;
    t.start();
    enemy.start();
    player.start();
  }

  public void actionPerformed(ActionEvent e){
    if(e.getSource()==t){
      for(int i = 0; i<bullets.size(); i++){
        if(direction){
          right = people[0].isRight();
          up = people[0].isUp();
          stay = people[0].isStay();
          down = people[0].isDown();
          left = people[0].isLeft();
          direction = false;
          isSpace = false;
          eHit = false;
        }
        
        bullets.get(0).move(right,left,up,down,stay);
        
        if(bullets.get(0).isExited()||isSpace||eHit){
          bullets.remove(0);
          direction = true;
        }
      }
      
      for(int i = 0; i<z+1; i++){
        if(i==0){
          people[0].move();
        }
        
        if(i>0){
          if(people[i]!=null){
            people[i].move(people[0].getX(),people[0].getY());     
          }
        }
        
        if(bullets.size()>0 && i>0){
          if(people[i]!=null){
            if(people[i].getRect().intersects(bullets.get(0))){
              people[i].setHp(30);
              eHit = true;
            }
          }  
        }
      }
      
      for(int i = 0; i<po+s; i++){
        if(i<po){
          if(obstacles[i]!=null){
            if(obstacles[i].getRect().intersects(people[0].getRect()) && obstacles[i].getIsActive()){
              people[0].setHp(1);
            }
            for(int j = 0; j<z+1; j++){
              if(people.length>0){
                if(people[j]!=null){
                  if(obstacles[i].getRect().intersects(people[j].getRect()) && !obstacles[i].getIsActive()){  
                    people[j].pMove(obstacles[i].getX(), obstacles[i].getY());
                  }  
                }
              }
            }  
          }
        }
        else{
          if(obstacles[i]!=null){
            if(obstacles[i].getRect().intersects(people[0].getRect()) && obstacles[i].getIsActive()){
              people[0].setHp(5);
            }
          }
        }
      }   
      
      for(int i = 0; i<po; i++){
        if(obstacles.length>0 && bullets.size()>0){
          if(obstacles[i]!=null){
            if(obstacles[i].getRect().intersects(bullets.get(0))){
              obstacles[i].setActive(true);
            }
          }
        }
      }
      
      if(!people[0].isVisible() && gameOver){
        Main.gameOver(gameOver);
        gameOver = false;
      }
      repaint(); 
    }
    
    if(e.getSource()==enemy && counter+1<z+1){
      x = (int)(Math.random()*1000);
      y = (int)(Math.random()*635);
      people[counter+1] = new Enemy(x,y);
      counter++;
    }
    
    if(e.getSource()==player){
      for(int i = 1; i<z+1; i++){
        if(people.length>1){
          if(people[i]!=null){
            if(people[i].getRect().intersects(people[0].getRect())){
              people[0].setHp(5);
            }
          }
        }
      }
      if(win && winC==z){
        portal = new Portal(900,330);
        win = false;
        exited = false;
      }
      if(!win && !exited){
        gameWin(win);
      }
    } 
  }
  
  public void keyPressed(KeyEvent e){
    if(!exited){
      if(people[0].isVisible()){
        if(e.getKeyText(e.getKeyCode()).equals("W")){
          people[0].setUp(true);
          people[0].setStay(false);
        }
        if(e.getKeyText(e.getKeyCode()).equals("A")){
          people[0].setLeft(true);
          people[0].setStay(false);
        }
        if(e.getKeyText(e.getKeyCode()).equals("S")){
          people[0].setDown(true);
          people[0].setStay(false);
        }
        if(e.getKeyText(e.getKeyCode()).equals("D")){
          people[0].setRight(true);
          people[0].setStay(false);
        }
      }
    }
  }

  public void keyReleased(KeyEvent e){
    if(people[0].isVisible()){
      if(e.getKeyText(e.getKeyCode()).equals("W")){
        people[0].setUp(false);
        people[0].setStay(true);
      }
      if(e.getKeyText(e.getKeyCode()).equals("A")){
        people[0].setLeft(false);
        people[0].setStay(true);
      }
      if(e.getKeyText(e.getKeyCode()).equals("S")){
        people[0].setDown(false);
        people[0].setStay(true);
      }
      if(e.getKeyText(e.getKeyCode()).equals("D")){
        people[0].setRight(false);
        people[0].setStay(true);
      }
      if(e.getKeyCode()==32){
        bullets.add(new Bullet(people[0].getX(),people[0].getY()));
        isSpace = true;
      }
    }
  }

  public void keyTyped(KeyEvent e){

  }

  public void gameWin(boolean win){
    if(!win && people[0].getRect().intersects(portal)){
      LevelTwo lt = new LevelTwo();
      GameFrame.c.add(lt);
      Main.games.get(0).cl.next(Main.games.get(0).c);
      exited = true;
    }
  }

  public void paintComponent(Graphics g){
    setFocusable(true);
    requestFocus(true);
    super.paintComponent(g);
    g.drawImage(f,0,0,null);
    for(int i = obstacles.length-1; i>=0; i--){
      obstacles[i].animate(g);
    }
    for(int i = 0; i<z+1; i++){
      if(people[i]!=null){
        if(people[i].isVisible()){
          people[i].animate(g);
        }
        else{
          people[i]=null;
          winC++;
          System.out.println(winC);
        }
      }
    }
    for(int i = 0; i<bullets.size(); i++){
      bullets.get(0).animate(g);
    }
    if(!win){
      portal.animate(g);
    }
  }
}