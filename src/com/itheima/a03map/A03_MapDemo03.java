package com.itheima.a03map;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;

public class A03_MapDemo03 {
    public static void main(String[] args) {
        Map<String, String> map = new HashMap<>();
        map.put("a", "A");
        map.put("b", "B");
        map.put("c", "C");

        Set<Map.Entry<String, String>> entries = map.entrySet();
//        1.增强for
//        for (Map.Entry<String, String> entry : entries) {
//            System.out.println(entry);
//            System.out.println(entry.getKey() + ' ' + entry.getValue());
//        }

//        2.lambda表达式
//        entries.forEach(stringStringEntry -> {
//            String key = stringStringEntry.getKey();
//            String value = stringStringEntry.getValue();
//            System.out.println(key + ' ' + value);
//        });

//        3.迭代器
//        Iterator<Map.Entry<String, String>> it = entries.iterator();
//        while (it.hasNext())
//        {
//            Map.Entry<String, String> next = it.next();
//            String value = next.getValue();
//            String key = next.getKey();
//            System.out.println(key + "---" + value);
//        }

//        4.1    lambda表达式
        map.forEach(new BiConsumer<String, String>() {
            @Override
            public void accept(String key, String value) {
                System.out.println(key + "---" + value);
            }
        });

        map.forEach((String key, String value) -> System.out.println(key + '-' + value));
    }
}
