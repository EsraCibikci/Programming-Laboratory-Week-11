package lightpanel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LightPanel extends JPanel {

    public void restartCycle() {
        currentLight = "RED";
        seconds = 0;
        timer.restart();
        repaint();
    }

    private String currentLight = "RED";
    private int seconds = 0;
    private Timer timer;

    public LightPanel() {
        timer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                seconds++;
                repaint();
                if (currentLight.equals("RED") && seconds == 10) {
                    currentLight = "YELLOW";
                    seconds = 0;
                    repaint();
                } else if (currentLight.equals("YELLOW") && seconds == 3) {
                    currentLight = "GREEN";
                    seconds = 0;
                    repaint();
                } else if (currentLight.equals("GREEN") && seconds == 7) {
                    currentLight = "RED";
                    seconds = 0;
                    repaint();

                }
            }
        });
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setColor(Color.DARK_GRAY);
        g.fillRect(230, 100, 70, 200);

        if (currentLight.equals("RED")) {
            g.setColor(Color.RED);
        } else {
            g.setColor(Color.RED.darker().darker());
        }
        g.fillOval(250, 110, 30, 30);

        if (currentLight.equals("YELLOW")) {
            g.setColor(Color.YELLOW);
        } else {
            g.setColor(Color.YELLOW.darker().darker());
        }
        g.fillOval(250, 180, 30, 30);

        if (currentLight.equals("GREEN")) {
            g.setColor(Color.GREEN);
        } else {
            g.setColor(Color.green.darker().darker());
        }
        g.fillOval(250, 250, 30, 30);

        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 16));
        g.drawString("Light: " + currentLight + " |Seconds:" + seconds, 180, 80);
    }

    public static void main(String[] args) {
        LightPanel panel = new LightPanel();

        JButton restartBtn = new JButton("Restart");
        restartBtn.addActionListener((e) -> {
            panel.restartCycle();
        });

        JFrame f = new JFrame("Traffic Light");
        f.setSize(600, 600);
        f.add(panel, BorderLayout.CENTER);
        f.add(restartBtn, BorderLayout.SOUTH);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }

}
