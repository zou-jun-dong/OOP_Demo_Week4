package com.fosu.oop;

public class Animal {
    private String name;
    private int age;
    private String color;
    public Animal(){
    }
    public Animal(String name,int age,String color)
    {
        this.name=name;
        this.age=age;
        this.color=color;
    }
    public void eat()
    {
        System.out.println(name+"正在吃东西");
    }
    public void sleep()
    {
        System.out.println(name+"正在睡觉");
    }
    public String getName()
    {
        return name;
    }
    public void setName(String name)
    {
        this.name=name;
    }
    public int getAge()
    {
        return age;
    }
    public void setAge(int age)
    {
        this.age=age;
    }
    public String getColor()
    {
        return color;
    }
    public void setColor(String color)
    {
        this.color=color;
    }
    public void play(){
        System.out.println(this.name+"正在玩");

    }
    public void play(String toy){
        System.out.println(this.name+"正在玩"+toy);

    }
    public void play(String toy,int times){
        for (int i=0;i<times;i++){
            System.out.println(this.name+"正在玩"+toy+"，第"+(i+1)+"次");
        }
    }
}
