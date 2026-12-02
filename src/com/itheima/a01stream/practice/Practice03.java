package com.itheima.a01stream.practice;

import java.util.ArrayList;
import java.util.Collections;
import java.util.stream.Stream;

public class Practice03 {
    public static void main(String[] args) {
        /*现在有两个ArrayList集合，分别存储6名男演员的名字和年龄以及6名女演员的名字和年龄。姓名和年龄中间用逗号隔开。
        比如：张三,23
        要求完成如下的操作：
        1、男演员只要名字为3个字的前两人
        2、女演员只要姓杨的，并且不要第一个
        3、把过滤后的男演员姓名和女演员姓名合并到一起
        4、将上一步的演员姓名封装成Actor对象。
        5、将所有的演员对象都保存到List集合中。
        备注：演员类Actor，属性有：name，age
        男演员： “张坤坤,24”，“叶坤坤,23”，“刘不甜,22”，“吴签,24”，“谷嘉,30”，“肖梁梁,27”
        女演员： “赵小颖,35”，“杨颖,36”，“高元元,43”，“张天天,31”，“刘诗诗,35”，“杨小幂,33”*/


        ArrayList<String> list1 = new ArrayList<>();
        Collections.addAll(list1,"张坤坤,24","叶坤坤,23","刘不甜,22","吴签,24","谷嘉,30","肖梁梁,27");
        ArrayList<String> list2 = new ArrayList<>();
        Collections.addAll(list2,"赵小颖,35","杨颖,36","高元元,43","张天天,31","刘诗诗,35","杨小幂,33");

        ArrayList<Actor> List = new ArrayList<>();

        Stream.concat(list1.stream().limit(2).filter(s -> s.split(",")[0].length() == 3),
        list2.stream().skip(1).filter(s -> "杨".equals(s.substring(0,1))))
                .forEach(s -> {
                    Actor actor = new Actor();
                    actor.setName(s.split(",")[0]);
                    actor.setAge(Integer.parseInt(s.split(",")[1]));
                    List.add(actor);
                });

        List.forEach(System.out::println);
    }
}
