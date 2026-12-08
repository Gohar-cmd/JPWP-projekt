import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;


public class GamePanel extends JPanel implements KeyListener, ActionListener {

    private Main main;
    private String playerName;
    private String levelName;

    // lekarz
    private int x = 480;
    private int y = 310;
    private static final int WIDTH = 40;
    private static final int HEIGHT = 80;
    private static final int SPEED = 4;  // px na klatkę

    // łóżka
    private static final int[][] BEDS = {{90, 120}, {320, 120}, {550, 120}, {780, 120}};
    private static final int BED_L = 120;
    private static final int BED_D = 36;
    private static final int SKEW = 14;  // przesunięcie dla efektu 3D
    private static final int LEGS = 26;


    private boolean left, right, up, down;

    private Timer timer = new Timer(16, this);
    private long startTime = System.currentTimeMillis();
    private int walkFrame = 0;  // do animacji nóg

    public GamePanel(Main main) {
        this.main = main;
        this.playerName = main.getPlayerName();
        this.levelName = main.getLevelName();
        setPreferredSize(new Dimension(1000, 700));
        setBackground(new Color(214, 234, 248));  // podłoga
        setFocusable(true);
        addKeyListener(this);
        timer.start();
    }

    // ruch
    @Override
    public void actionPerformed(ActionEvent e) {
        if (left)  x -= SPEED;
        if (right) x += SPEED;
        if (up)    y -= SPEED;
        if (down)  y += SPEED;

        // limity
        x = Math.max(0, Math.min(getWidth() - WIDTH, x));
        y = Math.max(45, Math.min(getHeight() - HEIGHT, y));

        if (isWalking()) {
            walkFrame++;
        }
        repaint();
    }

    private boolean isWalking() {
        return left || right || up || down;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // pasek
        g.setColor(new Color(31, 58, 95));
        g.fillRect(0, 0, getWidth(), 45);
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Strzałki - ruch     ESC - menu", 15, 30);
        g.setColor(new Color(255, 215, 0));
        g.drawString("Lekarz: " + playerName + "     Poziom: " + levelName, 340, 30);

        // zegar
        long seconds = (System.currentTimeMillis() - startTime) / 1000;
        g.setColor(Color.WHITE);
        g.drawString(String.format("Czas: %02d:%02d", seconds / 60, seconds % 60), 860, 30);

        // łóżka za lekarzem, lekarz, łóżka przed lekarzem
        int feetY = y + HEIGHT;
        for (int[] bed : BEDS) {
            if (bedFloorY(bed) <= feetY) drawBed((Graphics2D) g, bed[0], bed[1]);
        }
        drawDoctor(g);
        for (int[] bed : BEDS) {
            if (bedFloorY(bed) > feetY) drawBed((Graphics2D) g, bed[0], bed[1]);
        }
    }

    private int bedFloorY(int[] bed) {
        return bed[1] + BED_D + 16 + LEGS;
    }

    // łóżko
    private void drawBed(Graphics2D g2, int bx, int by) {
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setStroke(new BasicStroke(2));
        Color metal = new Color(160, 160, 160);
        Color metalDark = new Color(95, 95, 95);
        int front = by + BED_D;
        int bl = bx + 48;  // początek kołdry

        // nóżki i kółka
        g2.setColor(metalDark);
        g2.fillRect(bx + BED_L + SKEW - 8, by + 16, 5, LEGS);
        g2.fillRect(bx + 5, front + 16, 6, LEGS);
        g2.fillRect(bx + BED_L - 11, front + 16, 6, LEGS);
        g2.setColor(new Color(40, 40, 40));
        g2.fillOval(bx + BED_L + SKEW - 11, by + 14 + LEGS, 11, 7);
        g2.fillOval(bx + 2, front + 14 + LEGS, 12, 8);
        g2.fillOval(bx + BED_L - 14, front + 14 + LEGS, 12, 8);

        // zagłówek
        int[] headX = {bx, bx + SKEW, bx + SKEW, bx};
        int[] headY = {front + 16, by + 16, by - 32, front - 32};
        g2.setColor(metalDark);
        g2.fillPolygon(headX, headY, 4);
        g2.setColor(metal);
        g2.drawLine(bx + 2, front - 20, bx + SKEW - 2, by - 20);
        g2.drawLine(bx + 2, front - 6, bx + SKEW - 2, by - 6);
        g2.setColor(Color.BLACK);
        g2.drawPolygon(headX, headY, 4);

        // rama
        g2.setColor(metal);
        g2.fillRect(bx, front + 8, BED_L, 8);
        g2.setColor(metalDark);
        g2.drawRect(bx, front + 8, BED_L, 8);

        // materac
        int[] topX = {bx + SKEW, bx + BED_L + SKEW, bx + BED_L, bx};
        int[] topY = {by, by, front, front};
        g2.setColor(Color.WHITE);
        g2.fillPolygon(topX, topY, 4);
        g2.fillRect(bx, front, BED_L, 8);
        g2.setColor(new Color(150, 150, 150));
        g2.drawPolygon(topX, topY, 4);
        g2.drawRect(bx, front, BED_L, 8);

        // poduszka
        g2.setColor(new Color(235, 235, 235));
        g2.fillRoundRect(bx + 12, by + 6, 28, BED_D - 12, 10, 10);
        g2.setColor(new Color(150, 150, 150));
        g2.drawRoundRect(bx + 12, by + 6, 28, BED_D - 12, 10, 10);

        // kołdra
        int[] blX = {bl + SKEW, bx + BED_L + SKEW, bx + BED_L, bl};
        g2.setColor(new Color(110, 165, 225));
        g2.fillPolygon(blX, topY, 4);
        g2.fillRect(bl, front, bx + BED_L - bl, 10);
        int[] foldX = {bl + SKEW, bl + SKEW + 9, bl + 9, bl};
        g2.setColor(new Color(240, 245, 250));
        g2.fillPolygon(foldX, topY, 4);
        g2.setColor(new Color(60, 110, 170));
        g2.drawPolygon(blX, topY, 4);

        // koniec łożka
        int[] footX = {bx + BED_L, bx + BED_L + SKEW, bx + BED_L + SKEW, bx + BED_L};
        int[] footY = {front + 16, by + 16, by - 12, front - 12};
        g2.setColor(metal);
        g2.fillPolygon(footX, footY, 4);
        g2.setColor(Color.BLACK);
        g2.drawPolygon(footX, footY, 4);
    }

