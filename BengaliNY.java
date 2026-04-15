import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class BengaliNY extends JPanel {

    int offset = 0;
    float glow = 0;

    class Particle {
        int x, y, dx, dy, life;
        Color color;

        Particle(int x, int y) {
            this.x = x;
            this.y = y;
            this.dx = (int)(Math.random() * 10 - 5);
            this.dy = (int)(Math.random() * 10 - 5);
            this.life = 30;
            this.color = new Color(
                (int)(Math.random() * 255),
                (int)(Math.random() * 255),
                (int)(Math.random() * 255)
            );
        }

        void update() {
            x += dx;
            y += dy;
            life--;
        }
    }

    ArrayList<Particle> particles = new ArrayList<>();

    public BengaliNY() {

        // Animation Timer
        Timer timer = new Timer(40, e -> {
            offset += 4;
            glow += 0.05;

            for (int i = 0; i < particles.size(); i++) {
                particles.get(i).update();
                if (particles.get(i).life <= 0) {
                    particles.remove(i);
                    i--;
                }
            }

            repaint();
        });
        timer.start();

        // Mouse click = fireworks 💥
        addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                for (int i = 0; i < 40; i++) {
                    particles.add(new Particle(e.getX(), e.getY()));
                }
            }
        });
    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;

        // 🌈 Background gradient
        GradientPaint bg = new GradientPaint(
            0, 0, new Color(255, 230, 230),
            getWidth(), getHeight(), new Color(220, 230, 255)
        );
        g2.setPaint(bg);
        g2.fillRect(0, 0, getWidth(), getHeight());

        // 🎴 Card
        g2.setColor(Color.WHITE);
        g2.fillRoundRect(50, 40, 400, 200, 30, 30);

        g2.setColor(Color.LIGHT_GRAY);
        g2.drawRoundRect(50, 40, 400, 200, 30, 30);

        // 🌼 Title
        g2.setFont(new Font("Serif", Font.BOLD, 28));
        g2.setColor(Color.BLACK);
        g2.drawString("Shubho Noboborsho 🌼", 90, 100);

        // 🔵 Blue message
        g2.setFont(new Font("Arial", Font.PLAIN, 16));
        g2.setColor(Color.BLUE);
        g2.drawString("Wishing you happiness, success,", 90, 140);
        g2.drawString("and joy this year! 🎉", 120, 165);

        // ✨ Glow border
        float brightness = (float)(Math.sin(glow) + 1) / 2;
        g2.setColor(new Color(1f, brightness, brightness));

        for (int i = 0; i < getWidth(); i += 20) {
            g2.fillRect((i + offset) % getWidth(), 0, 10, 10);
            g2.fillRect((i + offset) % getWidth(), getHeight() - 10, 10, 10);
        }

        for (int i = 0; i < getHeight(); i += 20) {
            g2.fillRect(0, (i + offset) % getHeight(), 10, 10);
            g2.fillRect(getWidth() - 10, (i + offset) % getHeight(), 10, 10);
        }

        // 🎆 Fireworks particles
        for (Particle p : particles) {
            g2.setColor(p.color);
            g2.fillOval(p.x, p.y, 6, 6);
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Noboborsho Card 🎉");

        BengaliNY panel = new BengaliNY(); // ✅ FIXED
        frame.add(panel);

        frame.setSize(500, 300);
        frame.setLocationRelativeTo(null); // center window 😎
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}