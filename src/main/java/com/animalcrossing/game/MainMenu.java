package com.animalcrossing.game;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

/**
 * 主菜单类
 * 游戏的启动界面，提供开始游戏功能
 */
public class MainMenu extends JFrame implements ActionListener, KeyListener {
    
    // ===========================================
    // UI组件
    // ===========================================
    private JButton startGameButton;
    private JButton exitButton;
    private JButton rulesButton;
    private JLabel backgroundLabel;
    private JLabel titleLabel;
    
    // ===========================================
    // 窗口常量
    // ===========================================
    private static final String WINDOW_TITLE = "动物森友会";
    private static final String BACKGROUND_IMAGE_PATH = "/images/bj.jpg";
    private static final String START_BUTTON_TEXT = "开始游戏";
    private static final String RULES_BUTTON_TEXT = "游戏规则";
    private static final String EXIT_BUTTON_TEXT = "退出游戏";
    
    // 窗口尺寸常量
    private static final int DEFAULT_WINDOW_WIDTH = 800;
    private static final int DEFAULT_WINDOW_HEIGHT = 600;
    private static final int MIN_WINDOW_WIDTH = 600;
    private static final int MIN_WINDOW_HEIGHT = 450;
    
    // 按钮尺寸和位置常量
    private static final int BUTTON_WIDTH = 120;
    private static final int BUTTON_HEIGHT = 40;
    private static final int BUTTON_SPACING = 20;
    
    /**
     * 程序入口点
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            new MainMenu();
        });
    }
    
    /**
     * 构造器 - 初始化主菜单
     */
    public MainMenu() {
        initializeWindow();
        setupBackground();
        setupComponents();
        layoutComponents();
        setupKeyListener();
        setVisible(true);
    }
    
    /**
     * 初始化窗口基本设置
     */
    private void initializeWindow() {
        setTitle(WINDOW_TITLE);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setLocationRelativeTo(null);
    }
    
    /**
     * 设置背景图片
     */
    private void setupBackground() {
        // 首先设置默认窗口大小
        setSize(DEFAULT_WINDOW_WIDTH, DEFAULT_WINDOW_HEIGHT);
        
        try {
            ImageIcon backgroundIcon = loadBackgroundImage(BACKGROUND_IMAGE_PATH);
            if (backgroundIcon != null && backgroundIcon.getIconWidth() > 0) {
                
                // 获取图片尺寸
                int imageWidth = backgroundIcon.getIconWidth();
                int imageHeight = backgroundIcon.getIconHeight();
                
                // 确保窗口尺寸不小于最小值
                int windowWidth = Math.max(imageWidth, MIN_WINDOW_WIDTH);
                int windowHeight = Math.max(imageHeight, MIN_WINDOW_HEIGHT);
                
                // 如果图片尺寸合理，使用图片尺寸；否则使用默认尺寸
                if (imageWidth > 0 && imageHeight > 0 && imageWidth <= 1200 && imageHeight <= 900) {
                    setSize(windowWidth, windowHeight);
                }
                
                // 创建背景标签并缩放图片以适应窗口
                Image scaledImage = backgroundIcon.getImage().getScaledInstance(
                    getWidth(), getHeight(), Image.SCALE_SMOOTH);
                backgroundIcon = new ImageIcon(scaledImage);
                backgroundLabel = new JLabel(backgroundIcon);
                backgroundLabel.setBounds(0, 0, getWidth(), getHeight());
                
                // 将背景标签添加到分层面板的最底层
                getLayeredPane().add(backgroundLabel, Integer.valueOf(Integer.MIN_VALUE));
            } else {
                System.err.println("背景图片未找到: " + BACKGROUND_IMAGE_PATH);
                // 创建一个简单的背景色
                JPanel backgroundPanel = new JPanel();
                backgroundPanel.setBackground(new Color(144, 238, 144)); // 浅绿色背景
                backgroundPanel.setBounds(0, 0, getWidth(), getHeight());
                getLayeredPane().add(backgroundPanel, Integer.valueOf(Integer.MIN_VALUE));
            }
            
            // 设置内容面板为透明
            JPanel contentPanel = (JPanel) getContentPane();
            contentPanel.setOpaque(false);
            contentPanel.setLayout(null);
            
        } catch (Exception e) {
            System.err.println("设置背景时发生错误: " + e.getMessage());
            e.printStackTrace();
            // 确保即使出错也有合理的窗口大小
            setSize(DEFAULT_WINDOW_WIDTH, DEFAULT_WINDOW_HEIGHT);
        }
    }
    
