package com.animalcrossing.game;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * 斧头制作对话框类
 * 显示斧头制作成功的提示信息
 */
public class AxeCraftDialog extends JFrame implements ActionListener {
    
    // ===========================================
    // UI组件
    // ===========================================
    private JButton confirmButton;
    private JLabel messageLabel;
    
    // ===========================================
    // 对话框常量
    // ===========================================
    private static final int DIALOG_WIDTH = 300;
    private static final int DIALOG_HEIGHT = 150;
    private static final String CRAFT_SUCCESS_MESSAGE = "斧头制作成功！";
    private static final String CONFIRM_BUTTON_TEXT = "确定";
    
    /**
     * 构造器 - 初始化并显示对话框
     */
    public AxeCraftDialog() {
        initializeDialog();
        setupComponents();
        layoutComponents();
        setVisible(true);
    }
    
    /**
     * 初始化对话框基本设置
     */
    private void initializeDialog() {
        setTitle("制作提示");
        setSize(DIALOG_WIDTH, DIALOG_HEIGHT);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null); // 居中显示
        setResizable(false);
    }
    
    /**
     * 设置UI组件
     */
    private void setupComponents() {
        // 创建消息标签
        messageLabel = new JLabel(CRAFT_SUCCESS_MESSAGE, JLabel.CENTER);
        messageLabel.setFont(new Font("微软雅黑", Font.BOLD, 16));
        messageLabel.setForeground(new Color(34, 139, 34)); // 森林绿色
        
        // 创建确定按钮
        confirmButton = new JButton(CONFIRM_BUTTON_TEXT);
        confirmButton.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        confirmButton.setPreferredSize(new Dimension(80, 30));
        confirmButton.addActionListener(this);
        confirmButton.setFocusPainted(false);
        
        // 设置按钮样式
        confirmButton.setBackground(new Color(70, 130, 180)); // 钢蓝色
        confirmButton.setForeground(Color.WHITE);
        confirmButton.setBorder(BorderFactory.createRaisedBevelBorder());
    }
    
    /**
     * 布局组件
     */
    private void layoutComponents() {
        setLayout(new BorderLayout());
        
        // 添加消息标签到中央
        add(messageLabel, BorderLayout.CENTER);
        
        // 创建按钮面板
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(confirmButton);
        add(buttonPanel, BorderLayout.SOUTH);
        
        // 添加一些边距
        JPanel contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 10, 20));
        contentPanel.add(messageLabel, BorderLayout.CENTER);
        contentPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        add(contentPanel);
    }
    
    /**
     * 处理按钮点击事件
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == confirmButton) {
            dispose(); // 关闭对话框
        }
    }
}