package com;

import java.util.LinkedList;

public class Snake {
    public LinkedList<Node>body;
    private Direction direction=Direction.Right;
    //蛇是否活着
    private boolean isLiving=true;
    public Snake() {
        initSnake();
    }

    private void initSnake() {
        body=new LinkedList<>();

        body.add(new Node(16,10));
        body.add(new Node(15,10));
        body.add(new Node(14,10));

    }
    public boolean getIsLiving(){
        return isLiving;
    }
    public void setIsLiving(boolean isLiving){
        this.isLiving=isLiving;
    }
    //move
    public void move(){
        if(isLiving) {
            Node head = body.getFirst();
            switch (direction) {
                case Up:
                    body.addFirst(new Node(head.getX(), head.getY() - 1));
                    break;
                case Down:
                    body.addFirst(new Node(head.getX(), head.getY() + 1));
                    break;
                case Left:
                    body.addFirst(new Node(head.getX() - 1, head.getY()));
                    break;
                case Right:
                    body.addFirst(new Node(head.getX() + 1, head.getY()));
                    break;
            }
            body.removeLast();
            //判断蛇是否撞墙
            head=body.getFirst();
            if(head.getX()<=0||head.getY()<=0||head.getX()>=30||head.getY()>=20) {
                isLiving=false;
            }
            //撞自己
            for(int i=1;i<body.size();i++) {
                Node node=body.get(i);
                if(head.getX()==node.getX()&&head.getY()==node.getY()) {
                    isLiving=false;
                }
            }
        }
    }
    public LinkedList<Node> getBody() {
        return body;
    }

    public void setBody(LinkedList<Node> body) {
        this.body = body;
    }

    public Direction getDirection() {
        return direction;
    }

    public void setDirection(Direction direction) {
        this.direction = direction;
    }

    public void eat(Node food) {
        switch(direction) {
            case Up:
                body.addFirst(new Node(food.getX(), food.getY() - 1));
                break;
                case Down:
                body.addFirst(new Node(food.getX(), food.getY() + 1));
                break;
                case Left:
                    body.addFirst(new Node(food.getX() - 1, food.getY()));
                    break;
                    case Right:
                    body.addFirst(new Node(food.getX() + 1, food.getY()));
                    break;
        }
    }
}
