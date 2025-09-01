package com.animalcrossing.game;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

/**
 * 游戏主面板类
 * 负责游戏的渲染、逻辑处理和用户交互
 */
public class GamePanel extends JPanel implements KeyListener, ActionListener {
    
    // ===========================================
    // 游戏常量
    // ===========================================
    private static final int TILE_SIZE = 25;
    private static final int BORDER_SIZE = 25;
    private static final int PANEL_WIDTH = 600;
    private static final int PANEL_HEIGHT = 600;
    private static final int TIMER_DELAY = 50;
    
    // 游戏边界坐标
    private final int borderX1 = BORDER_SIZE;
    private final int borderY1 = BORDER_SIZE;
    private final int borderX2 = PANEL_WIDTH;
    private final int borderY2 = BORDER_SIZE;
    private final int borderX3 = BORDER_SIZE;
    private final int borderY3 = PANEL_HEIGHT;
    private final int borderX4 = PANEL_WIDTH;
    private final int borderY4 = PANEL_HEIGHT;
    
    // ===========================================
    // 玩家状态
    // ===========================================
    private String playerDirection = "U";
    private int playerX = 275;
    private int playerY = 550;
    private boolean gameStarted = false;
    private boolean gameWon = false;
    private Timer gameTimer = new Timer(TIMER_DELAY, this);
    
    // ===========================================
    // 收集品状态
    // ===========================================
    
    // 水果相关
    private final int[] fruitX = {150, 200, 525, 150, 175, 450, 475};
    private final int[] fruitY = {500, 200, 375, 75, 75, 475, 475};
    private final boolean[] fruitCollected = {false, false, false, false, false, false, false};
    private int fruitsCollected = 0;
    
    // 工具相关
    private int shovelsOwned = 0;
    private boolean shovelCollected = false;
    private int axesOwned = 0;
    private boolean axeCollected = false;
    private int axeUsageCount = 0;
    
    // 材料相关
    private final boolean[] branchCollected = {false, false, false, false, false};
    private int branchesCollected = 0;
    private boolean ironCollected = false;
    private int ironCount = 0;
    private final boolean[] woodCollected = {false, false, false};
    private int woodCount = 0;
    
    // ===========================================
    // 环境对象状态
    // ===========================================
    
    // 树木状态
    private final boolean[] treeExists = {true, true, true, true, true};
    
    // 石头状态
    private final boolean[] stoneExists = {true, true};
    
    // 花朵状态
    private final boolean[] flowerExists = {true, true, true, true};
    
    /**
     * 初始化游戏状态
     */
    private void initializeGame() {
        playerDirection = "U";
        playerX = 275;
        playerY = 550;
        // 其他初始化已在字段声明中完成
    }
    
    /**
     * 构造器
     */
    public GamePanel() {
        initializeGame();
        this.addKeyListener(this);
        this.setFocusable(true);
    }
    
    /**
     * 绘制游戏画面
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        this.setBackground(Color.WHITE);
        
        drawGameBorder(g);
        drawGrassAreas(g);
        drawPits(g);
        drawEnvironmentObjects(g);
        drawCollectibles(g);
        drawGameStatus(g);
        drawPlayer(g);
    }
    
    /**
     * 绘制游戏边框
     */
    private void drawGameBorder(Graphics g) {
        g.setColor(Color.BLACK);
        g.drawLine(borderX1, borderY1, borderX2, borderY2);
        g.drawLine(borderX1, borderY1, borderX3, borderY3);
        g.drawLine(borderX2, borderY2, borderX4, borderY4);
        g.drawLine(borderX3, borderY3, borderX4, borderY4);
    }
    
