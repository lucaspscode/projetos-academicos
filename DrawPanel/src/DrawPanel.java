
import java.awt.Graphics;
import javax.swing.JPanel;

public class DrawPanel extends JPanel {

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        int height = this.getHeight();
        int width = this.getWidth();

        int x1 = 0, y1 = 0,
        x2 = 0, y2 = height;
        
        while (y1 < height) {
            g.drawLine(x1, y1, x2, y2);
            y1+=80;                 
            x2+=80;                
        }        
    }
}