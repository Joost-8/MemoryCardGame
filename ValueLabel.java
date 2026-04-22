import javax.swing.JLabel;
import java.awt.*;

public class ValueLabel extends JLabel {
    private int value;
    private String text;



    ValueLabel(String text) {
        this.value = 0;
        this.text = text;

        this.setText(text + value);
    }


    public void increment() {
        this.value++;
    }

    public void setValue(int value) {
        this.value = value;
    }

    public void updateText() {
        this.setText(text + value);

    }


}