    /**
     * 绘制草地区域
     */
    private void drawGrassAreas(Graphics g) {
        // 垂直草地条带
        drawVerticalGrass(g, 50, 50, 20);
        drawVerticalGrass(g, 200, 50, 3);
        drawVerticalGrass(g, 350, 50, 3);
        drawVerticalGrass(g, 425, 50, 3);
        drawVerticalGrass(g, 550, 225, 12);
        drawVerticalGrass(g, 300, 150, 2);
        drawVerticalGrass(g, 250, 175, 3);
        drawVerticalGrass(g, 450, 250, 2);
        drawVerticalGrass(g, 150, 300, 4);
        drawVerticalGrass(g, 300, 350, 2);
        drawVerticalGrass(g, 350, 350, 3);
        drawVerticalGrass(g, 400, 350, 3);
        drawVerticalGrass(g, 250, 350, 2);
        drawVerticalGrass(g, 100, 475, 3);
        drawVerticalGrass(g, 325, 475, 2);
        drawVerticalGrass(g, 425, 475, 2);
        drawVerticalGrass(g, 500, 450, 2);
        drawVerticalGrass(g, 475, 350, 2);
        
        // 水平草地条带
        drawHorizontalGrass(g, 75, 50, 14);
        drawHorizontalGrass(g, 100, 125, 4);
        drawHorizontalGrass(g, 250, 100, 2);
        drawHorizontalGrass(g, 250, 125, 2);
        drawHorizontalGrass(g, 350, 100, 3);
        drawHorizontalGrass(g, 350, 125, 3);
        drawHorizontalGrass(g, 100, 550, 5);
        drawHorizontalGrass(g, 325, 550, 9);
        drawHorizontalGrass(g, 300, 200, 10);
        drawHorizontalGrass(g, 100, 175, 4);
        drawHorizontalGrass(g, 150, 125, 4);
        drawHorizontalGrass(g, 300, 250, 5);
        drawHorizontalGrass(g, 450, 300, 2);
        drawHorizontalGrass(g, 75, 300, 1);
        drawHorizontalGrass(g, 150, 300, 4);
        drawHorizontalGrass(g, 150, 250, 4);
        drawHorizontalGrass(g, 100, 375, 2);
        drawHorizontalGrass(g, 150, 400, 3);
        drawHorizontalGrass(g, 50, 450, 8);
        drawHorizontalGrass(g, 225, 475, 1);
        drawHorizontalGrass(g, 300, 450, 2);
        drawHorizontalGrass(g, 300, 475, 1);
        drawHorizontalGrass(g, 400, 450, 4);
        drawHorizontalGrass(g, 450, 350, 1);
        
        // 单独的草地块
        GameAssets.grass.paintIcon(this, g, 300, 300);
        GameAssets.grass.paintIcon(this, g, 350, 300);
        GameAssets.grass.paintIcon(this, g, 400, 300);
        GameAssets.grass.paintIcon(this, g, 475, 425);
        GameAssets.grass.paintIcon(this, g, 225, 525);
        GameAssets.grass.paintIcon(this, g, 525, 350);
        
        // 清除特定区域
        g.setColor(Color.WHITE);
        g.fillRect(225, 125, TILE_SIZE, TILE_SIZE);
    }
    
    /**
     * 绘制垂直草地条带
     */
    private void drawVerticalGrass(Graphics g, int x, int startY, int count) {
        for (int i = 0; i <= count; i++) {
            GameAssets.grass.paintIcon(this, g, x, startY + i * TILE_SIZE);
        }
    }
    
    /**
     * 绘制水平草地条带
     */
    private void drawHorizontalGrass(Graphics g, int startX, int y, int count) {
        for (int i = 0; i <= count; i++) {
            GameAssets.grass.paintIcon(this, g, startX + i * TILE_SIZE, y);
        }
    }
    
    /**
     * 绘制坑洞
     */
    private void drawPits(Graphics g) {
        int[][] pitPositions = {
            {225, 150}, {125, 275}, {275, 275}, {325, 325},
            {375, 325}, {425, 325}, {275, 425}
        };
        
        for (int[] pos : pitPositions) {
            GameAssets.keng.paintIcon(this, g, pos[0], pos[1]);
        }
    }
    
    /**
     * 绘制环境对象（树木、石头、花朵等）
     */
    private void drawEnvironmentObjects(Graphics g) {
        drawBranches(g);
        drawIron(g);
        drawWood(g);
        drawWorkbench(g);
        drawFlowers(g);
        drawStones(g);
        drawTools(g);
        drawTrees(g);
    }
    
