package routineapp;

import java.awt.*;
import java.awt.geom.Arc2D;
import java.awt.geom.Ellipse2D;
import javax.swing.JPanel;

public class myclass extends JPanel {

    int progress = 0;

    public void update_progress(int progress_value) {
        progress = progress_value;
    }

    @Override
    public void paint(Graphics g) {

        super.paint(g);

        Graphics2D g2 = (Graphics2D) g;

        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
        );

        g2.translate(this.getWidth() / 2, this.getHeight() / 2);

        g2.rotate(Math.toRadians(270));

        Arc2D.Float arc = new Arc2D.Float(Arc2D.PIE);

        Ellipse2D circle = new Ellipse2D.Float(0, 0, 110, 110);

        arc.setFrameFromCenter(new Point(0, 0), new Point(120, 120));

        circle.setFrameFromCenter(new Point(0, 0), new Point(110, 110));

        arc.setAngleStart(1);

        arc.setAngleExtent(-progress * 3.6);

        g2.setColor(Color.RED);

        g2.draw(arc);

        g2.fill(arc);

        g2.setColor(Color.WHITE);

        g2.draw(circle);

        g2.fill(circle);

        // TEXT
        g2.setColor(Color.RED);

        g2.rotate(Math.toRadians(90));

        g2.setFont(new Font("Arial", Font.BOLD, 30));

        g2.drawString(progress + "%", -35, 10);
    }
}