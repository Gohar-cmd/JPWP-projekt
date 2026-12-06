import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class GamePanel extends JPanel implements KeyListener {

    private Main main;
    private String playerName;
    private String levelName;
    private int x = 480;
    private int y = 330;
    private static final int SIZE = 40;
    private static final int STEP = 10;

    public GamePanel(Main main) {
        this.main = main;
        this.playerName = main.getPlayerName();
        this.levelName = main.getLevelName();
        setPreferredSize(new Dimension(1000, 700));
        setBackground(new Color(214, 234, 248));
        setFocusable(true);
        addKeyListener(this);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(new Color(31, 58, 95));
        g.fillRect(0, 0, getWidth(), 45);
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Strzałki - ruch     ESC - menu", 15, 30);
        g.setColor(new Color(255, 215, 0));
        g.drawString("Lekarz: " + playerName + "     Poziom: " + levelName, 520, 30);
        g.setColor(new Color(255, 140, 0));
        g.fillRect(x, y, SIZE, SIZE);
        g.setColor(Color.BLACK);
        g.drawRect(x, y, SIZE, SIZE);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();
        if (key == KeyEvent.VK_LEFT)  x -= STEP;
        if (key == KeyEvent.VK_RIGHT) x += STEP;
        if (key == KeyEvent.VK_UP)    y -= STEP;
        if (key == KeyEvent.VK_DOWN)  y += STEP;
        if (key == KeyEvent.VK_ESCAPE) {
            main.showMenu();
            return;
        }

        x = Math.max(0, Math.min(getWidth() - SIZE, x));
        y = Math.max(45, Math.min(getHeight() - SIZE, y));
        repaint();
    }

    @Override
    public void keyReleased(KeyEvent e) { }

    @Override
    public void keyTyped(KeyEvent e) { }
}
 