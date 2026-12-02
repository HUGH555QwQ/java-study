package com.itheima.a05generics;

public class Cat extends Animal{

    public Cat() {}
    public Cat(String name, int age) {
        super(name, age);
    }

//    行为

    @Override
    public void eat() {
        System.out.println("猫吃东西");
    }
}
