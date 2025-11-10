/*
* ICS3U7 Final Project
* Zubair Akbar
* Ms. S
* January 18th 2023
* Creates GameFrame and handles game lose
*/

import java.util.ArrayList;

class Main {
  public static boolean gameOver;
  public static GameFrame game;
  public static ArrayList<GameFrame> games = new ArrayList<GameFrame>();
  
  public static void main(String[] args) {
    game = new GameFrame();
    games.add(game);
    game.setSize(1024,720);
    game.setVisible(true);
    game.setDefaultCloseOperation(GameFrame.EXIT_ON_CLOSE);
    gameOver = false;
  }

  public static void gameOver(boolean gameOver){
    if(gameOver){
      End e = new End(false);
      GameFrame.c.add(e);
      games.get(0).cl.next(games.get(0).c);
    }
  }
}