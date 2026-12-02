package com.itheima.a01myStream;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.stream.Stream;

/*
* distinct :元素去重，底层是HashSet，依赖HashCode和equals方法
* concat    ：将a和b合并成一个流
* map :转换流中的数据类型
*
* */


public class A06_streamDemo6 {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>();
        Collections.addAll(list,"张阿萨","张阿萨","刘ajff","jjk","张七七","六八","九九","张黄昏");

        LinkedList<String> list1 = new LinkedList<>();
        Collections.addAll(list1,"hajimi","雷个");
        list.stream().distinct().forEach(System.out::println);
        Stream.concat(list.stream(), list1.stream()).forEach(System.out::println);

        System.out.println("---------------------------------------------------------------------------");

        ArrayList<String> list2 = new ArrayList<>();
        Collections.addAll(list2,"张阿萨-21","刘ajff-34","jjk-25","张七七-34","六八-95","九九-44","张黄昏-19");
        list2.stream().map(s -> (Integer.parseInt(s.split("-")[1]))).forEach(integer -> System.out.println(integer));
    }
}
