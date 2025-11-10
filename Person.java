/*
* ICS3U7 Final Project
* Zubair Akbar
* Ms. S
* January 18th 2023
* Parent class of player and enemy
*/

import java.awt.*;
import java.awt.image.*;
import java.awt.event.*;
import javax.swing.*;
import java.io.*;
import javax.imageio.*;

public abstract class Person{
  private int x;
  private int y;
  private boolean up;
  private boolean down;
  private boolean right;
  private boolean left;
  private boolean stay;
  private int hp;
  boolean isVisible;
  private int cu;
  private int cd;
  private int cr;
  private int cl;
  private int v;
  private BufferedImage temp;
  private BufferedImage[] u;
  private BufferedImage[] d;
  private BufferedImage[] r;
  private BufferedImage[] l;
  
  public Person(int x, int y){
    this.x = x;
    this.y = y;
    stay = true;
    up = false;
    down = false;
    left = false;
    right = false;
    cu = 0;
    cd = 0;
    cr = 0;
    cl = 0;
    hp = 100;
    isVisible = true;
  }

  public void setV(int v){
    this.v = v;
  }

  public void setTemp(BufferedImage temp){
    this.temp = temp;
  }

  public void setU(BufferedImage[] u){
    this.u = u;
  }

  public void setD(BufferedImage[] d){
    this.d = d;
  }

  public void setR(BufferedImage[] r){
    this.r = r;
  }

  public void setL(BufferedImage[] l){
    this.l = l;
  }

  public void pMove(int x, int y){
    if(up && this.y<=y+50 && this.y+temp.getHeight()>y+50){
      this.y+=v;
    }
    if(down && this.y+temp.getHeight()>=y && this.y<y){
      this.y-=v;
    }
    if(right && this.x+temp.getWidth()>=x){
      this.x-=v;
    }
    if(left && this.x<=x+30){
      this.x+=v;
    }
  }

  public void animate(Graphics g){
    if(hp <= 0){
      isVisible = false;
    }
    else{
      if(stay){
        temp = d[0];
      }
    
      if(up){
        temp = u[cu%u.length];
        cu++;
      }

      if(down){
        temp = d[cd%d.length];
        cd++;
      }

      if(right){
        temp = r[cr%r.length];
        cr++;
      }

      if(left){
        temp = l[cl%l.length];
        cl++;
      }
    }
    g.drawImage(temp,x,y,null);
  }

  public Rectangle getRect(){
    return new Rectangle(x,y,temp.getWidth(),temp.getHeight());
  }

  public int getX(){
    return x + temp.getWidth()/2;
  }

  public int getY(){
    return y + temp.getHeight()/2;
  }

  public void setUp(boolean u){
    up = u;
  }

  public void setDown(boolean d){
    down = d;
  }

  public void setRight(boolean r){
    right = r;
  }

  public void setLeft(boolean l){
    left = l;
  }

  public void setStay(boolean s){
    stay = s;
  }
  
  public void setHp(int dmg){
    hp-=dmg;
  } 

  public boolean isRight(){
    return right;
  }

  public boolean isLeft(){
    return left;
  }

  public boolean isUp(){
    return up;
  }

  public boolean isDown(){
    return down;
  }

  public boolean isStay(){
    return stay;
  }

  public boolean isVisible(){
    return isVisible;
  }

  public void setX(int x){
    this.x = x;
  }

  public void setY(int y){
    this.y = y;
  }

  public int getSx(){
    return this.x;
  }

  public int getSy(){
    return this.y;
  }

  public int getHp(){
    return hp;
  }

  public abstract void move();
  public abstract void move(int x, int y);
}