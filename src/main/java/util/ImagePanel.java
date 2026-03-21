
package util;


import java.awt.Graphics;
import java.awt.Image;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.JPanel;

public class ImagePanel extends JPanel {

    private Image backgroundImage;

    // Constructor để truyền đường dẫn ảnh vào
    public ImagePanel(String imagePath) {
        try {
            
            
            
            backgroundImage = ImageIO.read(getClass().getResource(imagePath));
        } catch (IOException e) {
            System.err.println("Không thể tải ảnh nền: " + imagePath);
            e.printStackTrace();
            
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g); 
        if (backgroundImage != null) {
           
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
            
         
        }
    }
}
