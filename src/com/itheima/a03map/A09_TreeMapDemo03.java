package com.itheima.a03map;

import java.util.TreeMap;
import java.util.function.BiConsumer;

public class A09_TreeMapDemo03 {
    public static void main(String[] args) {
//        1.初始化一个字符串
        String s = "aabbbbdddccccccf";
//        2.用一个
        TreeMap<Character, Integer> tm = new TreeMap<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if(tm.containsKey(ch))
            {
                int cnt = tm.get(ch);
                cnt++;
                tm.put(ch,cnt);
            } else {
                tm.put(ch,1);
            }
        }

        StringBuilder sb = new StringBuilder();

        tm.forEach(( c, i) -> sb.append(c).append('(').append(i).append(')'));

        System.out.println(sb);
    }
}
