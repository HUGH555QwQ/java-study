package com.itheima.a01myStream;

/*
* PS:
* 1.中间方法会返回新的流，原来的stream流只能使用一次，所以使用链式编程
* 2.对流中的数据做的更改不影响原来的集合，数组中的数据
* */

import java.util.Collections;
import java.util.LinkedList;

public class A01_streamDemo01 {
    public static void main(String[] args) {
//        1.单列集合的流
        LinkedList<String> list = new LinkedList<>();
        Collections.addAll(list,"a","b","c","d","e");

        list.forEach(System.out::println);


    }
}
