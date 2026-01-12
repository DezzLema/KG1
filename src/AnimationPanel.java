import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class AnimationPanel extends JPanel {
    private List<GameObject> objects;
    private List<Tree> trees;
    private List<Bird> birds;
    private List<Cloud> clouds;
    private List<Butterfly> butterflies;
    private Sun sun;
    
    private Timer animationTimer;
    private int animationSpeed = 5;
    private boolean isPaused = false;
    private Random random = new Random();
    
    // Для двойной буферизации
    private Image bufferImage;
    private Graphics bufferGraphics;
    
    // Размеры панели по умолчанию
    private int panelWidth = 1200;
    private int panelHeight = 800;
    
    public AnimationPanel() {
        setBackground(new Color(135, 206, 235)); // Голубое небо
        setPreferredSize(new Dimension(panelWidth, panelHeight));
        
        // Инициализация объектов
        initializeObjects();
        
        // Настройка таймера анимации
        animationTimer = new Timer(33, new ActionListener() { // ~30 FPS
            @Override
            public void actionPerformed(ActionEvent e) {
                if (!isPaused) {
                    updateAnimation();
                    repaint();
                }
            }
        });
        
        // Добавляем обработчик мыши для изменения скорости по клику
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                // При клике на птицу - увеличиваем её скорость
                for (Bird bird : birds) {
                    if (bird.contains(e.getPoint())) {
                        bird.increaseSpeed();
                    }
                }
                // При клике на бабочку - меняем её направление
                for (Butterfly butterfly : butterflies) {
                    if (butterfly.contains(e.getPoint())) {
                        butterfly.changeDirection();
                    }
                }
            }
        });
    }
    
    private void initializeObjects() {
        objects = new ArrayList<>();
        trees = new ArrayList<>();
        birds = new ArrayList<>();
        clouds = new ArrayList<>();
        butterflies = new ArrayList<>();
        
        // Используем фиксированные размеры для инициализации
        int width = getWidth() > 0 ? getWidth() : panelWidth;
        int height = getHeight() > 0 ? getHeight() : panelHeight;
        
        // Создаем 100 деревьев
        for (int i = 0; i < 100; i++) {
            int x = random.nextInt(width - 50); // Учитываем границы
            int y = 500 + random.nextInt(200); // Земля (500-700)
            int treeHeight = 100 + random.nextInt(150); // Переименовали переменную
            Tree tree = new Tree(x, y, treeHeight);
            trees.add(tree);
            objects.add(tree);
        }
        
        // Создаем птиц (движущиеся объекты)
        for (int i = 0; i < 10; i++) {
            int x = random.nextInt(width - 100);
            int y = 100 + random.nextInt(200);
            Bird bird = new Bird(x, y);
            birds.add(bird);
            objects.add(bird);
        }
        
        // Создаем облака
        for (int i = 0; i < 15; i++) {
            int x = random.nextInt(width + 200); // Облака могут начинаться за пределами
            int y = 50 + random.nextInt(100);
            int size = 50 + random.nextInt(80);
            Cloud cloud = new Cloud(x, y, size);
            clouds.add(cloud);
            objects.add(cloud);
        }
        
        // Создаем бабочек (второй движущийся объект)
        for (int i = 0; i < 8; i++) {
            int x = 200 + random.nextInt(400);
            int y = 300 + random.nextInt(150);
            Butterfly butterfly = new Butterfly(x, y);
            butterflies.add(butterfly);
            objects.add(butterfly);
        }
        
        // Создаем солнце
        sun = new Sun(100, 100);
        objects.add(sun);
    }
    
    @Override
    public Dimension getPreferredSize() {
        return new Dimension(panelWidth, panelHeight);
    }
    
    private void updateAnimation() {
        // Обновляем позиции движущихся объектов
        for (Bird bird : birds) {
            bird.move();
            checkCollisions(bird);
        }
        
        for (Cloud cloud : clouds) {
            cloud.move();
        }
        
        for (Butterfly butterfly : butterflies) {
            butterfly.move();
            checkCollisions(butterfly);
        }
        
        sun.move();
    }
    
    private void checkCollisions(GameObject movingObject) {
        Rectangle movingBounds = movingObject.getBounds();
        
        // Проверяем столкновения с деревьями
        for (Tree tree : trees) {
            if (movingBounds.intersects(tree.getBounds())) {
                movingObject.handleCollision();
                break;
            }
        }
        
        // Проверяем столкновения между птицами и бабочками
        if (movingObject instanceof Bird) {
            Bird bird = (Bird) movingObject;
            for (Butterfly butterfly : butterflies) {
                if (movingBounds.intersects(butterfly.getBounds())) {
                    bird.handleCollision();
                    butterfly.handleCollision();
                }
            }
        }
    }
    
    // Реализация двойной буферизации
    @Override
    public void update(Graphics g) {
        paint(g);
    }
    
    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        // Получаем актуальные размеры
        int width = getWidth();
        int height = getHeight();
        
        // Создаем буфер, если он еще не создан или изменился размер
        if (bufferImage == null || 
            bufferImage.getWidth(null) != width || 
            bufferImage.getHeight(null) != height) {
            bufferImage = createImage(width, height);
            bufferGraphics = bufferImage.getGraphics();
        }
        
        // Отрисовываем все в буфер
        Graphics2D g2d = (Graphics2D) bufferGraphics;
        
        // Очищаем буфер
        g2d.setColor(getBackground());
        g2d.fillRect(0, 0, width, height);
        
        // Рисуем землю
        g2d.setColor(new Color(34, 139, 34)); // Зеленый
        int groundLevel = height / 2 + 100; // Динамический уровень земли
        g2d.fillRect(0, groundLevel, width, height - groundLevel);
        
        // Рисуем все объекты
        for (GameObject obj : objects) {
            obj.draw(g2d);
        }
        
        // Отображаем FPS и информацию
        g2d.setColor(Color.BLACK);
        g2d.drawString("FPS: " + (1000 / animationTimer.getDelay()) + 
                      " | Скорость: " + animationSpeed + 
                      " | Птиц: " + birds.size() + 
                      " | Бабочек: " + butterflies.size() + 
                      " | Деревьев: " + trees.size(), 10, 20);
        
        // Копируем буфер на экран
        g.drawImage(bufferImage, 0, 0, null);
    }
    
    public void startAnimation() {
        animationTimer.start();
    }
    
    public void setAnimationSpeed(int speed) {
        this.animationSpeed = speed;
        int delay = Math.max(10, 50 - speed * 4); // Регулируем задержку
        animationTimer.setDelay(delay);
        
        // Также изменяем скорость объектов
        for (Bird bird : birds) {
            bird.setSpeed(speed);
        }
        for (Butterfly butterfly : butterflies) {
            butterfly.setSpeed(speed / 2.0f);
        }
        for (Cloud cloud : clouds) {
            cloud.setSpeed(Math.max(1, speed / 5));
        }
    }
    
    public void togglePause() {
        isPaused = !isPaused;
    }
    
    public void resetAnimation() {
        // Останавливаем таймер
        if (animationTimer.isRunning()) {
            animationTimer.stop();
        }
        
        // Очищаем списки
        objects.clear();
        trees.clear();
        birds.clear();
        clouds.clear();
        butterflies.clear();
        
        // Переинициализируем
        initializeObjects();
        
        // Перезапускаем таймер
        animationTimer.start();
        repaint();
    }
    
    // Добавляем метод для Cloud
    class Cloud extends GameObject {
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
            if (x > getWidth() + 100) {
                x = -100;
                y = 50 + random.nextInt(100);
            }
            bounds.setLocation(x, y);
        }
        
        @Override
        public void handleCollision() {
            // Облака проходят сквозь другие объекты
        }
        
        public void setSpeed(int speed) {
            this.speed = speed;
        }
    }
}