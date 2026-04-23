package UI;

import Test1.Block;
import Test1.Board;
import Test1.UnblockAStar;
import Test1.TrangThai;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class PlayPanel extends JPanel {
    private Image bgImage;
    private Image imgRed, imgH2, imgH3, imgV2, imgV3;

    private int currentMoves = 0;
    private int currentLevel = 1;
    private String currentPack = "EASY";

    private Board board;
    private GameFrame frame;
    private GameButton btnMusic;

    private Timer autoTimer;
    private List<TrangThai> autoPath;
    private int autoIndex;

    private int cellSize = 43;
    private int boardX, boardY;

    // drag
    private Block selectedBlock = null;
    private int lastX, lastY;

    // undo
    private Stack<List<Block>> history = new Stack<>();

    // setting
    private JPanel pauseOverlay;

    public PlayPanel(GameFrame frame) {
        this.frame = frame;

        bgImage = new ImageIcon("res/background4.png").getImage();
        imgRed = new ImageIcon("res/block_red.png").getImage();
        imgH2 = new ImageIcon("res/block_h2.png").getImage();
        imgH3 = new ImageIcon("res/block_h3.png").getImage();
        imgV2 = new ImageIcon("res/block_v2.png").getImage();
        imgV3 = new ImageIcon("res/block_v3.png").getImage();

        setLayout(null);

        setupPauseOverlay();
        setupButtons();
        setupMouse();
    }

    private void setupButtons() {
        int btnWidth = 50, btnHeight = 50, bottomY = 450, spacing = 20;
        int totalWidth = (btnWidth * 4) + (spacing * 3);
        int startX = (625 - totalWidth) / 2;

        // setting
        GameButton btnPause = new GameButton("res/btn_pause.png");
        btnPause.setBounds(startX, bottomY, btnWidth, btnHeight);
        btnPause.addActionListener(e -> showPauseMenu());
        add(btnPause);

        // reset
        GameButton btnReset = new GameButton("res/btn_reset.png");
        btnReset.setBounds(startX + (btnWidth + spacing), bottomY, btnWidth, btnHeight);
        //btnReset.addActionListener(e -> loadLevel(currentPack, currentLevel););
        btnReset.addActionListener(e -> {
            if (autoTimer != null) autoTimer.stop();
            loadLevel(currentPack, currentLevel);
        });
        add(btnReset);

        // undo
        GameButton btnUndo = new GameButton("res/btn_undo.png");
        btnUndo.setBounds(startX + (btnWidth + spacing) * 2, bottomY, btnWidth, btnHeight);
        btnUndo.addActionListener(e -> undoMove());
        add(btnUndo);

        // hint
        GameButton btnHint = new GameButton("res/btn_hint.png");
        btnHint.setBounds(startX + (btnWidth + spacing) * 3, bottomY, btnWidth, btnHeight);
        btnHint.addActionListener(e -> autoSolve());
        add(btnHint);
    }

    private void setupPauseOverlay() {
        pauseOverlay = new JPanel();
        pauseOverlay.setBounds(160, 80, 300, 300); 
        pauseOverlay.setBackground(Color.WHITE);
        pauseOverlay.setLayout(null);
        pauseOverlay.setVisible(false);

        pauseOverlay.setBorder(BorderFactory.createLineBorder(new Color(101, 67, 33), 5));

        GameButton btnCont = new GameButton("res/btn_continue.png");
        btnCont.setBounds(50, 40, 200, 50);
        btnCont.addActionListener(e -> pauseOverlay.setVisible(false));
        pauseOverlay.add(btnCont);

        btnMusic = new GameButton(
            frame.isMusicOn() ? "res/sound_on.png" : "res/sound_off.png"
        );
        btnMusic.setBounds(50, 110, 200, 50);

        btnMusic.addActionListener(e -> {
            boolean newState = !frame.isMusicOn();
            frame.setMusicOn(newState);

            if (newState) {
                SoundManager.playMusic("res/music.wav");
            } else {
                SoundManager.stopMusic();
            }

            btnMusic.setImage(newState ? "res/sound_on.png" : "res/sound_off.png");
        });
        pauseOverlay.add(btnMusic);

        GameButton btnBack = new GameButton("res/btn_back_pack.png");
        btnBack.setBounds(50, 180, 200, 50);
        //btnHint.addActionListener(e -> showHint());
        btnBack.addActionListener(e -> frame.goBackToLevelSelect());
        pauseOverlay.add(btnBack);

        add(pauseOverlay);
        setComponentZOrder(pauseOverlay, 0);
    }

    private void showPauseMenu() {
        pauseOverlay.setVisible(true);

        if (autoTimer != null && autoTimer.isRunning()) {
            autoTimer.stop();
        }
        btnMusic.setImage(
            frame.isMusicOn() ? "res/sound_on.png" : "res/sound_off.png"
        );
    }

    private void saveState() {
        List<Block> copy = new ArrayList<>();
        for (Block b : board.getBlocks()) {
            copy.add(new Block(b.col, b.row, b.length, b.isH, b.isRed)); 
        }
        history.push(copy);
    }

    private void undoMove() {
        if (history.isEmpty()) return;

        List<Block> prev = history.pop();
        board.setBlocks(prev);
        repaint();
    }

    private void setupMouse() {
        addMouseListener(new MouseAdapter() {
            public void mousePressed(MouseEvent e) {
                if (board == null) return;
                if (autoTimer != null && autoTimer.isRunning()) return;
                int col = (e.getX() - boardX) / cellSize;
                int row = (e.getY() - boardY) / cellSize;
                selectedBlock = null;             
                for (Block b : board.getBlocks()) {
                    if (b.isH) {
                        if (row == b.row && col >= b.col && col < b.col + b.length)
                            selectedBlock = b;
                    } else {
                        if (col == b.col && row >= b.row && row < b.row + b.length)
                            selectedBlock = b;
                    }
                }
                lastX = e.getX();
                lastY = e.getY();
            }
        });

        addMouseMotionListener(new MouseMotionAdapter() {
            public void mouseDragged(MouseEvent e) {
                if (selectedBlock == null || board == null) return;
                if (autoTimer != null && autoTimer.isRunning()) return;
                int dx = e.getX() - lastX;
                int dy = e.getY() - lastY;
                boolean moved = false;
                if (selectedBlock.isH) {
                    if (dx > cellSize) {
                        saveState();  
                        moved = board.moveBlock(selectedBlock, 1);
                        if (!moved) history.pop(); 
                        lastX = e.getX();
                    } else if (dx < -cellSize) {
                        saveState();
                        moved = board.moveBlock(selectedBlock, -1);
                        if (!moved) history.pop();
                        lastX = e.getX();
                    }
                } else {
                    if (dy > cellSize) {
                        saveState();
                        moved = board.moveBlock(selectedBlock, 1);
                        if (!moved) history.pop();
                        lastY = e.getY();
                    } else if (dy < -cellSize) {
                        saveState();
                        moved = board.moveBlock(selectedBlock, -1);
                        if (!moved) history.pop();
                        lastY = e.getY();
                    }
                }

                if (moved) {
                    currentMoves++;
                    repaint();
                    if (board.isWin()) {
                        frame.showWin(currentPack, currentLevel, currentMoves);
                    }
                }
            }
        });
    }

    public void loadLevel(String pack, int level) {
        this.currentPack = pack;
        this.currentLevel = level;
        this.currentMoves = 0;
        history.clear();

        board = new Board();
        board.setBlocks(LevelData.getLevel(pack, level));

        if (pauseOverlay != null) {
            pauseOverlay.setVisible(false);
        }

        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (bgImage != null)
            g.drawImage(bgImage, 0, 0, getWidth(), getHeight(), this);

        int boardSize = cellSize * 6;

        boardX = (625 - boardSize) / 2;
        boardY = 130;

        Graphics2D g2 = (Graphics2D) g;

        // khung
        g2.setColor(new Color(101, 67, 33));
        g2.fillRoundRect(boardX - 12, boardY - 12, boardSize + 24, boardSize + 24, 20, 20);

        // nền
        g2.setColor(new Color(222, 184, 135));
        g2.fillRoundRect(boardX, boardY, boardSize, boardSize, 10, 10);

        // grid
        g2.setColor(new Color(160, 82, 45, 80));
        for (int i = 0; i <= 6; i++) {
            g2.drawLine(boardX + i * cellSize, boardY, boardX + i * cellSize, boardY + boardSize);
            g2.drawLine(boardX, boardY + i * cellSize, boardX + boardSize, boardY + i * cellSize);
        }

        // cửa
        g2.setColor(new Color(255, 255, 255, 180));
        g2.fillRoundRect(boardX + boardSize - 2, boardY + 2 * cellSize, 18, cellSize, 8, 8);

        // block
        if (board != null) {
            for (Block b : board.getBlocks()) {
                drawBlock(g, b);
            }
        }
    }

    private void drawBlock(Graphics g, Block b) {
        int p = 3;

        int x = boardX + b.col * cellSize + p;
        int y = boardY + b.row * cellSize + p;
        int w = b.isH ? (b.length * cellSize - 2 * p) : (cellSize - 2 * p);
        int h = b.isH ? (cellSize - 2 * p) : (b.length * cellSize - 2 * p);

        Image img = null;
        if (b.isRed) img = imgRed;
        else if (b.isH) img = (b.length == 2) ? imgH2 : imgH3;
        else img = (b.length == 2) ? imgV2 : imgV3;

        g.drawImage(img, x, y, w, h, this);
    }

    private void autoSolve() {
        if (board == null) return;

        TrangThai start = new TrangThai(board.getBlocks());
        autoPath = UnblockAStar.giaiQuyet(start);

        if (autoPath == null || autoPath.size() < 2) return;

        autoIndex = 1;

        if (autoTimer != null && autoTimer.isRunning()) {
            autoTimer.stop();
        }

        autoTimer = new Timer(400, e -> { 
            if (autoIndex >= autoPath.size()) {
                autoTimer.stop();

                frame.showWin(currentPack, currentLevel, currentMoves);
                return;
            }

            TrangThai next = autoPath.get(autoIndex++);
            board.setBlocks(next.getBlocks());

            repaint();
        });

        autoTimer.start();
    }

   /*  private void showHint() {
        if (board == null) return;

        TrangThai start = new TrangThai(board.getBlocks());
        List<TrangThai> path = UnblockAStar.giaiQuyet(start);

        if (path == null || path.size() < 2) return;

        TrangThai next = path.get(1);

        board.setBlocks(next.blocks);
        repaint();
    }*/
}