import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

public class addGui {

    public static void main(String[] args) {
        new Addition();
    }
}

class Addition extends JFrame{

    JTextField t1, t2;
    JButton b;
    JLabel l;

    public Addition() {

        t1 = new JTextField(10);
        t2 = new JTextField(10);
        b = new JButton("OK");
        l = new JLabel("Result : ");

        add(t1);
        add(t2);
        add(b);
        add(l);

        // ActionListener al = new ActionListener() {       // Creating Anonymous Class of ActionListener
        //     public void actionPerformed(ActionEvent ae)
        //     {
        //         int num1 = Integer.parseInt(t1.getText());
        //         int num2 = Integer.parseInt(t2.getText());
        //         int sum = num1 + num2;

        //         l.setText("Result : " + sum);
        //     }
        // };

        b.addActionListener( ae ->     // with Lambda Expression
            {
                int num1 = Integer.parseInt(t1.getText());
                int num2 = Integer.parseInt(t2.getText());
                int sum = num1 + num2;

                l.setText("Result : " + sum);
            }
        );

        setLayout(new FlowLayout());
        setVisible(true);
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
