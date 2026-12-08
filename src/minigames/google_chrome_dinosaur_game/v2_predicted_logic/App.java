package minigames.google_chrome_dinosaur_game.v2_predicted_logic;

import javax.swing.*;

public class App {
    public static void main(String[] args){
       int boardWidth = 750;
       int boardHeight = 250;

        JFrame frame = new JFrame("Chrome Dinosaur Game");
        frame.setResizable(false);
        frame.setSize(boardWidth, boardHeight);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        ChromeDinosaur chromeDinosaur = new ChromeDinosaur();
        frame.add(chromeDinosaur);
        frame.pack();
        chromeDinosaur.requestFocus();
        frame.setVisible(true);
    }
}