import java.awt.*;

public class Cloud extends GameObject {
    private int size;
    private int speed = 1;
    
    public Cloud(int x, int y, int size) {
        super(x, y);
        this.size = size;
        this.bounds = new Rectangle(x, y, size, size / 2);
    }
    
    @Override
    public void draw(Graphics2D g) {
        g.setColor(Color.WHITE);
        g.fillOval(x, y, size, size / 2);
        g.fillOval(x + size / 3, y - size / 6, size * 2 / 3, size / 3);
        g.fillOval(x - size / 6, y + size / 6, size * 2 / 3, size / 3);
    }
    
    @Override
    public void move() {
        x += speed;
        if (x > 1300) {
            x = -100;
        }
        bounds.setLocation(x, y);
    }
    
    @Override
    public void handleCollision() {
        // Облака проходят сквозь другие объекты
    }
    
    public void setSpeed(int speed) {
    this.speed = Math.max(1, speed);
}
}