import javax.swing.*;
import java.awt.*;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;

public class TextEvent extends JFrame implements ItemListener {

    List t;

    JButton b1,b2,b3;
    public TextEvent()
    {
        setLayout(new FlowLayout());
        setSize(400,400);
        setVisible(true);
        t = new List();
        t.add("Sanaa");
        t.add("Ibb");
        t.add("Haraz");

        b1 = new JButton();
        b2 = new JButton();
        b3 = new JButton();

        t.addItemListener(this);
        add(t);
        add(b1);
        add(b2);
        add(b3);
    }


    @Override
    public void itemStateChanged(ItemEvent e) {
        b1.setText(t.getSelectedItem());
        b2.setText(t.getSelectedItem());
        b3.setText(t.getSelectedItem());
    }

    public static void main(String[] args) {
        TextEvent obj = new TextEvent();
    }
}
