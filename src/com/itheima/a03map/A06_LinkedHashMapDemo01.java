package com.itheima.a03map;

import java.util.LinkedHashMap;

public class A06_LinkedHashMapDemo01 {
    public static void main(String[] args) {
        LinkedHashMap<String,Integer> lhm = new LinkedHashMap<>();
        lhm.put("aaa", 123);
        lhm.put("bbb", 333);
        lhm.put("xxx", 444);

        System.out.println(lhm);
    }
}
