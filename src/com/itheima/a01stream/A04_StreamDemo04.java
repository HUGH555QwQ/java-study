package com.itheima.a01stream;

import java.util.stream.Stream;

public class A04_StreamDemo04 {
    public static void main(String[] args) {
        //    一堆零散数据怎么获得流
        Stream.of(1,2,3,4,5).forEach(integer -> System.out.println(integer));

        Stream.of("a","b","c","d","e").forEach(s -> System.out.println(s));
    }
}
