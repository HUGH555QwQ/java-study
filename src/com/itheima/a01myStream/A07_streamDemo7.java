package com.itheima.a01myStream;

import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;

public class A07_streamDemo7 {
    public static void main(String[] args) {
//        3种终结方法
//        forEach    遍历
//        count     长度
//        toArray   将流返回一个数组
        LinkedList<String> list = new LinkedList<>();
        Collections.addAll(list,"abc","def","djfdk","nkdkm");

        list.stream().forEach(System.out::println);

        long count = list.stream().count();
        System.out.println(count);

        String[] arr = list.stream().toArray(value -> new String[value]);
        System.out.println(Arrays.toString(arr));
    }
}