    // lekarz
    private void drawDoctor(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setStroke(new BasicStroke(3));

        int cx = x + WIDTH / 2;

        // nogi
        int swing = 0;
        if (isWalking()) {
            swing = (walkFrame / 8) % 2 == 0 ? 10 : -10;
        }
        g2.setColor(Color.BLACK);
        g2.drawLine(cx, y + 52, cx - 8 + swing, y + HEIGHT);
        g2.drawLine(cx, y + 52, cx + 8 - swing, y + HEIGHT);

        // ręce
        g2.drawLine(cx - 10, y + 28, cx - 18, y + 46);
        g2.drawLine(cx + 10, y + 28, cx + 18, y + 46);

        // fartuch
        g2.setColor(Color.WHITE);
        g2.fillRect(cx - 10, y + 24, 20, 30);
        g2.setColor(Color.BLACK);
        g2.drawRect(cx - 10, y + 24, 20, 30);

        // krzyżyk
        g2.setColor(new Color(40, 140, 230));
        g2.fillRect(cx - 2, y + 38, 4, 12);
        g2.fillRect(cx - 6, y + 42, 12, 4);

        // stetoskop
        g2.setStroke(new BasicStroke(2));
        g2.setColor(new Color(60, 60, 60));
        g2.drawArc(cx - 7, y + 14, 14, 14, 180, 180);  // pętla na szyi
        g2.drawLine(cx - 7, y + 21, cx - 6, y + 31);
        g2.drawLine(cx - 6, y + 31, cx - 9, y + 35);  // rozwidlenie
        g2.drawLine(cx - 6, y + 31, cx - 3, y + 35);
        g2.fillOval(cx - 11, y + 34, 4, 4);  // końcówki do uszu
        g2.fillOval(cx - 5, y + 34, 4, 4);
        g2.drawLine(cx + 7, y + 21, cx + 6, y + 30);
        g2.fillOval(cx + 2, y + 29, 8, 8);  // słuchawka
        g2.setColor(new Color(180, 180, 180));
        g2.fillOval(cx + 4, y + 31, 4, 4);
        g2.setStroke(new BasicStroke(3));

        // głowa
        g2.setColor(new Color(255, 224, 189));
        g2.fillOval(cx - 10, y, 20, 20);
        g2.setColor(Color.BLACK);
        g2.drawOval(cx - 10, y, 20, 20);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();
        if (key == KeyEvent.VK_LEFT)  left = true;
        if (key == KeyEvent.VK_RIGHT) right = true;
        if (key == KeyEvent.VK_UP)    up = true;
        if (key == KeyEvent.VK_DOWN)  down = true;
        if (key == KeyEvent.VK_ESCAPE) {
            timer.stop();
            main.showMenu();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int key = e.getKeyCode();
        if (key == KeyEvent.VK_LEFT)  left = false;
        if (key == KeyEvent.VK_RIGHT) right = false;
        if (key == KeyEvent.VK_UP)    up = false;
        if (key == KeyEvent.VK_DOWN)  down = false;
    }

    @Override
    public void keyTyped(KeyEvent e) { }
}