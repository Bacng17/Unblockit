package UI;

import javax.swing.*;
import java.awt.*;

public class GameButton extends JButton {

    private Image image;

    public GameButton(String imagePath) {
        setImage(imagePath);

        setContentAreaFilled(false);
        setFocusPainted(false);
        setBorderPainted(false);
        setOpaque(false);                  
        setFocusable(true);
        setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        setEnabled(true);
    }

    public void setImage(String imagePath) {
        this.image = new ImageIcon(imagePath).getImage();
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        if (image != null) {
            Graphics2D g2d = (Graphics2D) g.create();
            g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
            g2d.drawImage(image, 0, 0, getWidth(), getHeight(), this);
            g2d.dispose();
        } else {
            super.paintComponent(g);   
        }
    }
}