/*
* ICS3U7 Final Project
* Zubair Akbar
* Ms. S
* January 18th 2023
* Creates an enemy object
*/

import java.awt.*;
import java.awt.image.*;
import java.awt.event.*;
import javax.swing.*;
import java.io.*;
import javax.imageio.*;

public class Enemy extends Person{
  private boolean random;
  private int ra;
  private BufferedImage ch;
  private BufferedImage temp = null;
  private BufferedImage[] u;
  private BufferedImage[] d;
  private BufferedImage[] r;
  private BufferedImage[] l;
  private int v;
  
  public Enemy(int x, int y){
    super(x,y);
    v = (int)(Math.random()*4)+1;
    super.setV(v);
    
    random = false;
    
    try{
      ch = ImageIO.read(new File("C:\\Users\\hasna\\eclipse-workspace\\IA\\src\\zombie.png"));
    }
    catch(Exception e){
      System.out.println(e);
    }
    
    u = new BufferedImage[4];
    d = new BufferedImage[4];
    r = new BufferedImage[4];
    l = new BufferedImage[4];

    u[0] = ch.getSubimage(8,61,34,49);
    u[1] = ch.getSubimage(59,61,33,51);
    u[2] = ch.getSubimage(105,61,33,49);
    u[3] = ch.getSubimage(153,61,33,51);
    
    d[0] = ch.getSubimage(8,4,37,50);
    d[1] = ch.getSubimage(54,4,33,52);
    d[2] = ch.getSubimage(104,4,33,54);
    d[3] = ch.getSubimage(154,4,33,53);
    
    r[0] = ch.getSubimage(14,172,31,52);
    r[1] = ch.getSubimage(61,172,32,51);
    r[2] = ch.getSubimage(111,172,31,52);
    r[3] = ch.getSubimage(158,172,31,51);
    
    l[0] = ch.getSubimage(12,117,31,52);
    l[1] = ch.getSubimage(61,117,32,51);
    l[2] = ch.getSubimage(108,117,32,52);
    l[3] = ch.getSubimage(158,117,32,49);

    temp = d[0];
    
    super.setTemp(temp);
    super.setU(u);
    super.setD(d);
    super.setR(r);
    super.setL(l);  
  }
  
  public void move(int px,int py){
    if(isVisible()){
      ra = (int)(Math.random()*100);
      if(ra>29){
        random = false;
      }
      else{
        random = true;
      }
      if(getSy()>=635){
        setY(getSy()-v);
      }
      else if(getSy()<=0){
        setY(getSy()+v);
      }
      if(getSx()>=1000){
        setX(getSx()-v);
      }
      else if(getSx()<=0){
        setX(getSx()+v);
      }
      if(px>getSx()){
        setRight(true);
        setX(getSx()+v);
      }
      if(px<getSx()){
        setLeft(true);
        setX(getSx()-v);
      }
      if(py<getSy()){
        setUp(true);
        setY(getSy()-v);
      }
      if(py>getSy()){
        setDown(true);
        setY(getSy()+v);
      }
      if((px == getSx() && py == getSy())||random){
        setUp(false);
        setDown(false);
        setLeft(false); 
        setRight(false);
        setStay(true);
      }
      if(px==getSx()){
        setLeft(false); 
        setRight(false);
      }
      if(py==getSy()){
        setUp(false);
        setDown(false);
      }  
    }
  }

  public void move(){
    
  }
}