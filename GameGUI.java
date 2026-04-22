import javax.swing.*;
import java.awt.event.MouseEvent;
import java.awt.*;
import java.awt.event.MouseListener;
import java.util.Random;



public class GameGUI implements MouseListener{

    private JFrame frame;

    private JPanel header;
    private JPanel center;
    private JPanel footer;

    private JLabel title;

    private ValueLabel moves;
    private ValueLabel matches;

    private Card[][] grid;

    static int ROWS = 4;
    static int COLS = 4;

    private Card firstCard = null;
    private Card secondCard = null;
    private boolean isChecking = false;

    
    
    
    public GameGUI() {

        frame = new JFrame("Card matching game");

        header = new JPanel();
        center = new JPanel();
        footer = new JPanel();

        title = new JLabel("Card memorizing game");

        moves = new ValueLabel("Moves: ");
        matches = new ValueLabel("Matches: ");

        grid = new Card[ROWS][COLS];



    }


    public void setGUI() {

        Random rand = new Random();

        center.setLayout(new GridLayout(ROWS, COLS));

        center.setBackground(Color.gray);

        int k = 0;

        while (k < ROWS * COLS / 2) {
            int rRow = rand.nextInt(ROWS);
            int rCol = rand.nextInt(COLS);
            int n = 0;

            if (grid[rRow][rCol] == null) {
                Card card = new Card(k, this);
                grid[rRow][rCol] = card;                
                k++;

                while (n == 0) {

                    int rRow1 = rand.nextInt(ROWS);
                    int rCol1 = rand.nextInt(COLS);

                    if (grid[rRow1][rCol1] == null) {

                        grid[rRow1][rCol1] = card.createCopy();

                        n = 1;

                    }
                }
            }
        
        
        }

        for (Card[] s : grid) {
            for (Card card : s) {
                center.add(card);
            }
        }

        header.add(title);

        footer.add(moves);
        footer.add(matches);

        frame.add(header, BorderLayout.NORTH);

        frame.add(center, BorderLayout.CENTER);

        frame.add(footer, BorderLayout.SOUTH);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 400);
        frame.setVisible(true);

    }

    public void checkMark(Card card) {



        if (isChecking || card.isRevealed()) { return; }

        card.reveal();

        if (firstCard == null) {
            firstCard = card;
        } else if (secondCard == null) {
            secondCard = card;
            checkMatch();
        }


    }

    public void checkMatch() {

        isChecking = true;
        moves.increment();
        moves.updateText();


        if (firstCard.getId() == secondCard.getId()) {
            firstCard.setEnabled(false);
            secondCard.setEnabled(false);
            resetSelection();;
            matches.increment();
            matches.updateText();
            isChecking = false;
        } else {
            // No match: hide after short delay
            Timer timer = new Timer(800, e -> {
                firstCard.hideCard();
                secondCard.hideCard();
                resetSelection();
                isChecking = false;
            });
            timer.setRepeats(false);
            timer.start();
        }
    }



    public void resetSelection() {
        firstCard = null;
        secondCard = null;
    }


    @Override public void mousePressed(MouseEvent e) {
    }

    @Override public void mouseReleased( MouseEvent e) {

     }

    @Override public void mouseClicked( MouseEvent e) {

     }



    @Override public void mouseEntered( MouseEvent e) { }
    @Override public void mouseExited( MouseEvent e) { }


    public static void main(String[] args) {
        GameGUI g = new GameGUI();
        
        g.setGUI();
    }

}