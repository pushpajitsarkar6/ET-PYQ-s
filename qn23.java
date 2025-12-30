import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

class ButtonDemo extends JFrame implements ActionListener {
    JButton btnPlay, btnPause;
    JLabel label;
    JPanel p1, p2;
    public ButtonDemo() {
        p1 = new JPanel();
        p2 = new JPanel();

        btnPlay = new JButton("Play");
        btnPause = new JButton("Pause");
        label = new JLabel("Click a button");

        p1.add(btnPlay);
        p1.add(btnPause);
        p2.add(label);

        add(p1, "Center");
        add(p2, "South");

        btnPlay.setActionCommand("Play");
        btnPause.setActionCommand("Pause");
        btnPlay.addActionListener(this);
        btnPause.addActionListener(this);
        setSize(300, 150);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        // CODE SEGMENT

        if (e.getActionCommand().equals("Play"))
            label.setText("Playing content");
        else if (e.getActionCommand().equals("Pause"))
            label.setText("Content paused");

        if (e.getSource().equals(btnPlay))
            label.setText("Playing content");
        else if (e.getSource().equals(btnPause))
            label.setText("Content paused");

    }
}

public class qn23 {
    public static void main(String[] args) {
        new ButtonDemo();
    }
}