    /**
     * 绘制树枝
     */
    private void drawBranches(Graphics g) {
        int[][] branchPositions = {{125, 75}, {75, 200}, {325, 350}, {375, 350}, {425, 350}};
        
        for (int i = 0; i < branchPositions.length; i++) {
            if (!branchCollected[i]) {
                GameAssets.shuzhi.paintIcon(this, g, branchPositions[i][0], branchPositions[i][1]);
            }
        }
    }
    
    /**
     * 绘制铁矿
     */
    private void drawIron(Graphics g) {
        if (!ironCollected) {
            GameAssets.tie.paintIcon(this, g, 100, 400);
        }
    }
    
    /**
     * 绘制木材
     */
    private void drawWood(Graphics g) {
        int[][] woodPositions = {{500, 225}, {525, 225}, {525, 250}};
        
        for (int i = 0; i < woodPositions.length; i++) {
            if (!woodCollected[i]) {
                GameAssets.mucai.paintIcon(this, g, woodPositions[i][0], woodPositions[i][1]);
            }
        }
    }
    
    /**
     * 绘制工作台
     */
    private void drawWorkbench(Graphics g) {
        GameAssets.gongzuotai.paintIcon(this, g, 450, 500);
    }
    
    /**
     * 绘制花朵
     */
    private void drawFlowers(Graphics g) {
        int[][] flowerPositions = {{225, 575}, {325, 575}, {350, 575}, {225, 500}};
        
        for (int i = 0; i < flowerPositions.length; i++) {
            if (flowerExists[i]) {
                GameAssets.flower.paintIcon(this, g, flowerPositions[i][0], flowerPositions[i][1]);
            }
        }
    }
    
    /**
     * 绘制石头
     */
    private void drawStones(Graphics g) {
        int[][] removableStonePositions = {{150, 425}, {500, 350}};
        int[][] fixedStonePositions = {{75, 525}, {75, 550}, {75, 575}, {450, 400}};
        
        // 可移除的石头
        for (int i = 0; i < removableStonePositions.length; i++) {
            if (stoneExists[i]) {
                GameAssets.stone.paintIcon(this, g, removableStonePositions[i][0], removableStonePositions[i][1]);
            }
        }
        
        // 固定石头
        for (int[] pos : fixedStonePositions) {
            GameAssets.stone.paintIcon(this, g, pos[0], pos[1]);
        }
    }
    
    /**
     * 绘制工具
     */
    private void drawTools(Graphics g) {
        if (!shovelCollected) {
            GameAssets.chanzi.paintIcon(this, g, 275, 500);
        }
        
        if (!axeCollected) {
            GameAssets.futou.paintIcon(this, g, 375, 500);
        }
    }
    
    /**
     * 绘制树木
     */
    private void drawTrees(Graphics g) {
        int[][] treePositions = {{275, 475}, {75, 125}, {225, 75}, {500, 525}, {75, 375}};
        
        for (int i = 0; i < treePositions.length; i++) {
            if (treeExists[i]) {
                GameAssets.tree.paintIcon(this, g, treePositions[i][0], treePositions[i][1]);
            }
        }
    }
    
    /**
     * 绘制收集品（水果）
     */
    private void drawCollectibles(Graphics g) {
        for (int i = 0; i < fruitX.length; i++) {
            if (!fruitCollected[i]) {
                GameAssets.food.paintIcon(this, g, fruitX[i], fruitY[i]);
            }
        }
    }
    
    /**
     * 绘制游戏状态信息
     */
    private void drawGameStatus(Graphics g) {
        if (!gameStarted) {
            g.setColor(new Color(57, 169, 26));
            g.setFont(new Font("", Font.BOLD, 40));
            g.drawString("ENTER SPACE TO START", 60, 300);
        }
        
        if (gameWon) {
            g.setColor(new Color(57, 169, 26));
            g.setFont(new Font("", Font.BOLD, 40));
            g.drawString("YOU WIN", 225, 300);
            gameTimer.stop();
            new GameDialog();
        }
        
        // 绘制统计信息
        g.setColor(Color.BLACK);
        g.setFont(new Font("", Font.BOLD, 18));
        g.drawString("获得水果个数:" + fruitsCollected, 455, 50);
        g.drawString("获得树枝个数:" + branchesCollected, 455, 75);
        g.drawString("获得木块个数:" + woodCount, 455, 100);
        g.drawString("获得铁个数:" + ironCount, 455, 125);
        g.drawString("斧头使用次数：" + axeUsageCount, 455, 150);
    }
    
