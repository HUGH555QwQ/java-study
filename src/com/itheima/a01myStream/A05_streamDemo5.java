package com.itheima.a01myStream;

import java.util.LinkedList;
import java.util.stream.Stream;

//  filter 筛选方法，可以用Lambda表达式简化
//  skip 跳过前几个元素
//  limit 选取前几个元素


public class A05_streamDemo5 {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>();
        list.add("张阿萨");
        list.add("ajffj");
        list.add("jjk");
        list.add("张七七");
        list.add("六八");
        list.add("九九");
        list.add("黄昏");

//        1.filter
//        list.stream().filter(s -> s.startsWith("张")).filter(s -> s.length()==3 ).forEach(System.out::println);

//        2.skip
        list.stream().skip(3).forEach(System.out::println);

        System.out.println();
//        3.limit
        list.stream().limit(3).forEach(System.out::println);
    }
}
