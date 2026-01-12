import java.awt.*;
import java.util.Random;

public class Bird extends GameObject {
    private int speed = 5;
    private int direction = 1; // 1 - вправо, -1 - влево
    private Color color = Color.BLACK;
    private Random random = new Random();
    private int wingPosition = 0;
    private boolean wingUp = true;
    
    public Bird(int x, int y) {
        super(x, y);
        this.bounds = new Rectangle(x - 10, y - 5, 20, 10);
    }
    
    @Override
    public void draw(Graphics2D g) {
        // Тело птицы
        g.setColor(color);
        g.fillOval(x - 10, y - 5, 20, 10);
        
        // Крылья
        g.setColor(Color.DARK_GRAY);
        int wingY = wingUp ? y - 8 : y - 2;
        g.fillArc(x - 5, wingY, 15, 10, 0, 180);
        
        // Клюв
        g.setColor(Color.ORANGE);
        if (direction > 0) {
            g.fillPolygon(new int[]{x + 10, x + 20, x + 10}, 
                         new int[]{y, y - 3, y + 3}, 3);
        } else {
            g.fillPolygon(new int[]{x - 10, x - 20, x - 10}, 
                         new int[]{y, y - 3, y + 3}, 3);
        }
        
        // Глаз
        g.setColor(Color.WHITE);
        g.fillOval(x + (direction > 0 ? 5 : -10), y - 3, 4, 4);
        g.setColor(Color.BLACK);
        g.fillOval(x + (direction > 0 ? 6 : -9), y - 2, 2, 2);
    }
    
    @Override
    public void move() {
        // Анимация крыльев
        if (wingUp) {
            wingPosition++;
            if (wingPosition > 5) wingUp = false;
        } else {
            wingPosition--;
            if (wingPosition < -5) wingUp = true;
        }
        
        // Движение
        x += speed * direction;
        
        // Отскок от границ
        if (x > 1200) {
            direction = -1;
            x = 1199;
        } else if (x < 0) {
            direction = 1;
            x = 1;
        }
        
        // Небольшое вертикальное движение
        y += random.nextInt(3) - 1;
        if (y < 50) y = 50;
        if (y > 300) y = 300;
        
        // Обновляем границы
        bounds.setLocation(x - 10, y - 5);
    }
    
    @Override
    public void handleCollision() {
        // При столкновении меняем направление
        direction *= -1;
        color = new Color(random.nextInt(256), 
                         random.nextInt(256), 
                         random.nextInt(256));
    }
    
    public void setSpeed(int speed) {
        this.speed = speed;
    }
    
    public void increaseSpeed() {
        this.speed = Math.min(20, speed + 1);
    }
}