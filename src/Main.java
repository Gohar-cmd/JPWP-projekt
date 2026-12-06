import javax.swing.*;
import java.awt.*;


public class Main extends JFrame {

    private JTextField nameField = new JTextField("Doktor", 12);
    private JComboBox<String> levelBox = new JComboBox<String>();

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

        //nazwa gracza
        panel.add(Box.createVerticalStrut(50));
        JPanel namePanel = new JPanel();
        namePanel.setOpaque(false);
        JLabel nameLabel = new JLabel("Imię lekarza:");
        nameLabel.setFont(new Font("Arial", Font.BOLD, 22));
        nameLabel.setForeground(Color.WHITE);
        nameField.setFont(new Font("Arial", Font.PLAIN, 22));
        namePanel.add(nameLabel);
        namePanel.add(nameField);
        namePanel.setMaximumSize(namePanel.getPreferredSize());
        panel.add(namePanel);

        //poziom trudności
        JPanel levelPanel = new JPanel();
        levelPanel.setOpaque(false);
        JLabel levelLabel = new JLabel("Poziom trudności:");
        levelLabel.setFont(new Font("Arial", Font.BOLD, 22));
        levelLabel.setForeground(Color.WHITE);
        levelBox.addItem("Łatwy");
        levelBox.addItem("Normalny");
        levelBox.addItem("Trudny");
        levelBox.setSelectedIndex(1);
        levelBox.setFont(new Font("Arial", Font.PLAIN, 22));
        levelPanel.add(levelLabel);
        levelPanel.add(levelBox);
        levelPanel.setMaximumSize(levelPanel.getPreferredSize());
        panel.add(levelPanel);

        // start
        panel.add(Box.createVerticalStrut(60));
        JButton start = new JButton("START");
        start.setFont(new Font("Arial", Font.BOLD, 22));
        start.setBackground(new Color(246, 118, 118));
        start.setForeground(Color.BLACK);
        start.setFocusPainted(false);
        start.setAlignmentX(CENTER_ALIGNMENT);
        start.addActionListener(e -> showScreen(new GamePanel(this)));
        panel.add(start);
        panel.add(Box.createVerticalGlue());
        add(panel);
        getContentPane().setPreferredSize(new Dimension(1000, 700));
        pack();
        setResizable(false);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }



    private Container menuScreen;

    public void showScreen(JPanel screen) {
        if (menuScreen == null) {
            menuScreen = getContentPane();
        }
        setContentPane(screen);
        revalidate();
        repaint();
        screen.requestFocusInWindow();
    }

    public void showMenu() {
        if (menuScreen != null) {
            setContentPane(menuScreen);
            revalidate();
            repaint();
        }
    }


    public String getPlayerName() {
        String name = nameField.getText().trim();
        if (name.isEmpty()) {
            return "Doktor";
        }
        return name;
    }

    public String getLevelName() {
        return (String) levelBox.getSelectedItem();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().setVisible(true));
    }
}