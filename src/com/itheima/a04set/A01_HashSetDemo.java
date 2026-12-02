package com.itheima.a04set;

public class A01_HashSetDemo {
    public static void main(String[] args) {
        Student s1 = new Student("张三", 23);
        Student s2 = new Student("张三", 23);

//        在Student类中用快捷键Alt+Insert
//        重写HashCode和equals方法，使他们从用地址值改为用属性值来操作

        System.out.println(s1.hashCode());
        System.out.println(s2.hashCode());
    }
}
