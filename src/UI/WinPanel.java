package UI;

import javax.swing.*;
import java.awt.*;

public class WinPanel extends JPanel {
    private Image bgImage;
    private int completedLevel;
    private GameButton btnNext;

    public WinPanel(GameFrame frame) {
        bgImage = new ImageIcon("res/background5.png").getImage();
        setLayout(null);

        int btnWidth = 50;
        int btnHeight = 50;
        int bottomY = 400;
        int spacing = 30;
        int totalWidth = (btnWidth * 3) + (spacing * 2);
        int startX = (600 - totalWidth) / 2;

        // Home
        GameButton btnHome = new GameButton("res/btn_home.png");
        btnHome.setBounds(startX, bottomY, btnWidth, btnHeight);
        btnHome.addActionListener(e -> frame.switchScreen("MENU"));
        add(btnHome);

        // Chơi lại màn vừa thắng
        GameButton btnReset = new GameButton("res/btn_reset.png");
        btnReset.setBounds(startX + (btnWidth + spacing), bottomY, btnWidth, btnHeight);
        btnReset.addActionListener(e ->
            frame.loadAndStartLevel(frame.getCurrentPack(), completedLevel)
        );
        add(btnReset);

        // Màn tiếp theo
        btnNext = new GameButton("res/btn_next.png");
        btnNext.setBounds(startX + (btnWidth + spacing) * 2, bottomY, btnWidth, btnHeight);

        btnNext.addActionListener(e -> {
            if (completedLevel < 9) {
                frame.loadAndStartLevel(
                    frame.getCurrentPack(),
                    completedLevel + 1
                );
            } else {
                JOptionPane.showMessageDialog(
                    this,
                    "Chúc mừng! Bạn đã hoàn thành tất cả các màn."
                );
                frame.showLevelPack(frame.getCurrentPack());
            }
        });

        add(btnNext);
    }

    public void setCompletedLevel(int level) {
        completedLevel = level;
        btnNext.setVisible(level < 9);
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(
            RenderingHints.KEY_ANTIALIASING,
            RenderingHints.VALUE_ANTIALIAS_ON
        );

        if (bgImage != null) {
            g2d.drawImage(bgImage, 0, 0, getWidth(), getHeight(), this);
        }
    }
}