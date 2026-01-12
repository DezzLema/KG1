import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Мультфильм - Анимация объектов");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(1200, 800);
            
            AnimationPanel animationPanel = new AnimationPanel();
            frame.add(animationPanel, BorderLayout.CENTER);
            
            // Панель управления
            JPanel controlPanel = new JPanel();
            
            JLabel speedLabel = new JLabel("Скорость движения: ");
            JSlider speedSlider = new JSlider(1, 20, 5);
            speedSlider.setMajorTickSpacing(5);
            speedSlider.setMinorTickSpacing(1);
            speedSlider.setPaintTicks(true);
            speedSlider.setPaintLabels(true);
            
            speedSlider.addChangeListener(e -> {
                animationPanel.setAnimationSpeed(speedSlider.getValue());
            });
            
            JButton pauseButton = new JButton("Пауза/Продолжить");
            pauseButton.addActionListener(e -> animationPanel.togglePause());
            
            JButton resetButton = new JButton("Сброс");
            resetButton.addActionListener(e -> animationPanel.resetAnimation());
            
            controlPanel.add(speedLabel);
            controlPanel.add(speedSlider);
            controlPanel.add(pauseButton);
            controlPanel.add(resetButton);
            
            frame.add(controlPanel, BorderLayout.SOUTH);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
            
            // Запуск анимации
            animationPanel.startAnimation();
        });
    }
}