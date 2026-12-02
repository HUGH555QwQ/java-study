package com.itheima.a03map;

import java.util.TreeMap;

public class A07_TreeMapDemo01 {
    public static void main(String[] args) {
//      默认依据key的属性值升序排列
//        想要降序时，需要重写comparator
        TreeMap<Integer,String> tm = new TreeMap<>(((o1, o2) -> o2-o1));
        tm.put(3,"娃哈哈");
        tm.put(2,"脉动");
        tm.put(4,"可乐");
        tm.put(5,"无糖可乐");
        tm.put(1,"雪碧");

        System.out.println(tm);

    }
}
