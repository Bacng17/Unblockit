package UI;

import javax.swing.*;
import java.awt.*;

public class LevelSelectPanel extends JPanel {
    private Image bgImage;

    public LevelSelectPanel(GameFrame frame) {
        bgImage = new ImageIcon("res/background2.png").getImage();
        setLayout(null);

        GameButton btnExit = new GameButton("res/btn_exit2.png");
        btnExit.setBounds(20, 20, 40, 40);
        btnExit.addActionListener(e -> frame.switchScreen("MENU"));
        add(btnExit);

        int btnWidth  = 200;
        int btnHeight = 60;
        int startX    = (600 - btnWidth) / 2;

        GameButton btnEasy = new GameButton("res/btn_easy.png");
        btnEasy.setBounds(startX, 180, btnWidth, btnHeight);
        btnEasy.addActionListener(e -> {
            System.out.println(">>> Click EASY");   
            frame.showLevelPack("EASY");
        });
        add(btnEasy);

        GameButton btnMedium = new GameButton("res/btn_medium.png");
        btnMedium.setBounds(startX, 260, btnWidth, btnHeight);
        btnMedium.addActionListener(e -> {
            System.out.println(">>> Click MEDIUM");
            frame.showLevelPack("MEDIUM");
        });
        add(btnMedium);

        GameButton btnHard = new GameButton("res/btn_hard.png");
        btnHard.setBounds(startX, 340, btnWidth, btnHeight);
        btnHard.addActionListener(e -> {
            System.out.println(">>> Click HARD");
            frame.showLevelPack("HARD");
        });
        add(btnHard);

        revalidate();
        repaint();
    }

    public void refresh() {
        revalidate();
        repaint();
        System.out.println("LevelSelectPanel đã refresh - cập nhật unlock");
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        if (bgImage != null) {
            g2d.drawImage(bgImage, 0, 0, getWidth(), getHeight(), this);
        } else {
            g2d.setColor(Color.BLACK);
            g2d.fillRect(0, 0, getWidth(), getHeight());
            g2d.setColor(Color.WHITE);
            g2d.drawString("LỖI: Không tìm thấy res/background2.png", 50, 50);
        }
    }
}