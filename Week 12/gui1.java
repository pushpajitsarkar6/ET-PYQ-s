import javax.swing.JFrame;
import javax.swing.JLabel;
import java.awt.FlowLayout;

public class gui1 {
    public static void main(String[] args) {
        
        abc obj = new abc();

    }
}

class abc extends JFrame
{
    public abc()
    {
        JLabel l = new JLabel("Hello World!");
        JLabel l1 = new JLabel("Welcome Deep!");
        add(l);
        add(l1);

        setLayout(new FlowLayout());
        setVisible(true);
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
