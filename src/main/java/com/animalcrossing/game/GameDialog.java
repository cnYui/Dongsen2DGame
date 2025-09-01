package com.animalcrossing.game;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * 游戏规则对话框类
 * 显示游戏操作说明和规则
 */
public class GameDialog extends JFrame implements ActionListener {
    
    // ===========================================
    // UI组件
    // ===========================================
    private JButton closeButton;
    private JTextArea rulesTextArea;
    private JScrollPane scrollPane;
    
    // ===========================================
    // 对话框常量
    // ===========================================
    private static final int DIALOG_WIDTH = 500;
    private static final int DIALOG_HEIGHT = 400;
    private static final String DIALOG_TITLE = "游戏规则";
    private static final String CLOSE_BUTTON_TEXT = "关闭";
    
    // 游戏规则文本
    private static final String GAME_RULES = 
        "=== 动物森友会 游戏规则 ===\n\n" +
        "🎯 游戏目标：\n" +
        "收集所有花朵即可获胜！\n\n" +
        "🎮 操作说明：\n" +
        "• W/A/S/D - 控制角色移动（上/左/下/右）\n" +
        "• SPACE - 开始/暂停游戏\n" +
        "• Q - 打开游戏规则对话框\n" +
        "• J - 使用工具进行交互\n\n" +
        "🔧 工具使用：\n" +
        "• 铲子：可以挖掘花朵和破坏石头\n" +
        "• 斧头：可以砍伐树木和破坏石头\n" +
        "• 使用工具前需要先吃水果增加体力\n\n" +
        "📦 物品收集：\n" +
        "• 🍎 水果：增加体力，使用工具的必需品\n" +
        "• 🌿 树枝：制作工具的材料\n" +
        "• ⚙️ 铁矿：制作工具的材料\n" +
        "• 🪵 木材：制作工具的材料\n" +
        "• 🔨 工作台：用于制作工具\n\n" +
        "🛠️ 制作系统：\n" +
        "• 制作斧头需要：1个铁矿 + 1个木材 + 1个树枝\n" +
        "• 在工作台附近按J键进行制作\n\n" +
        "💡 游戏提示：\n" +
        "• 合理规划路线，避免被障碍物阻挡\n" +
        "• 优先收集制作材料，制作工具后再清理障碍\n" +
        "• 记得吃水果后再使用工具！";
    
    /**
     * 构造器 - 初始化并显示对话框
     */
    public GameDialog() {
        initializeDialog();
        setupComponents();
        layoutComponents();
        setVisible(true);
    }
    
    /**
     * 初始化对话框基本设置
     */
    private void initializeDialog() {
        setTitle(DIALOG_TITLE);
        setSize(DIALOG_WIDTH, DIALOG_HEIGHT);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null); // 居中显示
        setResizable(true);
    }
    
    /**
     * 设置UI组件
     */
    private void setupComponents() {
        // 创建文本区域
        rulesTextArea = new JTextArea(GAME_RULES);
        rulesTextArea.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        rulesTextArea.setEditable(false);
        rulesTextArea.setLineWrap(true);
        rulesTextArea.setWrapStyleWord(true);
        rulesTextArea.setBackground(new Color(248, 248, 255)); // 幽灵白
        rulesTextArea.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // 创建滚动面板
        scrollPane = new JScrollPane(rulesTextArea);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.setBorder(BorderFactory.createLoweredBevelBorder());
        
        // 创建关闭按钮
        closeButton = new JButton(CLOSE_BUTTON_TEXT);
        closeButton.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        closeButton.setPreferredSize(new Dimension(100, 35));
        closeButton.addActionListener(this);
        closeButton.setFocusPainted(false);
        
        // 设置按钮样式
        closeButton.setBackground(new Color(220, 20, 60)); // 深红色
        closeButton.setForeground(Color.WHITE);
        closeButton.setBorder(BorderFactory.createRaisedBevelBorder());
    }
    
    /**
     * 布局组件
     */
    private void layoutComponents() {
        setLayout(new BorderLayout());
        
        // 添加标题面板
        JPanel titlePanel = createTitlePanel();
        add(titlePanel, BorderLayout.NORTH);
        
        // 添加内容面板
        add(scrollPane, BorderLayout.CENTER);
        
        // 添加按钮面板
        JPanel buttonPanel = createButtonPanel();
        add(buttonPanel, BorderLayout.SOUTH);
    }
    
    /**
     * 创建标题面板
     */
    private JPanel createTitlePanel() {
        JPanel titlePanel = new JPanel(new FlowLayout());
        titlePanel.setBackground(new Color(70, 130, 180)); // 钢蓝色
        
        JLabel titleLabel = new JLabel("🎮 " + DIALOG_TITLE + " 🎮");
        titleLabel.setFont(new Font("微软雅黑", Font.BOLD, 18));
        titleLabel.setForeground(Color.WHITE);
        
        titlePanel.add(titleLabel);
        return titlePanel;
    }
    
    /**
     * 创建按钮面板
     */
    private JPanel createButtonPanel() {
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        buttonPanel.add(closeButton);
        return buttonPanel;
    }
    
    /**
     * 处理按钮点击事件
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == closeButton) {
            dispose(); // 关闭对话框
        }
    }
}