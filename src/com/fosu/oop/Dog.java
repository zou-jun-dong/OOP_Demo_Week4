package com.fosu.oop;

public class Dog extends Animal{
    private String breed;
    public Dog()
    {
        super();
    }
    public Dog(String name,int age,String color,String breed)
    {
        super(name,age,color);
        this.breed=breed;
    }
    public void bark()
    {
        System.out.println(super.getName()+"正在汪汪叫");

    }
    public String getBreed()
    {
        return breed;
    }
    public void setBreed(String breed)
    {
        this.breed=breed;
    }

}
