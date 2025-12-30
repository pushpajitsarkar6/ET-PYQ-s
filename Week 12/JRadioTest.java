import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

public class JRadioTest {

    public static void main(String[] args) {
        new RadioDemo();
    }
    
}

class RadioDemo extends JFrame{

    JTextField t1,t2;
    JButton b;
    JRadioButton r1,r2;
    JLabel l;
    public RadioDemo()
    {
        t1 = new JTextField(10);
        // t2 = new JTextField(10);
        b = new JButton("Ok");
        r1 = new JRadioButton("Male?");
        r2 = new JRadioButton("Female?");
        l = new JLabel("Greeting");

        ButtonGroup bg = new ButtonGroup();
        bg.add(r1);
        bg.add(r2);

        add(t1);
        // add(t2);
        add(b);
        add(r1);
        add(r2);
        add(l);

        b.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){

                String name = t1.getText();

                if(r1.isSelected())
                {
                    name = "Nice to have you Mr. " + name;
                }
                else
                {
                    name = "Nice to have you Mrs. " + name;
                };
                l.setText(name);
            }
        });

        setLayout(new FlowLayout());
        setVisible(true);
        setSize(200, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
