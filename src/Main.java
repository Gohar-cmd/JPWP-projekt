import javax.swing.*;
import java.awt.*;

public class Main extends JFrame {

    public Main() {
        super("Panaceum");

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(31, 58, 95));

        JLabel title = new JLabel("PANACEUM");
        title.setFont(new Font("Arial", Font.BOLD, 56));
        title.setForeground(Color.WHITE);
        title.setAlignmentX(CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("Symulator szpitalnego oddziału ratunkowego");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 24));
        subtitle.setForeground(new Color(255, 215, 0));
        subtitle.setAlignmentX(CENTER_ALIGNMENT);

        panel.add(Box.createVerticalStrut(30));
        panel.add(title);
        panel.add(Box.createVerticalStrut(5));
        panel.add(subtitle);
        panel.add(Box.createVerticalGlue());
        add(panel);

        getContentPane().setPreferredSize(new Dimension(1000, 700));
        pack();
        setResizable(false);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    public static void main(String args [] ) {
        SwingUtilities.invokeLater(() -> new Main().setVisible(true));
    }
}