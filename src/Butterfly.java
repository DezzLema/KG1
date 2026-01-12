import java.awt.*;
import java.util.Random;

public class Butterfly extends GameObject {
    private float speed = 2.5f;
    private int directionX = 1;
    private int directionY = 1;
    private Color color1, color2;
    private int wingAngle = 0;
    private Random random = new Random();
    
    public Butterfly(int x, int y) {
        super(x, y);
        this.color1 = new Color(255, random.nextInt(256), 0);
        this.color2 = new Color(random.nextInt(256), 0, 255);
        this.bounds = new Rectangle(x - 15, y - 10, 30, 20);
    }
    
    @Override
    public void draw(Graphics2D g) {
        // Тело
        g.setColor(Color.BLACK);
        g.fillOval(x - 3, y - 2, 6, 4);
        
        // Крылья
        g.setColor(color1);
        double angle = Math.toRadians(wingAngle);
        int wingX1 = (int)(x + 10 * Math.cos(angle));
        int wingY1 = (int)(y + 10 * Math.sin(angle));
        int wingX2 = (int)(x - 10 * Math.cos(angle));
        int wingY2 = (int)(y - 10 * Math.sin(angle));
        
        g.fillOval(wingX1 - 10, wingY1 - 8, 20, 16);
        g.fillOval(wingX2 - 10, wingY2 - 8, 20, 16);
        
        g.setColor(color2);
        g.fillOval(wingX1 - 6, wingY1 - 4, 12, 8);
        g.fillOval(wingX2 - 6, wingY2 - 4, 12, 8);
        
        // Усики
        g.drawLine(x, y - 2, x - 5, y - 10);
        g.drawLine(x, y - 2, x + 5, y - 10);
    }
    
    @Override
    public void move() {
        // Анимация крыльев
        wingAngle = (wingAngle + 20) % 360;
        
        // Движение по синусоиде
        x += speed * directionX;
        y += Math.sin(x * 0.05) * 3 * directionY;
        
        // Отскок от границ
        if (x > 1000) {
            directionX = -1;
            x = 999;
        } else if (x < 100) {
            directionX = 1;
            x = 101;
        }
        
        if (y > 450) {
            directionY = -1;
            y = 449;
        } else if (y < 200) {
            directionY = 1;
            y = 201;
        }
        
        bounds.setLocation(x - 15, y - 10);
    }
    
    @Override
    public void handleCollision() {
        // При столкновении меняем цвет
        color1 = new Color(random.nextInt(256), 
                          random.nextInt(256), 
                          random.nextInt(256));
        color2 = new Color(random.nextInt(256), 
                          random.nextInt(256), 
                          random.nextInt(256));
        changeDirection();
    }
    
    public void changeDirection() {
        directionX *= -1;
        directionY *= -1;
    }
    
    public void setSpeed(float speed) {
        this.speed = speed;
    }
}