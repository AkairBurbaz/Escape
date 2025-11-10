/*
* ICS3U7 Final Project
* Zubair Akbar
* Ms. S
* January 18th 2023
* Level Three
*/

import java.awt.*;
import java.awt.image.*;
import java.awt.event.*;
import javax.swing.*;
import java.io.*;
import javax.imageio.*;
import java.util.ArrayList;

public class LevelThree extends JPanel implements ActionListener, KeyListener {
  private Player p;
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
  private Spiketrap[] spike;
  private Poison[] poison;
  private Enemy[] enemies;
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

  public LevelThree() {
    p = new Player(0, 0);
    t = new Timer(120, this);
    enemy = new Timer(5000, this);
    player = new Timer(2000, this);
    s = 0;
    counter = 0;
    po = 0;
    z = 0;
    winC = 0;
    t.start();
    enemy.start();
    player.start();
    addKeyListener(this);
    try {
      f = ImageIO.read(new File("C:\\Users\\hasna\\eclipse-workspace\\IA\\src\\floor3.png"));
    } catch (Exception e) {
      System.out.println(e);
    }

    z = (int) (Math.random() * 10) + 20;
    enemies = new Enemy[z];
    po = (int) (Math.random() * 10) + 20;
    poison = new Poison[po];
    for (int i = 0; i < po; i++) {
      r = (int) (Math.random() * 4) + 1;
      c = (int) (Math.random() * 7) + 1;
      poison[i] = new Poison(r, c);
    }

    s = (int) (Math.random() * 10) + 20;
    spike = new Spiketrap[s];
    for (int i = 0; i < s; i++) {
      r = (int) (Math.random() * 4) + 1;
      c = (int) (Math.random() * 7) + 1;
      while (grid[r][c] == 2) {
        r = (int) (Math.random() * 4) + 1;
        c = (int) (Math.random() * 7) + 1;
      }
      spike[i] = new Spiketrap(r, c);
    }
    direction = true;
    isSpace = false;
    eHit = false;
    gameOver = true;
    win = true;
  }

  public void actionPerformed(ActionEvent e) {
    if (e.getSource() == t) {
      p.move();
      for (int i = 0; i < bullets.size(); i++) {
        if (direction) {
          right = p.isRight();
          up = p.isUp();
          stay = p.isStay();
          down = p.isDown();
          left = p.isLeft();
          direction = false;
          isSpace = false;
          eHit = false;
        }

        bullets.get(0).move(right, left, up, down, stay);

        if (bullets.get(0).isExited() || isSpace || eHit) {
          bullets.remove(0);
          direction = true;
        }
      }
      for (int i = 0; i < z; i++) {
        if (enemies.length > 0) {
          if (enemies[i] != null) {
            enemies[i].move(p.getX(), p.getY());
          }
        }
        if (bullets.size() > 0 && enemies.length > 0) {
          if (enemies[i] != null) {
            if (enemies[i].getRect().intersects(bullets.get(0))) {
              enemies[i].setHp(30);
              eHit = true;
            }
          }
        }
      }
      for (int i = 0; i < s; i++) {
        if (spike.length > 0) {
          if (spike[i] != null) {
            if (spike[i].getRect().intersects(p.getRect()) && spike[i].getIsActive()) {
              p.setHp(5);
            }
          }
        }
      }
      for (int i = 0; i < po; i++) {
        if (poison.length > 0) {
          if (poison[i] != null) {
            if (poison[i].getRect().intersects(p.getRect()) && poison[i].getIsActive()) {
              p.setHp(1);
            } else if (poison[i].getRect().intersects(p.getRect()) && !poison[i].getIsActive()) {
              p.pMove(poison[i].getX(), poison[i].getY());
            }
            for (int j = 0; j < z; j++) {
              if (enemies.length > 0) {
                if (enemies[j] != null) {
                  if (poison[i].getRect().intersects(enemies[j].getRect()) && !poison[i].getIsActive()) {
                    enemies[j].pMove(poison[i].getX(), poison[i].getY());
                  }
                }
              }
            }
          }
        }
      }
      for (int i = 0; i < po; i++) {
        if (poison.length > 0 && bullets.size() > 0) {
          if (poison[i] != null) {
            if (poison[i].getRect().intersects(bullets.get(0))) {
              poison[i].setActive(true);
            }
          }
        }
      }
      if (!p.isVisible() && gameOver) {
        Main.gameOver(gameOver);
        gameOver = false;
      }
      repaint();
    }
    if (e.getSource() == enemy && counter - 1 < z) {
      x = (p.getX() / 120) * 120;
      y = (p.getY() / 120) * 120;
      enemies[counter] = new Enemy(x, y);
      x = (int) (Math.random() * 1000);
      y = (int) (Math.random() * 635);
      enemies[counter + 1] = new Enemy(x, y);
      counter += 2;
    }
    if (e.getSource() == player) {
      for (int i = 0; i < z; i++) {
        if (enemies.length > 0) {
          if (enemies[i] != null) {
            if (enemies[i].getRect().intersects(p.getRect())) {
              p.setHp(5);
            }
          }
        }
      }
      if (win && winC == z) {
        portal = new Portal(900, 330);
        win = false;
        exited = false;
      }
      if (!win && !exited) {
        gameWin(win);
      }
    }
  }

