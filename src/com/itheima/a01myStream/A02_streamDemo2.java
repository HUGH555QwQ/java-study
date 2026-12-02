package com.itheima.a01myStream;

import java.util.HashMap;

public class A02_streamDemo2 {
    public static void main(String[] args) {
        HashMap<String,Integer> hm = new HashMap<>();
        hm.put("a",1);
        hm.put("b",2);
        hm.put("c",3);
        hm.put("d",4);

//        1.双列集合中流的第一种终结方法
        hm.keySet().forEach(s -> System.out.println('[' + s + "->" + hm.get(s) + ']') );

//        2.双列集合中流的第二种终结方法
        hm.entrySet().forEach(System.out::println);
    }
}