    /**
     * 设置UI组件
     */
    private void setupComponents() {
        // 创建标题标签
        titleLabel = new JLabel(WINDOW_TITLE, JLabel.CENTER);
        titleLabel.setFont(new Font("微软雅黑", Font.BOLD, 36));
        titleLabel.setForeground(new Color(34, 139, 34)); // 森林绿
        titleLabel.setBounds(0, 100, getWidth(), 50);
        
        // 创建开始游戏按钮
        startGameButton = createStyledButton(START_BUTTON_TEXT, new Color(34, 139, 34));
        startGameButton.addActionListener(this);
        
        // 创建游戏规则按钮
        rulesButton = createStyledButton(RULES_BUTTON_TEXT, new Color(70, 130, 180));
        rulesButton.addActionListener(this);
        
        // 创建退出游戏按钮
        exitButton = createStyledButton(EXIT_BUTTON_TEXT, new Color(220, 20, 60));
        exitButton.addActionListener(this);
    }
    
    /**
     * 创建样式化按钮
     */
    private JButton createStyledButton(String text, Color backgroundColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("微软雅黑", Font.BOLD, 16));
        button.setBackground(backgroundColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createRaisedBevelBorder());
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // 添加鼠标悬停效果
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(backgroundColor.brighter());
            }
            
            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(backgroundColor);
            }
        });
        
        return button;
    }
    
    /**
     * 安全加载背景图像的辅助方法
     * @param filename 图像文件路径
     * @return ImageIcon对象，如果加载失败则返回null
     */
    private ImageIcon loadBackgroundImage(String filename) {
        try {
            java.net.URL imageURL = getClass().getResource(filename);
            if (imageURL != null) {
                return new ImageIcon(imageURL);
            } else {
                System.err.println("背景图片未找到: " + filename);
                return null;
            }
        } catch (Exception e) {
            System.err.println("加载背景图片失败: " + filename + " - " + e.getMessage());
            return null;
        }
    }
    
    /**
     * 布局组件
     */
    private void layoutComponents() {
        JPanel contentPanel = (JPanel) getContentPane();
        
        // 添加标题
        contentPanel.add(titleLabel);
        
        // 计算按钮位置（居中排列）
        int windowWidth = getWidth();
        int windowHeight = getHeight();
        int buttonX = (windowWidth - BUTTON_WIDTH) / 2;
        int startY = windowHeight / 2;
        
        // 设置按钮位置
        startGameButton.setBounds(buttonX, startY, BUTTON_WIDTH, BUTTON_HEIGHT);
        rulesButton.setBounds(buttonX, startY + BUTTON_HEIGHT + BUTTON_SPACING, BUTTON_WIDTH, BUTTON_HEIGHT);
        exitButton.setBounds(buttonX, startY + 2 * (BUTTON_HEIGHT + BUTTON_SPACING), BUTTON_WIDTH, BUTTON_HEIGHT);
        
        // 添加按钮到内容面板
        contentPanel.add(startGameButton);
        contentPanel.add(rulesButton);
        contentPanel.add(exitButton);
    }
    
    /**
     * 设置键盘监听器
     */
    private void setupKeyListener() {
        addKeyListener(this);
        setFocusable(true);
        requestFocusInWindow();
    }
    
    /**
     * 处理按钮点击事件
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == startGameButton) {
            startGame();
        } else if (e.getSource() == rulesButton) {
            showGameRules();
        } else if (e.getSource() == exitButton) {
            exitGame();
        }
    }
    
    /**
     * 开始游戏
     */
    private void startGame() {
        try {
            new GameStart();
            dispose(); // 关闭主菜单窗口
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, 
                "启动游戏时发生错误: " + e.getMessage(), 
                "错误", 
                JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
    
    /**
     * 显示游戏规则
     */
    private void showGameRules() {
        try {
            new GameDialog();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, 
                "打开游戏规则时发生错误: " + e.getMessage(), 
                "错误", 
                JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
    
    /**
     * 退出游戏
     */
    private void exitGame() {
        int choice = JOptionPane.showConfirmDialog(this, 
            "确定要退出游戏吗？", 
            "退出确认", 
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE);
            
        if (choice == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }
    
    // ===========================================
    // KeyListener接口实现
    // ===========================================
    
    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_SPACE) {
            startGame();
        }
    }
    
    @Override
    public void keyReleased(KeyEvent e) {
        // 不需要处理按键释放事件
    }
    
    @Override
    public void keyTyped(KeyEvent e) {
        // 不需要处理按键输入事件
    }
}