  public void keyPressed(KeyEvent e) {
    if (!exited) {
      if (p.isVisible()) {
        if (e.getKeyText(e.getKeyCode()).equals("W")) {
          p.setUp(true);
          p.setStay(false);
        }
        if (e.getKeyText(e.getKeyCode()).equals("A")) {
          p.setLeft(true);
          p.setStay(false);
        }
        if (e.getKeyText(e.getKeyCode()).equals("S")) {
          p.setDown(true);
          p.setStay(false);
        }
        if (e.getKeyText(e.getKeyCode()).equals("D")) {
          p.setRight(true);
          p.setStay(false);
        }
      }
    }
  }

  public void keyReleased(KeyEvent e) {
    if (p.isVisible()) {
      if (e.getKeyText(e.getKeyCode()).equals("W")) {
        p.setUp(false);
        p.setStay(true);
      }
      if (e.getKeyText(e.getKeyCode()).equals("A")) {
        p.setLeft(false);
        p.setStay(true);
      }
      if (e.getKeyText(e.getKeyCode()).equals("S")) {
        p.setDown(false);
        p.setStay(true);
      }
      if (e.getKeyText(e.getKeyCode()).equals("D")) {
        p.setRight(false);
        p.setStay(true);
      }
      if (e.getKeyCode() == 32) {
        bullets.add(new Bullet(p.getX(), p.getY()));
        isSpace = true;
      }
    }
  }

  public void keyTyped(KeyEvent e) {

  }

  public void gameWin(boolean win) {
    if (!win && p.getRect().intersects(portal)) {
      End e = new End(true);
      GameFrame.c.add(e);
      Main.games.get(0).cl.next(Main.games.get(0).c);
      exited = true;
    }
  }

  public void paintComponent(Graphics g) {
    setFocusable(true);
    requestFocus(true);
    super.paintComponent(g);
    g.drawImage(f, 0, 0, null);
    for (int i = 0; i < spike.length; i++) {
      spike[i].animate(g);
    }
    for (int i = 0; i < poison.length; i++) {
      poison[i].animate(g);
    }
    p.animate(g);
    for (int i = 0; i < z; i++) {
      if (enemies[i] != null) {
        if (enemies[i].isVisible()) {
          enemies[i].animate(g);
        } else {
          enemies[i] = null;
          winC++;
        }
      }
    }
    for (int i = 0; i < bullets.size(); i++) {
      bullets.get(0).animate(g);
    }
    if (!win) {
      portal.animate(g);
    }
  }
}