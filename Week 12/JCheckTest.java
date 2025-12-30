import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;

import javax.swing.*;

public class JCheckTest {

    public static void main(String[] args) {
        new RadioDemo();
    }
    
}

class RadioDemo extends JFrame{

    JTextField t1,t2;
    JButton b;
    JRadioButton r1,r2;
    JLabel l;
    JCheckBox c1,c2,c3,c4,c5,c6;

    public RadioDemo()
    {
        t1 = new JTextField(10);
        // t2 = new JTextField(10);
        b = new JButton("Ok");
        r1 = new JRadioButton("Male?");
        r2 = new JRadioButton("Female?");
        l = new JLabel("Greeting");
        c1 = new JCheckBox("Watching Movies.");
        c2 = new JCheckBox("Watching Cricket Matches.");
        c3 = new JCheckBox("Learning new skills.");
        c4 = new JCheckBox("Dancing.");
        c5 = new JCheckBox("Singing.");
        c6 = new JCheckBox("Cooking.");

        ButtonGroup bg = new ButtonGroup();
        bg.add(r1);
        bg.add(r2);

        add(t1);
        // add(t2);
        add(b);
        add(r1);
        add(r2);
        add(l);

        c1.addItemListener(new ItemListener() 
        {
            public void itemStateChanged(ItemEvent e)
            {
                System.out.println("Movie nurd.");
            }
        });
        

        b.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){

                String name = t1.getText();

                if(r1.isSelected())
                {
                    name = "Nice to have you Mr. " + name;
                    add(c1);
                    add(c2);
                    add(c3);
                }
                else
                {
                    name = "Nice to have you Mrs. " + name;
                    add(c4);
                    add(c5);
                    add(c6);
                };

                if (c1.isSelected()) {
                    name = name + " Watching Movies.";
                }

                if (c2.isSelected()) {
                    name = name + " Watching Cricket Matches.";
                }

                if (c3.isSelected()) {
                    name = name + " Learning new skills.";
                }

                if (c4.isSelected()) {
                    name = name + " Dancer.";
                }

                if (c5.isSelected()) {
                    name = name + " Singer.";
                }

                if (c6.isSelected()) {
                    name = name + " Cooking.";
                }

                l.setText(name);
            }
        });

        setLayout(new FlowLayout());
        setVisible(true);
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}

