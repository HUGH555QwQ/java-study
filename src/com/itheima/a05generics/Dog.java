package com.itheima.a05generics;

public class Dog extends Animal{

    public Dog() {
    }

    public Dog(String name, int age) {
        super(name, age);
    }
//    行为

    @Override
    public void eat() {
        System.out.println("狗吃东西");
    }
}
