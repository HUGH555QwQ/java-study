package com.itheima.a03map;

import java.util.*;

public class A05_HashMapDemo02 {
    public static void main(String[] args) {
//        1.先让学生投票，并将结果储存起来

        String[] options = {"A", "B", "C", "D"};
        LinkedList<String> list = new LinkedList<>();
        Random rd = new Random();
        for (int i = 0; i < 80; i++) {
            int idx = rd.nextInt(options.length);
            list.add(options[idx]);
        }

//        2.再对list中的投票结果做统计，此时只有4个选项，如果选项过多，用计数器不方便统计
//        可使用hashmap
        HashMap<String, Integer> hm = new HashMap<>();
        for (String option : list) {
            if (hm.containsKey(option)) {
                int cnt = hm.get(option);
                cnt++;
                hm.put(option, cnt);

            } else {
                hm.put(option, 1);
            }
        }

//        System.out.println(hm);
        hm.forEach((s, integer) -> System.out.println(s + '+' + integer));

//            3.求最大值
        int max = 0;
        Set<Map.Entry<String, Integer>> entries = hm.entrySet();
        for (Map.Entry<String, Integer> entry : entries) {
            int cnt = entry.getValue();
            if(cnt > max) max = cnt;
        }

        System.out.println(max);
    }
}