    /**
     * 绘制玩家角色
     */
    private void drawPlayer(Graphics g) {
        switch (playerDirection) {
            case "U":
                GameAssets.up.paintIcon(this, g, playerX, playerY);
                break;
            case "D":
                GameAssets.down.paintIcon(this, g, playerX, playerY);
                break;
            case "L":
                GameAssets.left.paintIcon(this, g, playerX, playerY);
                break;
            case "R":
                GameAssets.right.paintIcon(this, g, playerX, playerY);
                break;
        }
    }
    
    /**
     * 游戏主循环
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameStarted) {
            movePlayer();
            checkCollisions();
            handleInteractions();
            checkWinCondition();
        }
        this.repaint();
    }
    
    /**
     * 停止游戏（停止定时器）
     */
    public void stopGame() {
        if (gameTimer != null) {
            gameTimer.stop();
        }
    }
    
    /**
     * 重置游戏到初始状态
     */
    public void resetGame() {
        // 停止当前游戏
        stopGame();
        
        // 重置游戏状态
        gameStarted = false;
        gameWon = false;
        
        // 重置玩家位置
        playerX = 275;
        playerY = 550;
        playerDirection = "U";
        
        // 重置收集物品数量
        fruitsCollected = 0;
        branchesCollected = 0;
        ironCount = 0;
        woodCount = 0;
        shovelsOwned = 0;
        axesOwned = 0;
        axeUsageCount = 0;
        shovelCollected = false;
        axeCollected = false;
        ironCollected = false;
        
        // 重置收集品状态
        for (int i = 0; i < fruitCollected.length; i++) {
            fruitCollected[i] = false;
        }
        for (int i = 0; i < branchCollected.length; i++) {
            branchCollected[i] = false;
        }
        for (int i = 0; i < woodCollected.length; i++) {
            woodCollected[i] = false;
        }
        
        // 重置环境对象状态
        for (int i = 0; i < treeExists.length; i++) {
            treeExists[i] = true;
        }
        for (int i = 0; i < stoneExists.length; i++) {
            stoneExists[i] = true;
        }
        for (int i = 0; i < flowerExists.length; i++) {
            flowerExists[i] = true;
        }
        
        // 重新绘制
        repaint();
    }
    
    /**
     * 切换游戏暂停状态
     */
    public void togglePause() {
        gameStarted = !gameStarted;
        if (gameStarted && gameTimer != null) {
            gameTimer.start();
        } else if (gameTimer != null) {
            gameTimer.stop();
        }
        repaint();
    }
    
    /**
     * 移动玩家
     */
    private void movePlayer() {
        switch (playerDirection) {
            case "U":
                movePlayerUp();
                break;
            case "D":
                movePlayerDown();
                break;
            case "L":
                movePlayerLeft();
                break;
            case "R":
                movePlayerRight();
                break;
        }
    }
    
    /**
     * 向上移动玩家（包含碰撞检测）
     */
    private void movePlayerUp() {
        int newY = playerY - TILE_SIZE;
        
        // 边界检测
        if (newY < BORDER_SIZE) {
            return;
        }
        
        // 草地碰撞检测
        if (isGrassCollision(playerX, newY)) {
            return;
        }
        
        // 树木碰撞检测
        if (isTreeCollision(playerX, newY)) {
            return;
        }
        
        playerY = newY;
    }
    
    /**
     * 向下移动玩家（包含碰撞检测）
     */
    private void movePlayerDown() {
        int newY = playerY + TILE_SIZE;
        
        // 边界检测
        if (newY >= PANEL_HEIGHT - BORDER_SIZE) {
            return;
        }
        
        // 草地碰撞检测
        if (isGrassCollision(playerX, newY)) {
            return;
        }
        
        // 树木碰撞检测
        if (isTreeCollision(playerX, newY)) {
            return;
        }
        
        playerY = newY;
    }
    
