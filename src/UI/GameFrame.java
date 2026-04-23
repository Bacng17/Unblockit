package UI;

import javax.swing.*;
import java.awt.*;

public class GameFrame extends JFrame {
    private CardLayout cardLayout;
    private JPanel mainContainer;

    private PlayPanel playPanel;
    private WinPanel winPanel;
    private LevelPackPanel levelPackPanel;

    private boolean musicOn = true;
    private String currentPack = "EASY";

    public boolean isMusicOn() {
        return musicOn;
    }

    public String getCurrentPack() {
        return currentPack;
    }

    public void setMusicOn(boolean state) {
        this.musicOn = state;

        if (state) {
            SoundManager.playMusic("res/music.wav");
        } else {
            SoundManager.stopMusic();
        }
    }

    public GameFrame() {
        setTitle("UnblockIT");
        setSize(625, 625);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        cardLayout = new CardLayout();
        mainContainer = new JPanel(cardLayout);

        MenuPanel menuPanel = new MenuPanel(this);
        LevelSelectPanel levelSelectPanel = new LevelSelectPanel(this);
        levelPackPanel = new LevelPackPanel(this);
        playPanel = new PlayPanel(this);
        winPanel = new WinPanel(this);
        
        mainContainer.add(menuPanel, "MENU");
        mainContainer.add(levelSelectPanel, "LEVEL_SELECT");
        mainContainer.add(levelPackPanel, "LEVEL_PACK");
        mainContainer.add(playPanel, "PLAY");
        mainContainer.add(winPanel, "WIN");

        add(mainContainer);
        setMusicOn(true); 
        setVisible(true);
    }

    public void switchScreen(String screenName) {
        if (screenName.equals("LEVEL_PACK")) {
            levelPackPanel.refresh();
        }

        if (screenName.equals("LEVEL_SELECT")) {
            refreshLevelSelect();
            return;
        }

        cardLayout.show(mainContainer, screenName);
    }

    public void loadAndStartLevel(String pack, int level) {
        currentPack = pack;
        playPanel.loadLevel(pack, level);
        switchScreen("PLAY");
    }

    public void showWin(String pack, int level, int moves) {
        LevelData.unlock(pack, level + 1);
        winPanel.setCompletedLevel(level);
        switchScreen("WIN");
    }

    public void showWinScreen(int level) {
        winPanel.setCompletedLevel(level);
        switchScreen("WIN");
    }

    public void showLevelPack(String pack) {
        levelPackPanel.setPack(pack);
        levelPackPanel.refresh();
        cardLayout.show(mainContainer, "LEVEL_PACK");
    }

    public void refreshLevelSelect() {
        cardLayout.show(mainContainer, "LEVEL_SELECT");

        Component[] components = mainContainer.getComponents();
        for (Component c : components) {
            if (c instanceof LevelSelectPanel) {
                ((LevelSelectPanel) c).refresh();
                break;
            }
        }
    }

    public void goBackToLevelSelect() {
        refreshLevelSelect();
    }

    public void refreshAfterWin() {
        refreshLevelSelect();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(GameFrame::new);
    }
}