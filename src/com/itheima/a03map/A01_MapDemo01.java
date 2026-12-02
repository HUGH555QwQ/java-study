package com.itheima.a03map;

import java.util.HashMap;
import java.util.Map;

public class A01_MapDemo01 {
    public static void main(String[] args) {
        Map<String, String> m = new HashMap<>();

        System.out.println(m.put("克里斯提娜","冈部伦太郎"));
        m.put("哈吉米","大狗");
        m.put("黄昏","约尔");

        String res = m.put("黄昏","白毛");
        System.out.println(res);

        System.out.println(m.remove("哈吉米"));


        System.out.println(m.containsKey("黄昏"));
        System.out.println(m.containsValue("冈部伦太郎"));


        System.out.println(m.size());
        m.clear();
        System.out.println(m.isEmpty());
        System.out.println(m);
    }
}
