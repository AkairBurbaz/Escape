/*
* ICS3U7 Final Project
* Zubair Akbar
* Ms. S
* January 18th 2023
* Creates player object
*/

import java.awt.*;
import java.awt.image.*;
import java.awt.event.*;
import javax.swing.*;
import java.io.*;
import javax.imageio.*;

public class Player extends Person{
  private BufferedImage ch;
  private BufferedImage temp = null;
  private BufferedImage[] u;
  private BufferedImage[] d;
  private BufferedImage[] r;
  private BufferedImage[] l;
  private int v;
  
  public Player(int x, int y){
    super(x,y);
    
    v = 5;
    super.setV(v);
    
    try{
      ch = ImageIO.read(new File("C:\\Users\\hasna\\eclipse-workspace\\IA\\src\\character.png"));
    }
    catch(Exception e){
      System.out.println(e);
    }
    
    u = new BufferedImage[5];
    d = new BufferedImage[5];
    r = new BufferedImage[5];
    l = new BufferedImage[5];

    u[0] = ch.getSubimage(2,224,34,64);
    u[1] = ch.getSubimage(42,224,34,62);
    u[2] = ch.getSubimage(82,224,34,64);
    u[3] = ch.getSubimage(122,224,34,62);
    u[4] = ch.getSubimage(162,224,34,64);
    
    d[0] = ch.getSubimage(2,0,34,66);
    d[1] = ch.getSubimage(42,0,34,62);
    d[2] = ch.getSubimage(82,0,34,66);
    d[3] = ch.getSubimage(120,0,36,62);
    d[4] = ch.getSubimage(160,0,36,62);
    
    r[0] = ch.getSubimage(6,148,26,64);
    r[1] = ch.getSubimage(42,148,28,64);
    r[2] = ch.getSubimage(42,148,28,64);
    r[3] = ch.getSubimage(82,148,26,64);
    r[4] = ch.getSubimage(82,148,26,64);
    
    l[0] = ch.getSubimage(6,74,26,68);
    l[1] = ch.getSubimage(42,74,28,66);
    l[2] = ch.getSubimage(42,74,28,66);
    l[3] = ch.getSubimage(82,74,26,66);
    l[4] = ch.getSubimage(82,74,26,66);

    temp = d[0];
    
    super.setTemp(temp);
    super.setU(u);
    super.setD(d);
    super.setR(r);
    super.setL(l); 
  }
  
  public void move(){
    if(getSy()>=635){
      setY(getSy()-v);
    }
    if(getSy()<=0){
      setY(getSy()+v);
    }
    if(getSx()>=1000){
      setX(getSx()-v);
    }
    if(getSx()<=0){
      setX(getSx()+v);
    }
    if(isRight()){
      setX(getSx()+v);
    }
    if(isLeft()){
      setX(getSx()-v);
    }
    if(isUp()){
      setY(getSy()-v);
    }
    if(isDown()){
      setY(getSy()+v);
    }
  }

  public void move(int x, int y){
    
  }

  public void animate(Graphics g){
    super.animate(g);
    g.setColor(Color.red);
    g.fillRect(getSx(),getSy()-15,getHp()*1/2,10);
    g.drawString(""+getHp(),getSx(),getSy()-18);
  }
}