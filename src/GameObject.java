import java.awt.*;

public abstract class GameObject {
    protected int x, y;
    protected Rectangle bounds;
    
    public GameObject(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    public abstract void draw(Graphics2D g);
    public abstract void move();
    public abstract void handleCollision();
    
    public boolean contains(Point p) {
        return bounds != null && bounds.contains(p);
    }
    
    public Rectangle getBounds() {
        return bounds;
    }
    
    public int getX() { return x; }
    public int getY() { return y; }
}