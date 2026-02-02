 import javax.swing.*;
import java.awt.*;

 public class MyDrawingApp extends JPanel {

    public static void main(String[] args) {
        MyShapes obj1 = new MyShapes();
        JFrame mainFrame = new JFrame();
        mainFrame.setLayout(new BorderLayout());
        mainFrame.setVisible(true);
        mainFrame.setSize(500,500);
        mainFrame.add(obj1);
        obj1.displayOption();
    }

}


