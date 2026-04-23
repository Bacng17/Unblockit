package UI;

import javax.swing.*;
import java.awt.*;

public class MenuPanel extends JPanel {
    private Image bgImage;
    private GameButton btnSound;
    private GameFrame frame;

    public MenuPanel(GameFrame frame) {
        this.frame = frame;

        bgImage = new ImageIcon("res/background.png").getImage();
        setLayout(null);

        int btnWidth = 270;
        int btnHeight = 60;
        int startX = 170;

        GameButton btnPlay = new GameButton("res/btn_play.png");
        btnPlay.setBounds(startX, 180, btnWidth, btnHeight);
        btnPlay.addActionListener(e -> frame.switchScreen("LEVEL_SELECT"));

        btnSound = new GameButton(getSoundIcon());
        btnSound.setBounds(startX, 260, btnWidth, btnHeight);

        btnSound.addActionListener(e -> {
            boolean newState = !frame.isMusicOn();
            frame.setMusicOn(newState);

            btnSound.setImage(getSoundIcon());
        });

        GameButton btnHelp = new GameButton("res/btn_help.png");
        btnHelp.setBounds(startX, 340, btnWidth, btnHeight);
        btnHelp.addActionListener(e -> {
            JOptionPane.showMessageDialog(this,
                    "Luật chơi UnblockIT:\nGiải phóng khối màu đỏ ra khỏi bàn cờ bằng cách trượt các khối khác.",
                    "Hướng dẫn", JOptionPane.INFORMATION_MESSAGE);
        });

        GameButton btnExit = new GameButton("res/btn_exit.png");
        btnExit.setBounds(startX, 420, btnWidth, btnHeight);
        btnExit.addActionListener(e -> System.exit(0));

        add(btnPlay);
        add(btnSound);
        add(btnHelp);
        add(btnExit);
    }

    private String getSoundIcon() {
        return frame.isMusicOn() ? "res/sound_on.png" : "res/sound_off.png";
    }

    public void refresh() {
        btnSound.setImage(getSoundIcon());
    }

    @Override
    public void setVisible(boolean aFlag) {
        super.setVisible(aFlag);

        if (aFlag) {
            btnSound.setImage(
                frame.isMusicOn() ? "res/sound_on.png" : "res/sound_off.png"
            );
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        if (bgImage != null) {
            g2d.drawImage(bgImage, 0, 0, getWidth(), getHeight(), this);
        }
    }
}