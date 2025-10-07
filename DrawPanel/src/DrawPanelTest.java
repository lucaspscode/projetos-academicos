import javax.swing.JFrame;

public class DrawPanelTest {
    public static void main(String[] args) throws Exception {
        
        
        DrawPanel panel = new DrawPanel();

        JFrame app = new JFrame();

        app.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        app.add(panel);

        app.setSize(1000, 1000);

        app.setVisible(true);
        
    }
}
