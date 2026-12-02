package com.itheima.a01stream.practice;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class Practice01 {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        Collections.addAll(list,1,2,3,4,5,6,7,8,9,10);
        List<Integer> newList = list.stream().filter(integer -> integer % 2 == 0).collect(Collectors.toList());

        newList.forEach(System.out::println);

    }
}
