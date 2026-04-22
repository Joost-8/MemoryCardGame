import java.awt.Color;

import javax.swing.JButton;

import java.util.ArrayList;


public class Card extends JButton {
    private int id;
    private GameGUI game;
    private boolean revealed = false;

    private Color defualtColor;


    public Card(int id, GameGUI game) {
        this.id = id;
        this.game = game;
        addActionListener(e -> game.checkMark(this));

        defualtColor = getBackground();

    }

    public Card createCopy() {
        return new Card(this.id, this.game);
    }

    public int getId() {
        return this.id;
    }


    public void reveal() {
       
        String text = this.id + "";
        revealed = true;
        this.setBackground(Color.WHITE);
        this.setText(text);
    }


    public boolean isRevealed() {
        return this.revealed;
    }



    public void hideCard() {
        revealed = false;
        this.setBackground(defualtColor);
        setText("");
    }
}
