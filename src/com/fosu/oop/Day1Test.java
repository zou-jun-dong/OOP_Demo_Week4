package com.fosu.oop;

public class Day1Test {
    public static void main(String[] args) {
        Dog dog1=new Dog();
        dog1.setName("旺财");
        dog1.setAge(2);
        dog1.setColor("黄色");
        dog1.setBreed("中华田园犬");
        dog1.eat();
        dog1.sleep();
        dog1.bark();
        System.out.println("------------------");
        Cat cat1=new Cat("咪咪",1,"白色","短毛");
        cat1.eat();
        cat1.sleep();
        cat1.catchMouse();
    }
}
