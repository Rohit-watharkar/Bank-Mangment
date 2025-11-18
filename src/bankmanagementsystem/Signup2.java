package bankmanagementsystem;

import javax.swing.*;
import java.awt.*;

public class Signup2 extends JFrame {
    String first;

    Signup2(String first) {
      super("APPLICATION FORM");


        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/bank.png"));
        Image i2 = i1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        JLabel image = new JLabel(new ImageIcon(i2));
        image.setBounds(150, 5, 100, 100);
        add(image);

      this.first = first;
      JLabel l1 = new JLabel("Page 2:-");
      l1.setFont(new Font("Raleway",Font.BOLD,22));
      l1.setBounds(300,30,600,40);
      add(l1);

      JLabel l2 = new JLabel("Additonal Details");
      l1.setFont(new Font("Raleway",Font.BOLD,22));
      l2.setBounds(300,60,600,40);
      add(l2);

      JLabel l3 = new JLabel("Religion");
      l2.setFont(l1.setFont(new Font("Raleway",Font.BOLD,18)));

        setSize(850, 750);
        setLocation(450,80);
       getContentPane().setBackground(new Color(252,208,76));
        setLayout(null);    // Optional: in case you'll add components
        setVisible(true);   // Needed to display the frame
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  // To close app on exit
    }

    public static void main(String[] args) {
        new Signup2("");
    }
}