    /**
     * 向左移动玩家（包含碰撞检测）
     */
    private void movePlayerLeft() {
        int newX = playerX - TILE_SIZE;
        
        // 边界检测
        if (newX < BORDER_SIZE) {
            return;
        }
        
        // 草地碰撞检测
        if (isGrassCollision(newX, playerY)) {
            return;
        }
        
        // 树木碰撞检测
        if (isTreeCollision(newX, playerY)) {
            return;
        }
        
        playerX = newX;
    }
    
    /**
     * 向右移动玩家（包含碰撞检测）
     */
    private void movePlayerRight() {
        int newX = playerX + TILE_SIZE;
        
        // 边界检测
        if (newX >= PANEL_WIDTH - BORDER_SIZE) {
            return;
        }
        
        // 草地碰撞检测
        if (isGrassCollision(newX, playerY)) {
            return;
        }
        
        // 树木碰撞检测
        if (isTreeCollision(newX, playerY)) {
            return;
        }
        
        playerX = newX;
    }
    
    /**
     * 检测草地碰撞
     */
    private boolean isGrassCollision(int x, int y) {
        // 检测垂直草地条带
        if (isVerticalGrassCollision(x, y, 50, 50, 20)) return true;
        if (isVerticalGrassCollision(x, y, 200, 50, 3)) return true;
        if (isVerticalGrassCollision(x, y, 350, 50, 3)) return true;
        if (isVerticalGrassCollision(x, y, 425, 50, 3)) return true;
        if (isVerticalGrassCollision(x, y, 550, 225, 12)) return true;
        if (isVerticalGrassCollision(x, y, 300, 150, 2)) return true;
        if (isVerticalGrassCollision(x, y, 250, 175, 3)) return true;
        if (isVerticalGrassCollision(x, y, 450, 250, 2)) return true;
        if (isVerticalGrassCollision(x, y, 150, 300, 4)) return true;
        if (isVerticalGrassCollision(x, y, 300, 350, 2)) return true;
        if (isVerticalGrassCollision(x, y, 350, 350, 3)) return true;
        if (isVerticalGrassCollision(x, y, 400, 350, 3)) return true;
        if (isVerticalGrassCollision(x, y, 250, 350, 2)) return true;
        if (isVerticalGrassCollision(x, y, 100, 475, 3)) return true;
        if (isVerticalGrassCollision(x, y, 325, 475, 2)) return true;
        if (isVerticalGrassCollision(x, y, 425, 475, 2)) return true;
        if (isVerticalGrassCollision(x, y, 500, 450, 2)) return true;
        if (isVerticalGrassCollision(x, y, 475, 350, 2)) return true;
        
        // 检测水平草地条带
        if (isHorizontalGrassCollision(x, y, 75, 50, 14)) return true;
        if (isHorizontalGrassCollision(x, y, 100, 125, 4)) return true;
        if (isHorizontalGrassCollision(x, y, 250, 100, 2)) return true;
        if (isHorizontalGrassCollision(x, y, 250, 125, 2)) return true;
        if (isHorizontalGrassCollision(x, y, 350, 100, 3)) return true;
        if (isHorizontalGrassCollision(x, y, 350, 125, 3)) return true;
        if (isHorizontalGrassCollision(x, y, 100, 550, 5)) return true;
        if (isHorizontalGrassCollision(x, y, 325, 550, 9)) return true;
        if (isHorizontalGrassCollision(x, y, 300, 200, 10)) return true;
        if (isHorizontalGrassCollision(x, y, 100, 175, 4)) return true;
        if (isHorizontalGrassCollision(x, y, 150, 125, 4)) return true;
        if (isHorizontalGrassCollision(x, y, 300, 250, 5)) return true;
        if (isHorizontalGrassCollision(x, y, 450, 300, 2)) return true;
        if (isHorizontalGrassCollision(x, y, 75, 300, 1)) return true;
        if (isHorizontalGrassCollision(x, y, 150, 300, 4)) return true;
        if (isHorizontalGrassCollision(x, y, 150, 250, 4)) return true;
        if (isHorizontalGrassCollision(x, y, 100, 375, 2)) return true;
        if (isHorizontalGrassCollision(x, y, 150, 400, 3)) return true;
        if (isHorizontalGrassCollision(x, y, 50, 450, 8)) return true;
        if (isHorizontalGrassCollision(x, y, 225, 475, 1)) return true;
        if (isHorizontalGrassCollision(x, y, 300, 450, 2)) return true;
        if (isHorizontalGrassCollision(x, y, 300, 475, 1)) return true;
        if (isHorizontalGrassCollision(x, y, 400, 450, 4)) return true;
        if (isHorizontalGrassCollision(x, y, 450, 350, 1)) return true;
        
        // 检测单独的草地块
        if (x == 300 && y == 300) return true;
        if (x == 350 && y == 300) return true;
        if (x == 400 && y == 300) return true;
        if (x == 475 && y == 425) return true;
        if (x == 225 && y == 525) return true;
        if (x == 525 && y == 350) return true;
        
        // 排除清除的特定区域
        if (x == 225 && y == 125) return false;
        
        return false;
    }
    
