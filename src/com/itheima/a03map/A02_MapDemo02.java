package com.itheima.a03map;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class A02_MapDemo02 {
    public static void main(String[] args) {
        Map<String, String> m = new HashMap<>();

        m.put("a","A");
        m.put("b","B");
        m.put("c","C");

        Set<String> ss = m.keySet();
//        System.out.println(ss);

//        1.增强for遍历
/*        for (String s : ss) {
            String value = m.get(s);
            System.out.println(s + ' ' + value);*/

//        2.迭代器遍历
//        Iterator<String> it = ss.iterator();
//        while (it.hasNext())
//        {
//            String next = it.next();
//            String value = m.get(next);
//            System.out.println(next + ' ' + value);
//        }

//        3.Lambda表达式
        ss.forEach(s -> {
            String value = m.get(s);
            System.out.println(s + ' ' + value);
        });
    }
}
