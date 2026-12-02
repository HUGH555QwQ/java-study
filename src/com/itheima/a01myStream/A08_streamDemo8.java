package com.itheima.a01myStream;

import java.util.*;
import java.util.stream.Collectors;

public class A08_streamDemo8 {
    public static void main(String[] args) {
        /*收集流collect(Collection collection)*/

        ArrayList<String> list = new ArrayList<>();
        Collections.addAll(list,"张无忌-男-15", "周芷若-女-14", "赵敏-女-13", "张强-男-20",
                "张三丰-男-100", "张翠山-男-40", "张良-男-35", "王二麻子-男-37", "谢广坤-男-41");

//        将张姓收集到新的集合中
//        list
        List<String> list1 = list.stream().filter(s -> "张".equals(s.substring(0,1))).collect(Collectors.toList());
        list1.forEach(System.out::println);

        System.out.println("-----------------------------------------------------------------------------");

//        set
        Set<String> set = list.stream().filter(s -> "男".equals(s.split("-")[1])).collect(Collectors.toSet());
        set.forEach(System.out::println);

        System.out.println("-----------------------------------------------------------------------------");

//        map
        Map<String, String> map = list.stream().filter(
                s -> "男".equals(s.split("-")[1])).collect(Collectors.toMap(s -> s.split("-")[0],
                s -> s.split("-")[1]));
        map.forEach((s, s2) -> System.out.println(s+"->"+s2));
    }
}
