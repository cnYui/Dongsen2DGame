package com.animalcrossing.game;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

/**
 * 游戏启动类
 * 负责创建和管理游戏主窗口
 */
public class GameStart extends JFrame {
    
    // ===========================================
    // 游戏窗口常量
    // ===========================================
    private static final String GAME_TITLE = "动物森友会 - 游戏中";
    private static final int GAME_WINDOW_WIDTH = 625;
    private static final int GAME_WINDOW_HEIGHT = 650;
    
    // ===========================================
    // 游戏组件
    // ===========================================
    private GamePanel gamePanel;
    
    /**
     * 构造器 - 初始化游戏窗口
     */
    public GameStart() {
        initializeGameWindow();
        setupGamePanel();
        setupWindowBehavior();
        finalizeWindow();
    }
    
    /**
     * 初始化游戏窗口基本设置
     */
    private void initializeGameWindow() {
        setTitle(GAME_TITLE);
        setSize(GAME_WINDOW_WIDTH, GAME_WINDOW_HEIGHT);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE); // 自定义关闭行为
        setLocationRelativeTo(null); // 居中显示
        setResizable(false);
        
        // 设置窗口图标（如果有的话）
        try {
            java.net.URL iconURL = getClass().getResource("/images/icon.png");
            if (iconURL != null) {
                ImageIcon icon = new ImageIcon(iconURL);
                setIconImage(icon.getImage());
            }
        } catch (Exception e) {
            // 图标加载失败，使用默认图标
            System.out.println("游戏图标加载失败，使用默认图标");
        }
    }
    
    /**
     * 设置游戏面板
     */
    private void setupGamePanel() {
        try {
            gamePanel = new GamePanel();
            add(gamePanel, BorderLayout.CENTER);
            
            // 确保游戏面板获得焦点以接收键盘输入
            gamePanel.setFocusable(true);
            gamePanel.requestFocusInWindow();
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, 
                "游戏初始化失败: " + e.getMessage(), 
                "错误", 
                JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
            dispose();
        }
    }
    
    /**
     * 设置窗口行为
     */
    private void setupWindowBehavior() {
        // 添加窗口关闭监听器
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                handleWindowClosing();
            }
            
            @Override
            public void windowActivated(WindowEvent e) {
                // 当窗口获得焦点时，确保游戏面板也获得焦点
                if (gamePanel != null) {
                    gamePanel.requestFocusInWindow();
                }
            }
        });
    }
    
    /**
     * 处理窗口关闭事件
     */
    private void handleWindowClosing() {
        int choice = JOptionPane.showConfirmDialog(this, 
            "确定要退出游戏吗？\n当前游戏进度将会丢失！", 
            "退出确认", 
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE);
            
        if (choice == JOptionPane.YES_OPTION) {
            // 停止游戏相关的定时器或线程
            if (gamePanel != null) {
                gamePanel.stopGame();
            }
            dispose();
            
            // 可选：返回主菜单而不是完全退出
            SwingUtilities.invokeLater(() -> {
                new MainMenu();
            });
        }
    }
    
    /**
     * 完成窗口设置并显示
     */
    private void finalizeWindow() {
        // 确保所有组件都已正确加载
        validate();
        repaint();
        
        // 显示窗口
        setVisible(true);
        
        // 确保游戏面板获得焦点
        SwingUtilities.invokeLater(() -> {
            if (gamePanel != null) {
                gamePanel.requestFocusInWindow();
            }
        });
        
        System.out.println("游戏窗口已启动，尺寸: " + getWidth() + "x" + getHeight());
    }
    
    /**
     * 获取游戏面板引用（用于外部控制）
     */
    public GamePanel getGamePanel() {
        return gamePanel;
    }
    
    /**
     * 重新开始游戏
     */
    public void restartGame() {
        if (gamePanel != null) {
            gamePanel.resetGame();
            gamePanel.requestFocusInWindow();
        }
    }
    
    /**
     * 暂停/恢复游戏
     */
    public void togglePause() {
        if (gamePanel != null) {
            gamePanel.togglePause();
        }
    }
}