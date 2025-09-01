package com.animalcrossing.game;

import javax.swing.*;
import java.net.URL;

/**
 * 游戏资源管理类
 * 负责加载和管理游戏中使用的所有图像资源
 * 包括玩家角色、环境元素、工具和材料等
 */
public class GameAssets {
    
    // 图像尺寸常量
    public static final int TILE_SIZE = 25;
    public static final int ICON_WIDTH = 25;
    public static final int ICON_HEIGHT = 25;
    
    // ===========================================
    // 食物和收集品
    // ===========================================
    
    /** 水果/食物图标 */
    public static final ImageIcon food = loadImageIcon("/images/food.png");
    
    // ===========================================
    // 玩家角色方向图标
    // ===========================================
    
    /** 玩家向上移动图标 */
    public static final ImageIcon up = loadImageIcon("/images/up.png");
    /** 玩家向下移动图标 */
    public static final ImageIcon down = loadImageIcon("/images/down.png");
    /** 玩家向左移动图标 */
    public static final ImageIcon left = loadImageIcon("/images/left.png");
    /** 玩家向右移动图标 */
    public static final ImageIcon right = loadImageIcon("/images/right.png");
    
    // ===========================================
    // 环境元素
    // ===========================================
    
    /** 花朵图标 */
    public static final ImageIcon flower = loadImageIcon("/images/flower.png");
    /** 草地图标 */
    public static final ImageIcon grass = loadImageIcon("/images/grass.png");
    /** 树木图标 */
    public static final ImageIcon tree = loadImageIcon("/images/tree.jpg");
    /** 石头图标 */
    public static final ImageIcon stone = loadImageIcon("/images/stone.jpg");
    /** 坑洞图标 */
    public static final ImageIcon keng = loadImageIcon("/images/keng.png");
    
    // ===========================================
    // 工具
    // ===========================================
    
    /** 斧头图标 */
    public static final ImageIcon futou = loadImageIcon("/images/futou.jpg");
    /** 铲子图标 */
    public static final ImageIcon chanzi = loadImageIcon("/images/chanzi.jpg");
    
    // ===========================================
    // 材料和制作
    // ===========================================
    
    /** 树枝图标 */
    public static final ImageIcon shuzhi = loadImageIcon("/images/shuzhi.jpg");
    /** 铁矿图标 */
    public static final ImageIcon tie = loadImageIcon("/images/tie.jpg");
    /** 木材图标 */
    public static final ImageIcon mucai = loadImageIcon("/images/mucai.jpg");
    /** 工作台图标 */
    public static final ImageIcon gongzuotai = loadImageIcon("/images/gongzuotai.jpg");
    
    /**
     * 安全加载图像图标的辅助方法
     * @param filename 图像文件名
     * @return ImageIcon对象，如果加载失败则返回空图标
     */
    private static ImageIcon loadImageIcon(String filename) {
        try {
            URL imageURL = GameAssets.class.getResource(filename);
            if (imageURL != null) {
                return new ImageIcon(imageURL);
            } else {
                System.err.println("警告: 无法找到图像文件: " + filename);
                return createEmptyIcon();
            }
        } catch (Exception e) {
            System.err.println("错误: 加载图像文件失败: " + filename + " - " + e.getMessage());
            return createEmptyIcon();
        }
    }
    
    /**
     * 创建空白图标作为备用
     * @return 空白的ImageIcon
     */
    private static ImageIcon createEmptyIcon() {
        return new ImageIcon();
    }
    
    /**
     * 验证所有资源是否成功加载
     * @return 如果所有资源都成功加载则返回true
     */
    public static boolean validateAssets() {
        return food != null && up != null && down != null && left != null && right != null &&
               flower != null && grass != null && tree != null && stone != null && keng != null &&
               futou != null && chanzi != null && shuzhi != null && tie != null && 
               mucai != null && gongzuotai != null;
    }
}