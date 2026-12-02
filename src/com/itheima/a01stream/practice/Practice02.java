package com.itheima.a01stream.practice;

import java.util.*;

public class Practice02 {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        Collections.addAll(list,"zhangsan,23","lisi,24","wangwu,25");
        List<String> newList = list.stream().filter(s -> Integer.parseInt(s.split(",")[1]) >= 24).toList();
        HashMap<String,Integer> hm = new HashMap<>();
        newList.forEach(s -> {
            hm.put(s.split(",")[0], Integer.parseInt(s.split(",")[1]));
        });

        hm.forEach(((s, integer) -> System.out.println(s+"--"+integer)));
    }
}