    /**
     * 检测垂直草地条带碰撞
     */
    private boolean isVerticalGrassCollision(int x, int y, int grassX, int startY, int count) {
        if (x == grassX) {
            for (int i = 0; i <= count; i++) {
                if (y == startY + i * TILE_SIZE) {
                    return true;
                }
            }
        }
        return false;
    }
    
    /**
     * 检测水平草地条带碰撞
     */
    private boolean isHorizontalGrassCollision(int x, int y, int startX, int grassY, int count) {
        if (y == grassY) {
            for (int i = 0; i <= count; i++) {
                if (x == startX + i * TILE_SIZE) {
                    return true;
                }
            }
        }
        return false;
    }
    
    /**
     * 检测树木碰撞
     */
    private boolean isTreeCollision(int x, int y) {
        int[][] treePositions = {{275, 475}, {75, 125}, {225, 75}, {500, 525}, {75, 375}};
        
        for (int i = 0; i < treePositions.length; i++) {
            if (treeExists[i] && x == treePositions[i][0] && y == treePositions[i][1]) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * 检测收集品碰撞
     */
    private void checkCollisions() {
        // 检测水果收集
        for (int i = 0; i < fruitX.length; i++) {
            if (!fruitCollected[i] && playerX == fruitX[i] && playerY == fruitY[i]) {
                fruitCollected[i] = true;
                fruitsCollected++;
            }
        }
        
        // 检测树枝收集
        int[][] branchPositions = {{125, 75}, {75, 200}, {325, 350}, {375, 350}, {425, 350}};
        for (int i = 0; i < branchPositions.length; i++) {
            if (!branchCollected[i] && playerX == branchPositions[i][0] && playerY == branchPositions[i][1]) {
                branchCollected[i] = true;
                branchesCollected++;
            }
        }
        
        // 检测工具收集
        if (!shovelCollected && playerX == 275 && playerY == 500) {
            shovelCollected = true;
            shovelsOwned++;
        }
        
        if (!axeCollected && playerX == 375 && playerY == 500) {
            axeCollected = true;
            axesOwned++;
            axeUsageCount++;
        }
        
        // 检测材料收集
        if (!ironCollected && playerX == 100 && playerY == 400) {
            ironCollected = true;
            ironCount++;
        }
        
        int[][] woodPositions = {{500, 225}, {525, 225}, {525, 250}};
        for (int i = 0; i < woodPositions.length; i++) {
            if (!woodCollected[i] && playerX == woodPositions[i][0] && playerY == woodPositions[i][1]) {
                woodCollected[i] = true;
                woodCount++;
            }
        }
    }
    
    /**
     * 处理J键交互
     */
    private void handleInteractions() {
        if (!playerDirection.equals("J")) {
            return;
        }
        
        handleStoneInteraction();
        handleFlowerInteraction();
        handleTreeInteraction();
        handleCraftingInteraction();
    }
    
    /**
     * 处理石头交互
     */
    private void handleStoneInteraction() {
        int[][] stonePositions = {{150, 425}, {500, 350}};
        
        for (int i = 0; i < stonePositions.length; i++) {
            if (stoneExists[i] && playerX == stonePositions[i][0] && playerY == stonePositions[i][1]) {
                if ((shovelsOwned > 0 || axeUsageCount > 0) && fruitsCollected > 0) {
                    stoneExists[i] = false;
                    fruitsCollected--;
                    if (axeUsageCount > 0) {
                        axeUsageCount--;
                    }
                }
            }
        }
    }
    
    /**
     * 处理花朵交互
     */
    private void handleFlowerInteraction() {
        int[][] flowerPositions = {{225, 575}, {325, 575}, {350, 575}, {225, 500}};
        
        for (int i = 0; i < flowerPositions.length; i++) {
            if (flowerExists[i] && playerX == flowerPositions[i][0] && playerY == flowerPositions[i][1]) {
                if (shovelsOwned > 0) {
                    flowerExists[i] = false;
                }
            }
        }
    }
    
    /**
     * 处理树木交互
     */
    private void handleTreeInteraction() {
        int[][] treePositions = {{275, 475}, {75, 125}, {225, 75}, {500, 525}, {75, 375}};
        
        for (int i = 0; i < treePositions.length; i++) {
            if (treeExists[i] && playerX == treePositions[i][0] && playerY == treePositions[i][1]) {
                if (shovelsOwned > 0 && fruitsCollected > 0) {
                    treeExists[i] = false;
                    fruitsCollected--;
                } else if (axeUsageCount > 0) {
                    treeExists[i] = false;
                    axeUsageCount--;
                }
            }
        }
    }
    
    /**
     * 处理制作交互
     */
    private void handleCraftingInteraction() {
        if (playerX == 450 && playerY == 500) { // 工作台位置
            if (ironCount >= 1 && woodCount >= 3 && branchesCollected >= 5) {
                axeUsageCount++;
                ironCount = 0;
                woodCount = 0;
                branchesCollected = 0;
                new AxeCraftDialog();
            }
        }
    }
    
    /**
     * 检查胜利条件
     */
    private void checkWinCondition() {
        boolean allFlowersRemoved = true;
        for (boolean exists : flowerExists) {
            if (exists) {
                allFlowersRemoved = false;
                break;
            }
        }
        
        if (allFlowersRemoved) {
            gameWon = true;
        }
    }
    
    // ===========================================
    // 键盘事件处理
    // ===========================================
    
    @Override
    public void keyTyped(KeyEvent e) {
        // 不需要实现
    }
    
    @Override
    public void keyPressed(KeyEvent e) {
        int keyCode = e.getKeyCode();
        
        switch (keyCode) {
            case KeyEvent.VK_W:
                playerDirection = "U";
                if (gameStarted) {
                    gameTimer.start();
                }
                break;
            case KeyEvent.VK_A:
                playerDirection = "L";
                if (gameStarted) {
                    gameTimer.start();
                }
                break;
            case KeyEvent.VK_S:
                playerDirection = "D";
                if (gameStarted) {
                    gameTimer.start();
                }
                break;
            case KeyEvent.VK_D:
                playerDirection = "R";
                if (gameStarted) {
                    gameTimer.start();
                }
                break;
            case KeyEvent.VK_SPACE:
                gameStarted = !gameStarted;
                break;
            case KeyEvent.VK_Q:
                new GameDialog();
                break;
            case KeyEvent.VK_J:
                playerDirection = "J";
                break;
        }
    }
    
    @Override
    public void keyReleased(KeyEvent e) {
        int keyCode = e.getKeyCode();
        
        switch (keyCode) {
            case KeyEvent.VK_W:
                playerDirection = "U";
                gameTimer.stop();
                break;
            case KeyEvent.VK_A:
                playerDirection = "L";
                gameTimer.stop();
                break;
            case KeyEvent.VK_S:
                playerDirection = "D";
                gameTimer.stop();
                break;
            case KeyEvent.VK_D:
                playerDirection = "R";
                gameTimer.stop();
                break;
        }
    }
}