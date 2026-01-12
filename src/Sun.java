import java.awt.*;

public class Sun extends GameObject {
    private int radius = 40;
    private int angle = 0;
    
    public Sun(int x, int y) {
        super(x, y);
        this.bounds = new Rectangle(x - radius, y - radius, radius * 2, radius * 2);
    }
    
    @Override
    public void draw(Graphics2D g) {
        // Солнце
        g.setColor(Color.YELLOW);
        g.fillOval(x - radius, y - radius, radius * 2, radius * 2);
        
        // Лучи
        g.setColor(Color.ORANGE);
        for (int i = 0; i < 12; i++) {
            double rayAngle = Math.toRadians(angle + i * 30);
            int x1 = (int)(x + radius * Math.cos(rayAngle));
            int y1 = (int)(y + radius * Math.sin(rayAngle));
            int x2 = (int)(x + (radius + 20) * Math.cos(rayAngle));
            int y2 = (int)(y + (radius + 20) * Math.sin(rayAngle));
            g.drawLine(x1, y1, x2, y2);
        }
    }
    
    @Override
    public void move() {
        // Вращение лучей
        angle = (angle + 1) % 360;
        
        // Небольшое движение по небу
        x = 100 + (int)(50 * Math.sin(System.currentTimeMillis() * 0.0001));
        bounds.setLocation(x - radius, y - radius);
    }
    
    @Override
    public void handleCollision() {
        // Солнце не сталкивается
    }
}