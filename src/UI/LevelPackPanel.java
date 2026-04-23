package UI;

import javax.swing.*;
import java.awt.*;

public class LevelPackPanel extends JPanel {
    private Image bgImage;
    private GameFrame frame;
    private String currentPack = "EASY"; 

    private static final int[] ALL_LEVELS = {1, 2, 3, 4, 5, 6, 7, 8, 9};

    public LevelPackPanel(GameFrame frame) {
        this.frame = frame;
        bgImage = new ImageIcon("res/background3.png").getImage();
        setLayout(null);

        GameButton btnExit = new GameButton("res/btn_exit2.png");
        btnExit.setBounds(20, 20, 40, 40);
        btnExit.addActionListener(e -> frame.switchScreen("LEVEL_SELECT"));
        add(btnExit);

        buildLevelButtons();
    }

    public void setPack(String pack) {
        this.currentPack = pack;
    }

    public void refresh() {
        Component[] comps = getComponents();
        for (Component c : comps) {
            if (c instanceof GameButton && c.getY() != 20) {
                remove(c);
            }
        }
        buildLevelButtons();
        revalidate();
        repaint();
    }

    private void buildLevelButtons() {
        int[] levels = ALL_LEVELS;   

        int btnSize = 70;
        int gap = 30;                 
        int columns = 3;
        int rows = 3;

        int gridWidth = (btnSize * columns) + (gap * (columns - 1));
        int startX = (600 - gridWidth) / 2;
        int startY = 180;          

        for (int idx = 0; idx < levels.length; idx++) {
            int levelNum = levels[idx];
            int col = idx % columns;
            int row = idx / columns;

            int x = startX + col * (btnSize + gap);
            int y = startY + row * (btnSize + gap);

            GameButton btnLevel;
            if (LevelData.isUnlocked(currentPack, levelNum)) {
                int lvl = levelNum;
                btnLevel = new GameButton("res/btn_" + levelNum + ".png");
                btnLevel.addActionListener(e -> frame.loadAndStartLevel(currentPack, lvl));
            } else {
                btnLevel = new GameButton("res/btn_locked.png");
                btnLevel.setEnabled(false);
            }

            btnLevel.setBounds(x, y, btnSize, btnSize);
            add(btnLevel);
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        if (bgImage != null) {
            g2d.drawImage(bgImage, 0, 0, getWidth(), getHeight(), this);
        }
    }
}