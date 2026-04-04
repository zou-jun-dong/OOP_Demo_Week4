package com.fosu.oop;

public class Cat extends Animal{
    private String hairType;
    public Cat(){

    }
    public Cat(String name,int age,String color,String hairType)
    {
        super(name,age,color);
        this.hairType=hairType;
    }
    public void catchMouse()
    {
        System.out.println(super.getName()+"正在抓老鼠");

    }
    public String getHairType()
    {
        return hairType;
    }
    public void setHairType(String hairType)
    {
        this.hairType=hairType;
    }
    @Override
    public void sleep()
    {
        System.out.println(super.getName()+"(一只"+this.hairType+"猫)正在晒太阳睡觉");
    }
}
