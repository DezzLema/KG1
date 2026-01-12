import java.awt.*;

public class Tree extends GameObject {
    private int height;
    private Color trunkColor = new Color(101, 67, 33);
    private Color leavesColor = new Color(34, 139, 34);
    
    public Tree(int x, int y, int height) {
        super(x, y);
        this.height = height;
        this.bounds = new Rectangle(x - 5, y - height, 10, height);
    }
    
    @Override
    public void draw(Graphics2D g) {
        // Рисуем ствол
        g.setColor(trunkColor);
        g.fillRect(x - 5, y - height / 3, 10, height / 3);
        
        // Рисуем крону
        g.setColor(leavesColor);
        g.fillOval(x - 25, y - height, 50, 60);
        g.fillOval(x - 20, y - height + 30, 40, 50);
        g.fillOval(x - 15, y - height + 50, 30, 40);
    }
    
    @Override
    public void move() {
        // Деревья не двигаются
    }
    
    @Override
    public void handleCollision() {
        // Деревья не реагируют на столкновения
    }
}