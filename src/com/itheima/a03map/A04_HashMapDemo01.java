package com.itheima.a03map;

import java.util.HashMap;

//记得重写hashcode和equals才能比较属性值
public class A04_HashMapDemo01 {
    public static void main(String[] args) {
        HashMap<Student, String> hs = new HashMap<>();
        hs.put(new Student("小明", 19), "福清");
        hs.put(new Student("小红", 20), "鼓楼");
        hs.put(new Student("小乐", 18), "长乐");
        hs.put(new Student("小乐", 18), "UK");

        hs.forEach((Student stu, String huJi) ->
                System.out.println("姓名：" + stu.getName() + "，年龄：" + stu.getAge() + "，户籍" + huJi));


    }
}