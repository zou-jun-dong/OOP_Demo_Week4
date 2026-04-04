package com.fosu.oop;

public class Day2Test {
    public static void main(String[] args) {
        Animal animal=new Animal("通用动物",3,"黑色");
        animal.play();
        animal.play("球");
        animal.play("飞盘",3);
        System.out.println("-------------------");
        Dog dog=new Dog("旺财",2,"黄色","中华田园犬");
        dog.eat();
        dog.sleep();
        System.out.println("------------------");
        Cat cat=new Cat("咪咪",1,"白色","短毛");
        cat.eat();
        cat.sleep();

    }
}
