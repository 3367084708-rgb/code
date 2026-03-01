package com;

import javax.swing.*;
import java.awt.*;
import java.awt.event.InputEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.LinkedList;
import java.util.Timer;
import java.util.TimerTask;

public class MainFrame extends JFrame {
    private Snake snake;//蛇
    private JPanel jPanel;//游戏棋盘
    private Timer timer;//定时器
    private Node food;
    private int tm;
    private int score;
    private long gameStartTime;
    private long gameDuration;
    public MainFrame() throws HeadlessException {
        //初始化窗体的参数
        initFrame();
        initGamePanel();
        //初始化蛇
        initSnake();
        //初始化食物
        initFood();
        //初始化定时器
        initTimer();
        recordStartTime();
        //设置键盘监听
        setKeyListener();
    }
    private void recordStartTime() {
        gameStartTime=System.currentTimeMillis();
    }
    private void calculateTime() {
        gameDuration=(System.currentTimeMillis()-gameStartTime)/1000;
    }
    private void initFood(){
        food=new Node();
        food.random();

    }
    private void setKeyListener() {
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                switch(e.getKeyCode()){
                    case KeyEvent.VK_LEFT:
                        if(snake.getDirection()!=Direction.Right){
                            //改变方向
                            snake.setDirection(Direction.Left);
                        }
                        break;
                        case KeyEvent.VK_RIGHT:
                            if(snake.getDirection()!=Direction.Left){
                                snake.setDirection(Direction.Right);
                            }
                            break;
                            case KeyEvent.VK_UP:
                                if(snake.getDirection()!=Direction.Down) {
                                    snake.setDirection(Direction.Up);
                                }
                                break;
                                case KeyEvent.VK_DOWN:
                                    if(snake.getDirection()!=Direction.Up) {
                                        snake.setDirection(Direction.Down);
                                    }
                                    break;
                }
            }
        });
    }
    private void initTimer() {
        timer = new Timer();
        //初始化定时任务
        TimerTask timerTask = new TimerTask() {
            @Override
            public void run() {
                snake.move();
                //判断蛇头是否和食物重合
                Node head=snake.getBody().getFirst();
                int a=0;
                if(head.getX()==food.getX()&&head.getY()==food.getY()) {
                    score+=10;
                    snake.eat(food);
                    do{
                        food.random();
                        a++;
                    }while(checkIn()==0&&a<5);
                    if(a>=5){
                        snake.setIsLiving(false);
                        GameEndException();
                        timer.cancel();  // 立即停止定时器
                        return;  // 退出run方法
                    }
                    if(tm>100){
                        tm-=10;
                    }
                }

                //重绘游戏棋盘
                jPanel.repaint();
                if(a<5&&(!snake.getIsLiving())){
                    Dead();
                    timer.cancel();
                }
            }
        };
        timer.scheduleAtFixedRate(timerTask, 0, tm);
    }
    private int checkIn(){
        for(int i=1;i<snake.body.size();i++) {
            if(snake.body.get(i).getX()==food.getX()&&snake.body.get(i).getY()==food.getY()) {
                return 0;
            }
        }
        return 1;
    }
    private void initSnake(){
        snake=new Snake();
    }
    //初始化游戏棋盘
    private void initGamePanel() {
        jPanel=new JPanel(){
            @Override
            public void paint(Graphics g){
                //清空棋盘
                g.clearRect(0,0,460,350);
                //横线
                for(int i=0;i<=20;i++){
                    g.drawLine(0,i*15,460,i*15);
                }
                //竖线
                for(int i=0;i<=30;i++){
                    g.drawLine(i*15,0,i*15,350);
                }
                //蛇
                LinkedList<Node> body=snake.getBody();
                for(Node node:body){
                    g.fillRect(node.getX()*15,node.getY()*15,15,15);
                }
                //食物
                g.setColor(Color.RED);
                g.fillRect(food.getX()*15,food.getY()*15,15,15);

            }
        };
        //把棋盘添加到窗体中
        add(jPanel);
    }
    private void Dead(){
        calculateTime();
        // 移除当前的所有组件
        getContentPane().removeAll();

        jPanel = new JPanel(){
            @Override
            public void paint(Graphics g){
                super.paint(g);  // 调用父类的paint方法
                g.setFont(new Font("宋体", Font.BOLD, 25));
                g.setColor(Color.RED);
                g.drawString("最终得分: " + score+"  游戏时长"+gameDuration+"秒", 80, 150);
            }
        };
        jPanel.setPreferredSize(new Dimension(460, 350));

        add(jPanel);
        revalidate();  // 重新验证布局
        repaint();     // 重绘

        // 停止定时器
        if(timer != null) {
            timer.cancel();
        }
    }
    private void GameEndException(){
        // 移除当前的所有组件
        getContentPane().removeAll();

        jPanel = new JPanel(){
            @Override
            public void paint(Graphics g){
                super.paint(g);
                g.setFont(new Font("宋体", Font.BOLD, 20));
                g.setColor(Color.RED);
                g.drawString("恭喜通关！地图已无空位", 100, 150);
            }
        };
        jPanel.setPreferredSize(new Dimension(460, 350));

        add(jPanel);
        revalidate();
        repaint();

        // 停止定时器
        if(timer != null) {
            timer.cancel();
        }
    }
    private void initFrame() {
        //设置窗体宽高
        setSize(460,350);
        setLocation(400,400);
        //退出
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        tm=200;
        score=0;
    }
    public static void main(String[] args) {
        //创建窗体对象并显示
        new MainFrame().setVisible(true);
    }
}
